package com.example.demo.preproccess.OSMPreproccess;

import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.Nodes.NormalNode;
import com.example.demo.Objects.Ways.Ways;
import com.example.demo.Objects.Ways.NormalWay;
import com.slimjars.dist.gnu.trove.list.TLongList;
import com.slimjars.dist.gnu.trove.list.array.TLongArrayList;
import de.topobyte.osm4j.core.access.OsmIterator;
import de.topobyte.osm4j.core.model.iface.EntityContainer;
import de.topobyte.osm4j.core.model.iface.EntityType;
import de.topobyte.osm4j.core.model.iface.OsmNode;
import de.topobyte.osm4j.core.model.iface.OsmWay;
import de.topobyte.osm4j.core.model.util.OsmModelUtil;
import de.topobyte.osm4j.pbf.seq.PbfIterator;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javafx.util.Pair;
@Component
public class OsmApp {
    Double temp = 0D;
    private List<Nodes> allNodes = new ArrayList<>();
    private List<Ways> allWays  = new ArrayList<>();
    private Long CounterNodes = 0L;
    private Long CounterWays = 0L;
    private HashMap<Long, Long> offset  = new HashMap<>();




    public OsmApp() throws IOException {
//        OsmIterator iterator = new OsmXmlIterator("C:\\Users\\omark\\Desktop\\jordan-latest.osm", false);
        String filename = "C:\\Users\\omark\\Downloads\\jordan-latest.osm (2).pbf";
        InputStream input = new FileInputStream(filename);
        OsmIterator iterator = new PbfIterator(input, true);  // true يعني تقرأ كامل

        for (EntityContainer container : iterator) {
            if (container.getType() == EntityType.Node){
                OsmNode node = (OsmNode) container.getEntity();
                CreateNode(node);
            }
            else if (container.getType() == EntityType.Way){
                OsmWay way = (OsmWay) container.getEntity();
                CreateWay(way);
            }
        }
        input.close();
        CreateGraph();

    }

    public Double Getcost(Long first , Long second){
        Double lat1 = Math.toRadians(allNodes.get(first.intValue()).GetLat());
        Double lon1 = Math.toRadians(allNodes.get(first.intValue()).GetLon());
        Double lat2 = Math.toRadians(allNodes.get(second.intValue()).GetLat());
        Double lon2 = Math.toRadians(allNodes.get(second.intValue()).GetLon());
        double dLat = (lat2 - lat1);
        double dLon = (lon2 - lon1);

        double a = Math.pow(Math.sin(dLat / 2), 2) +
                Math.pow(Math.sin(dLon / 2), 2) *
                        Math.cos(lat1) *
                        Math.cos(lat2);
        double rad = 6371;
        double c = 2 * Math.asin(Math.sqrt(a));

        return rad * c;
    }




    public Nodes CreateNode(OsmNode node) {
        NormalNode NEWNode = new NormalNode();
        offset.put(node.getId(), CounterNodes);
        NEWNode.SetOldId(node.getId());
        NEWNode.SetID(CounterNodes);
        NEWNode.SetLat(node.getLatitude());
        NEWNode.SetLon(node.getLongitude());
        NEWNode.SetTags( new HashMap<String,String>(OsmModelUtil.getTagsAsMap(node)));
        allNodes.add(NEWNode);
        CounterNodes = CounterNodes + 1;
        return NEWNode;
    }


    public Ways CreateWay(OsmWay way) {
        NormalWay NEWWay = new NormalWay();
        NEWWay.SetID(CounterWays);
        NEWWay.SetOldId(way.getId()); // id done
        NEWWay.SetTags( new HashMap<String,String>(OsmModelUtil.getTagsAsMap(way)));
        //------- start adding the nodes
        TLongList TempList   = new TLongArrayList(OsmModelUtil.nodesAsList(way));
        boolean ishighway = NEWWay.containsTag("highway");
        for (int i = 0; i < TempList.size(); i++) {
            Long id  = offset.get(TempList.get(i));
            NEWWay.AddNode(id);
            allNodes.get(Math.toIntExact(id)).SetOnway(ishighway);
            allNodes.get(Math.toIntExact(id)).AddWay(CounterWays);
        }
        //------- end
        allWays.add(NEWWay);
        CounterWays = CounterWays + 1;
        return NEWWay;
    }

    public void ForwardLinks(Ways way) {
        for (int idx = 0 ; idx < way.NumberOFNodes()-1 ; idx++) {
            ForwardEdge(way.GetNode(idx) , way.GetNode(idx+1));
        }
    }

    public void BackwardLinks(Ways way) {
        for (int idx = 0 ; idx < way.NumberOFNodes()-1 ; idx++) {
            BackwardEdge(way.GetNode(idx) , way.GetNode(idx+1));
        }
    }

    public void BidirectionalLinks(Ways way) {
        for (int idx = 0 ; idx < way.NumberOFNodes()-1 ; idx++) {
            BidirectionalEdge(way.GetNode(idx) , way.GetNode(idx+1));
        }
    }
    public void ForwardEdge(Long source , Long target){
        allNodes.get(Math.toIntExact(source)).AddOutEdge(new Pair<Long,Double>(target,Getcost(source,target)));
        allNodes.get(Math.toIntExact(target)).AddInEdge(new Pair<Long,Double>(source,Getcost(source,target)));
    }
    public void BackwardEdge(Long source , Long target){
        allNodes.get(Math.toIntExact(source)).AddInEdge(new Pair<Long,Double>(target,Getcost(source,target)));
        allNodes.get(Math.toIntExact(target)).AddOutEdge(new Pair<Long,Double>(source,Getcost(source,target)));

    }
    public void BidirectionalEdge(Long source , Long target){
        ForwardEdge(source,target);
        BackwardEdge(source,target);
    }

    public void CreateGraph() {
        for (int wayid = 0; wayid < allWays.size(); wayid++) {

            String dir = allWays.get(wayid).GetTag("oneway");
            if (dir == null || dir.isEmpty() || dir.equals("no")) {
                BidirectionalLinks(allWays.get(wayid));
            }
            else if (dir.equals("yes")){
                ForwardLinks(allWays.get(wayid));
            }
            else if (dir.equals("-1")){
                BackwardLinks(allWays.get(wayid));
            }
        }


    }

    public List<Nodes> GetNodes() {
        return allNodes;
    }

    public List<Ways> GetWays() {
        return allWays;
    }
    public  HashMap<Long,Long> Getoffset(){
        return offset;
    }

}
