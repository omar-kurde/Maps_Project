package com.example.demo.Objects.temp;

import com.example.demo.preproccess.Graphs.Graph;
import com.example.demo.preproccess.Graphs.NormalGraph;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NormalEdgeFactory {
    private Graph graph;
    @Autowired
    public NormalEdgeFactory(NormalGraph normalGraph) {
        this.graph = normalGraph;
    }
    public Double Getcost(Long first , Long second){
        Double lat1 = Math.toRadians(graph.GetNode(first).GetLat());
        Double lon1 = Math.toRadians(graph.GetNode(first).GetLon());
        Double lat2 = Math.toRadians(graph.GetNode(second).GetLat());
        Double lon2 = Math.toRadians(graph.GetNode(second).GetLon());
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
    public Double Getcost(Long first , Long second,Graph graph){
        Double lat1 = Math.toRadians(graph.GetNode(first).GetLat());
        Double lon1 = Math.toRadians(graph.GetNode(first).GetLon());
        Double lat2 = Math.toRadians(graph.GetNode(second).GetLat());
        Double lon2 = Math.toRadians(graph.GetNode(second).GetLon());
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


    public Edge create(Long id,Long WayID,Long start,Long end,boolean oneway) {

        return  new NormalEdge( id, WayID, start, end, Getcost(start,end), oneway);

    }
    public Edge create(Long id,Long WayID,Long start,Long end,boolean oneway , Graph graph) {

        return  new NormalEdge( id, WayID, start, end, Getcost(start,end,graph), oneway);

    }


}
