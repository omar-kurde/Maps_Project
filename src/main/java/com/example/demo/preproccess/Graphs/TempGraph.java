package com.example.demo.preproccess.Graphs;

import com.example.demo.Algorithms.MapMatchingInterface.RTree.REdge;
import com.example.demo.Algorithms.MapMatchingInterface.RTree.RPoint;
import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.Nodes.NormalNode;
import com.example.demo.Objects.Ways.Ways;
import javafx.util.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TempGraph implements Graph {

    private Graph graph;
    private int presize;
    private List<Nodes> TempNodes;
    private HashMap<Long, Pair<Long,Double>> TempNext , TempPrev;

    public TempGraph(Graph graph) {
        this.graph = graph;
        this.presize = graph.NODES_LIST().size();
        this.TempNodes = new ArrayList<>();
        this.TempNext = new HashMap<>();
        this.TempPrev = new HashMap<>();
    }
    public Nodes CreateNode(RPoint point){
        Nodes node = new NormalNode();
        node.SetID((long)presize + TempNodes.size());
        node.SetLat(point.GetLat());
        node.SetLon(point.GetLng());
        TempNodes.add(node);
        return node;
    }


    public Long  AddNode(REdge edge , RPoint point){
        Nodes node = CreateNode(point);
        TempNext.put(edge.GetIdStart() , new Pair<>(node.GetID(),Getcost(edge.GetIdStart(),node.GetID())));
        node.AddInEdge(new Pair<>(edge.GetIdStart(),Getcost(edge.GetIdStart(),node.GetID())));
        TempPrev.put(edge.GetIdEnd() , new Pair<>(node.GetID(),Getcost(edge.GetIdEnd(),node.GetID())));
        node.AddOutEdge(new Pair<>(edge.GetIdEnd() , Getcost(edge.GetIdEnd(),node.GetID())));
        // tempp-------------------------------------------------------------------
        TempPrev.put(edge.GetIdStart() , new Pair<>(node.GetID(),Getcost(edge.GetIdStart(),node.GetID())));
        node.AddOutEdge(new Pair<>(edge.GetIdStart(),Getcost(edge.GetIdStart(),node.GetID())));
        TempNext.put(edge.GetIdEnd() , new Pair<>(node.GetID(),Getcost(edge.GetIdEnd(),node.GetID())));
        node.AddInEdge(new Pair<>(edge.GetIdEnd() , Getcost(edge.GetIdEnd(),node.GetID())));

        // --------------------------------------------------------

        return node.GetID();
    }
    public Double Getcost(Long first , Long second){
        Double lat1 = Math.toRadians(GetNode(first).GetLat());
        Double lon1 = Math.toRadians(GetNode(first).GetLon());
        Double lat2 = Math.toRadians(GetNode(second).GetLat());
        Double lon2 = Math.toRadians(GetNode(second).GetLon());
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

    @Override
    public HashMap<Long, Long> OFFSET_HASHMAP() {
        return null;
    }

    @Override
    public List<Nodes> NODES_LIST() {
        return List.of();
    }

    @Override
    public List<Ways> WAYS_LIST() {
        return List.of();
    }

    @Override
    public Long GetOldId(Long nodeid) {
        return 0L;
    }

    @Override
    public Long GetNewId(Long oldid) {
        return 0L;
    }

    public List<Pair<Long,Double>> PreviousSteps(Long nodeid) {
        if (nodeid>=presize)
            return GetNode(nodeid).GetOutEdges();

        int index = nodeid.intValue();
        List<Pair<Long,Double>>  prev = new ArrayList<>();
        for (Pair<Long,Double>  p :graph.NODES_LIST().get(index).GetInEdges()){
            prev.add(p);
        }
        if (TempPrev.containsKey(nodeid)){
            prev.add(TempPrev.get(nodeid));

        }
        return prev;
    }


    public List<Pair<Long,Double>> NextSteps(Long nodeid) {
        if (nodeid>=presize)
            return GetNode(nodeid).GetInEdges();

        int index = nodeid.intValue();

        List<Pair<Long,Double>>  next = new ArrayList<>();
        for (Pair<Long,Double>  p :graph.NODES_LIST().get(index).GetOutEdges()){
            next.add(p);
        }
        if (TempNext.containsKey(nodeid)){
            next.add(TempNext.get(nodeid));

        }
        return next;
    }

    public Nodes GetNode(Long id){
        if (id< presize)
           return graph.NODES_LIST().get(id.intValue());
        return TempNodes.get(id.intValue()-presize);
    }





}
