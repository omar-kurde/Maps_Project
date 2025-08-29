package com.example.demo.preproccess.Graphs;

import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.Ways.Ways;
import javafx.util.Pair;

import java.util.HashMap;
import java.util.List;

public interface Graph {

    public List<Nodes> NODES_LIST();
    public List<Ways> WAYS_LIST();
    public HashMap<Long,Long> OFFSET_HASHMAP();
    public Nodes GetNode(Long id);
    public List<Pair<Long,Double>> NextSteps(Long nodeid);

    public List<Pair<Long,Double>> PreviousSteps(Long nodeid);

    public Long GetOldId(Long nodeid);

    public Long GetNewId(Long oldid);

}
