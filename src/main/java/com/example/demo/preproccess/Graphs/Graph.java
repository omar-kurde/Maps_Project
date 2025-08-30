package com.example.demo.preproccess.Graphs;

import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.Ways.Ways;
import com.example.demo.Objects.temp.Edge;

import java.util.HashMap;
import java.util.List;

public interface Graph {
    public List<Nodes> NODES_LIST();
    public List<Edge> EDGES_LIST();

    public List<Ways> WAYS_LIST();
    public HashMap<Long,Long> OFFSET_HASHMAP();
    public Nodes GetNode(Long id);
    public Edge GetEdge(Long id);
    public List<Long> NextEdges(Long nodeid);

    public List<Long> NextNodes(Long nodeid);

    public List<Long> PrevEdges(Long nodeid);
    public List<Long> PrevNodes(Long nodeid);

    public Long GetOldId(Long nodeid);

    public Long GetNewId(Long oldid);

}
