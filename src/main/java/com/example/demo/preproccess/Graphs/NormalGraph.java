package com.example.demo.preproccess.Graphs;

import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.temp.Edge;
import com.example.demo.preproccess.OSMPreproccess.OsmApp;
import com.example.demo.Objects.Ways.Ways;
import javafx.util.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
@Component
public class NormalGraph implements Graph {
    private List<Nodes> nodes;
    private List<Ways> ways;
    private List<Edge> edges;
    private HashMap<Long,Long> offset;
    @Autowired
    public NormalGraph(OsmApp preproccess) {
        this.nodes = preproccess.GetNodes();
        this.edges = preproccess.GetEdges();
        this.ways = preproccess.GetWays();
        this.offset = preproccess.Getoffset();

    }

    @Override
    public List<Nodes> NODES_LIST() {
        return this.nodes;
    }
    @Override
    public List<Ways> WAYS_LIST() {
        return this.ways;
    }
    @Override
    public List<Edge> EDGES_LIST(){
        return this.edges;
    }
    @Override
    public  HashMap<Long,Long> OFFSET_HASHMAP(){
        return this.offset;
    }

    @Override
    public List<Long> PrevEdges(Long nodeid) {
        if (nodeid>=this.NODES_LIST().size()) {
            return new ArrayList<>();
        }
        int index = nodeid.intValue();
        return nodes.get(index).GetInEdges();
    }

    @Override
    public List<Long> NextEdges(Long nodeid) {
        if (nodeid>=this.NODES_LIST().size()) {
            return new ArrayList<>();
        }
        int index = nodeid.intValue();
        return nodes.get(index).GetOutEdges();
    }
    @Override
    public List<Long> NextNodes(Long nodeid) {
        List<Long> nextnodes  = new ArrayList<>();
        if (nodeid>=this.NODES_LIST().size()) {
            return nextnodes;
        }
        for (Long edge : this.NextEdges(nodeid)) {
            nextnodes.add(this.edges.get(edge.intValue()).GetEndNodeId());
        }
        return nextnodes;
    }
    @Override
    public List<Long> PrevNodes(Long nodeid){

        List<Long> prevnodes = new ArrayList<>();
        if (nodeid>=this.NODES_LIST().size()) {
            return prevnodes;
        }
        for (Long edge : this.PrevEdges(nodeid)) {
            this.edges.get(edge.intValue()).GetStartNodeId();
        }
        return prevnodes;
    }

    @Override
    public Long GetOldId(Long nodeid) {
        return nodes.get(nodeid.intValue()).GetOldId();
    }

    @Override
    public Long GetNewId(Long nodeid) {
        return nodes.get(nodeid.intValue()).GetID();
    }

    @Override
    public Nodes GetNode(Long id){
        return nodes.get(id.intValue());
    }
    @Override
    public Edge GetEdge(Long id){
        return edges.get(id.intValue());
    }
}
