package com.example.demo.preproccess.OSMPreproccess;

import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.Nodes.NormalNode;
import com.example.demo.Objects.Ways.Ways;
import com.example.demo.Objects.Ways.NormalWay;
import com.example.demo.Objects.temp.Edge;
import com.example.demo.Objects.temp.NormalEdge;
import com.example.demo.Objects.temp.NormalEdgeFactory;
import com.slimjars.dist.gnu.trove.list.TLongList;
import com.slimjars.dist.gnu.trove.list.array.TLongArrayList;
import de.topobyte.osm4j.core.access.OsmIterator;
import de.topobyte.osm4j.core.model.iface.EntityContainer;
import de.topobyte.osm4j.core.model.iface.EntityType;
import de.topobyte.osm4j.core.model.iface.OsmNode;
import de.topobyte.osm4j.core.model.iface.OsmWay;
import de.topobyte.osm4j.core.model.util.OsmModelUtil;
import de.topobyte.osm4j.pbf.seq.PbfIterator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
@Component
public class OsmApp {
    private final List<Nodes> allNodes = new ArrayList<>();
    private final List<Ways> allWays  = new ArrayList<>();
    private final List<Edge> allEdges = new ArrayList<>();
    private Long CounterNodes = 0L;
    private Long CounterWays = 0L;
    private Long CounterEdges = 0L;
    private final HashMap<Long, Long> offset  = new HashMap<>();



    public OsmApp() throws IOException {
//        OsmIterator iterator = new OsmXmlIterator("C:\\Users\\omark\\Desktop\\jordan-latest.osm", false);
        String filename = "C:\\Users\\omark\\Downloads\\jordan-latest.osm (2).pbf";
        InputStream input = new FileInputStream(filename);
        OsmIterator iterator = new PbfIterator(input, true);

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
    public Edge CreateEdge(Long from, Long to,Long WayId) {
        NormalEdge NEWEdge = new NormalEdge(CounterEdges++ , WayId , from, to , Getcost(from,to),allWays.get(WayId.intValue()).oneWay());
        allEdges.add(NEWEdge);
        return NEWEdge;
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
            ForwardEdge(way.GetNode(idx) , way.GetNode(idx+1) , way.GetID());
        }
    }

    public void BackwardLinks(Ways way) {
        for (int idx = (way.NumberOFNodes().intValue())-1 ; idx >0 ; idx++) {
            ForwardEdge(way.GetNode(idx) , way.GetNode(idx-1), way.GetID());
        }
    }

    public void BidirectionalLinks(Ways way) {
        for (int idx = 0 ; idx < way.NumberOFNodes()-1 ; idx++) {
            BidirectionalEdge(way.GetNode(idx) , way.GetNode(idx+1) , way.GetID());
        }
    }
    public void ForwardEdge(Long source , Long target,Long WayId) {
        Edge edge = CreateEdge(source, target, WayId);

        allNodes.get(Math.toIntExact(source)).AddOutEdge(edge.GetId());
        allNodes.get(Math.toIntExact(target)).AddInEdge(edge.GetId());
    }
    public void BackwardEdge(Long source , Long target,Long WayId){
        Edge edge = CreateEdge(target, source, WayId);
        allNodes.get(Math.toIntExact(source)).AddInEdge(edge.GetId());
        allNodes.get(Math.toIntExact(target)).AddOutEdge(edge.GetId());
    }
    public void BidirectionalEdge(Long source , Long target,Long WayId) {
        ForwardEdge(source,target,WayId);
        BackwardEdge(source,target,WayId);
    }

    public void CreateGraph() {
        for (int wayid = 0; wayid < allWays.size(); wayid++) {
            String dir = allWays.get(wayid).GetTag("oneway");
            if (dir == null || dir.isEmpty() || dir.equals("no")) {
                allWays.get(wayid).setOneWay(false);
                BidirectionalLinks(allWays.get(wayid));
            }
            else if (dir.equals("yes")){
                allWays.get(wayid).setOneWay(true);
                ForwardLinks(allWays.get(wayid));
            }
            else if (dir.equals("-1")){
                allWays.get(wayid).setOneWay(true);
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
    public List<Edge> GetEdges() {
        return allEdges;
    }
    public  HashMap<Long,Long> Getoffset(){
        return offset;
    }

}
