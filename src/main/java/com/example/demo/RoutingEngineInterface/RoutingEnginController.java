package com.example.demo.RoutingEngineInterface;

import com.example.demo.Algorithms.AlgorithemSelectors.AlgorithemSelectors;
import com.example.demo.Algorithms.MapMatchingInterface.MapMatchingEngine;
import com.example.demo.Algorithms.MapMatchingInterface.RTree.REdge;
import com.example.demo.Algorithms.MapMatchingInterface.RTree.Rtree;
import com.example.demo.Algorithms.RoutingAlgo.DijkstraEngine;
import com.example.demo.Algorithms.RoutingAlgo.RoutingEngine;
import com.example.demo.Objects.Paths.NormalPath;
import com.example.demo.Objects.Paths.PathsInterface;
import com.example.demo.Objects.Requests.RouteRequest;
import com.example.demo.Objects.Responses.RoutingResponse;
import com.example.demo.preproccess.Graphs.NormalGraph;
import com.example.demo.preproccess.Graphs.TempGraph;
import com.example.demo.preproccess.Graphs.Graph;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController

public class RoutingEnginController {
    @Autowired
    AlgorithemSelectors selector;
    @Autowired
    Rtree rtree;
    @Autowired
    NormalGraph graph;
    @Autowired
    DijkstraEngine algo;
//
//    public RoutingEnginController() {
//
//    }



    @PostMapping("/route")
    public Map<String,Object> Routing(@RequestBody RouteRequest request){
        MapMatchingEngine MathcingSources = selector.SelectBestMapMathcingAlgo(request.startLat , request.startLng);
        MapMatchingEngine MathcingTarget = selector.SelectBestMapMathcingAlgo(request.endLat , request.endLng);
        Graph graph1 = selector.SelectBestGraph();

         TempGraph graph = new TempGraph(graph1);
         Long Start = MathcingSources.ClosestNode(request.startLat , request.startLng , graph);
         Long End = MathcingTarget.ClosestNode(request.endLat , request.endLng , graph);

         RoutingEngine Algo = selector.SelectBestRoutingAlgo(graph);
         PathsInterface path =  Algo.ShortestPath(Start , End , graph);
         return new RoutingResponse(graph).GetResponse(path);
    }
    @PostMapping("mapping")
    public Map<String,Object> mapping(@RequestBody RouteRequest request){
        System.out.println(request.startLat +" "+request.startLng);
        MapMatchingEngine MathcingSources = selector.SelectBestMapMathcingAlgo(request.startLat , request.startLng);
        Graph graph1 = selector.SelectBestGraph();
        TempGraph graph = new TempGraph(graph1);
        Long Start = MathcingSources.ClosestNode(request.startLat , request.startLng , graph);
        NormalPath path = new NormalPath();
        path.AddNode(Start);
        System.out.println(path.Path());
        return new RoutingResponse(graph).GetResponse(path);
    }


    @PostMapping("closest")
    public List<Map<String,Object>> closest(@RequestBody RouteRequest request){
        List<Map<String,Object>> l = new ArrayList<>();
        List<REdge> l2 = rtree.ClosestEdges(request.startLat, request.startLng , 10);

        for (REdge e : l2) {
            Long s1 = e.GetStartNodeId();
            Long e1 = e.GetEndNodeId();
            PathsInterface path =  algo.ShortestPath(s1,e1 , graph);
           l.add(new RoutingResponse(graph).GetResponse(path));

        }
        return l;

    }


}

