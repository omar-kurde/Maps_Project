package com.example.demo.Algorithms.MapMatchingInterface.RTree;

import com.example.demo.Objects.temp.Edge;
import com.example.demo.preproccess.Graphs.Graph;
import com.example.demo.preproccess.Graphs.NormalGraph;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class REdgeFactory {
    private Graph graph;

    @Autowired
    REdgeFactory(NormalGraph normalGraph) {
        this.graph = normalGraph;
    }

    public REdge create(Edge edge){
        double lat1 = graph.GetNode(edge.GetStartNodeId()).GetLat();
        double lng1= graph.GetNode(edge.GetStartNodeId()).GetLon();
        double lat2 = graph.GetNode(edge.GetEndNodeId()).GetLat();
        double lng2= graph.GetNode(edge.GetEndNodeId()).GetLon();

        return new REdge(edge,new RPoint(lat1,lng1), new RPoint(lat2,lng2));
    }
}
