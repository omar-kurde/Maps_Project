package com.example.demo.Algorithms.AlgorithemSelectors;

import com.example.demo.Algorithms.MapMatchingInterface.MapMatchingEngine;
import com.example.demo.Algorithms.RoutingAlgo.RoutingEngine;
import com.example.demo.preproccess.Graphs.Graph;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Component
public class AlgorithemSelectors {

    private final Map<String, Graph> Grapgs = new HashMap<>();
    private final Map<String, MapMatchingEngine> MapMatchingalgos = new HashMap<>();
    private final Map<String, RoutingEngine> RoutingAlgos = new HashMap<>();

    @Autowired
    public AlgorithemSelectors(List<Graph> graphs, List<MapMatchingEngine> mapping, List<RoutingEngine> routing) {
        for (Graph algo : graphs) {
            this.Grapgs.put(algo.getClass().getSimpleName(), algo);
        }
        for (MapMatchingEngine Match : mapping) {
            this.MapMatchingalgos.put(Match.getClass().getSimpleName(), Match);
        }
        for (RoutingEngine RoutingAlgo : routing) {
            this.RoutingAlgos.put(RoutingAlgo.getClass().getSimpleName(), RoutingAlgo);
        }
    }

    public MapMatchingEngine SelectBestMapMathcingAlgo(Double lat , Double lon) {
        return MapMatchingalgos.get("Rtree");
    }
    public Graph SelectBestGraph(Long Source , Long Target) {
        return Grapgs.get("NormalGraph");
    }
    public Graph SelectBestGraph() {
        return Grapgs.get("NormalGraph"); // temppp
    }
    public RoutingEngine SelectBestRoutingAlgo(Long Source , Long Target , Graph algo) {
        return RoutingAlgos.get("DijkstraEngine");
    }
    public RoutingEngine SelectBestRoutingAlgo(Graph algo) {
        return RoutingAlgos.get("DijkstraEngine"); //  tempppp
    }
}