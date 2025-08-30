package com.example.demo.preproccess.Graphs;

import com.example.demo.Algorithms.MapMatchingInterface.RTree.REdge;
import com.example.demo.Algorithms.MapMatchingInterface.RTree.RPoint;
import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.Nodes.NormalNode;
import com.example.demo.Objects.Ways.Ways;
import com.example.demo.Objects.temp.Edge;
import com.example.demo.Objects.temp.NormalEdge;
import com.example.demo.Objects.temp.NormalEdgeFactory;
import javafx.util.Pair;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TempGraph implements Graph {

    private Graph graph;
    private Long presizeNodes;
    private Long presizeEdges;
    private List<Nodes> TempNodes;
    private List<Edge> TempEdges;

        private HashMap<Long, Long> TempNext , TempPrev; // SECOND STEP TO KEY : NODE ,  VALUE :Edge
    NormalEdgeFactory normalEdgeFactory;
    public TempGraph(Graph graph) {
        this.graph = graph;
        this.normalEdgeFactory = new NormalEdgeFactory((NormalGraph) graph);
        this.presizeNodes = (long) graph.NODES_LIST().size();
        this.presizeEdges = (long) graph.EDGES_LIST().size();
        this.TempNodes = new ArrayList<>();
        this.TempEdges = new ArrayList<>();
        this.TempNext = new HashMap<>();
        this.TempPrev = new HashMap<>();
    }
    public Nodes CreateNode(RPoint point){
        Nodes node = new NormalNode();
        node.SetID((long)presizeNodes + TempNodes.size());
        node.SetLat(point.GetLat());
        node.SetLon(point.GetLng());
        TempNodes.add(node);
        return node;
    }

    // i wan't  to check if the edge is one way or two way
    public void ForwordSplitEdge(Edge edge, Nodes node){
        Edge FirstPart =  normalEdgeFactory.create(presizeEdges + TempEdges.size() , edge.GetWayId() , edge.GetStartNodeId(),node.GetID() , edge.oneWay(),this);
        Edge SecondPart = normalEdgeFactory.create(presizeEdges + TempEdges.size() , edge.GetWayId() , node.GetID(),edge.GetEndNodeId(),edge.oneWay(),this);
        TempEdges.add(FirstPart);
        TempEdges.add(SecondPart);
        TempNext.put(FirstPart.GetStartNodeId() , FirstPart.GetId());
        TempPrev.put(FirstPart.GetEndNodeId() , FirstPart.GetId());
        TempNext.put(SecondPart.GetStartNodeId() , SecondPart.GetId());
        TempPrev.put(SecondPart.GetEndNodeId() , SecondPart.GetId());
        node.AddOutEdge(SecondPart.GetId());
        node.AddInEdge(FirstPart.GetId());

    }
    public void BackwardSplitEdge(Edge edge, Nodes node){
        Edge FirstPart = normalEdgeFactory.create(presizeEdges + TempEdges.size() , edge.GetWayId() , node.GetID() , edge.GetStartNodeId() , edge.oneWay() ,this );
        Edge SecondPart = normalEdgeFactory.create(presizeEdges + TempEdges.size() , edge.GetWayId() ,edge.GetEndNodeId() , node.GetID(),edge.oneWay(),this);
        TempEdges.add(FirstPart);
        TempEdges.add(SecondPart);
        TempNext.put(FirstPart.GetStartNodeId() , FirstPart.GetId());
        TempPrev.put(FirstPart.GetEndNodeId() , FirstPart.GetId());
        TempNext.put(SecondPart.GetStartNodeId() , SecondPart.GetId());
        TempPrev.put(SecondPart.GetEndNodeId() , SecondPart.GetId());
        node.AddOutEdge(FirstPart.GetId());
        node.AddInEdge(SecondPart.GetId());
    }
    public Long  AddNode(REdge edge , RPoint point){
        Nodes node = CreateNode(point);
        ForwordSplitEdge(edge, node);

        if (!edge.oneWay()){
            BackwardSplitEdge(edge, node);
        }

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
    public List<Edge> EDGES_LIST() {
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

    @Override
    public List<Long> PrevNodes(Long nodeid) {

        List<Long> prev = new ArrayList<>(graph.PrevNodes(nodeid));
        if (TempPrev.containsKey(nodeid)){
            Long prevNode = this.GetEdge(TempPrev.get(nodeid)).GetStartNodeId();
            prev.add(prevNode);
        }
        return prev;
    }
    @Override
    public List<Long> PrevEdges(Long nodeid) {
        List<Long> prev = new ArrayList<>(graph.PrevEdges(nodeid));
        if (TempPrev.containsKey(nodeid)){
            Long prevNode = this.GetEdge(TempPrev.get(nodeid)).GetId();
            prev.add(prevNode);
        }
        return prev;
    }

    @Override
    public List<Long> NextNodes(Long nodeid) {

        List<Long> next = new ArrayList<>(graph.NextNodes(nodeid));
        if (TempNext.containsKey(nodeid)){
            Long nextNode = this.GetEdge(TempNext.get(nodeid)).GetEndNodeId();
            next.add(nextNode);
        }
        return next;
    }
    @Override
    public List<Long> NextEdges(Long nodeid) {


        List<Long> next = new ArrayList<>(graph.NextEdges(nodeid));
        if (TempNext.containsKey(nodeid)){
            Long nextNode = this.GetEdge(TempNext.get(nodeid)).GetId();
            next.add(nextNode);
        }
        return next;
    }


    public Nodes GetNode(Long id){
        if (id< presizeNodes)
           return graph.NODES_LIST().get(id.intValue());
        return TempNodes.get((id.intValue()-presizeNodes.intValue()));
    }

    public Edge GetEdge(Long id){
        if (id< presizeEdges)
            return graph.EDGES_LIST().get(id.intValue());
        return TempEdges.get((id.intValue()-presizeEdges.intValue()));

    }




}
