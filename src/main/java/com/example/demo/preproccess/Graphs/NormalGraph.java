package com.example.demo.preproccess.Graphs;

import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.preproccess.OSMPreproccess.OsmApp;
import com.example.demo.Objects.Ways.Ways;
import javafx.util.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
@Component
public class NormalGraph implements Graph {
    private List<Nodes> nodes;
    private List<Ways> ways;
    private HashMap<Long,Long> offset;
    @Autowired
    public NormalGraph(OsmApp preproccess) {
        this.nodes = preproccess.GetNodes();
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
    public  HashMap<Long,Long> OFFSET_HASHMAP(){
        return this.offset;
    }

    @Override
    public List<Pair<Long,Double>> PreviousSteps(Long nodeid) {
        int index = nodeid.intValue(); // تحويل Long إلى int
        return nodes.get(index).GetInEdges();
    }

    @Override
    public List<Pair<Long,Double>> NextSteps(Long nodeid) {
        int index = nodeid.intValue(); // تحويل Long إلى int
        return nodes.get(index).GetOutEdges();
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
}
