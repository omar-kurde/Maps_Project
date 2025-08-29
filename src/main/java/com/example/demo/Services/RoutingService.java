package com.example.demo.Services;

import com.example.demo.Algorithms.MapMatchingInterface.MapMatchingEngine;
import com.example.demo.Algorithms.RoutingAlgo.RoutingEngine;
import com.example.demo.Objects.Paths.PathsInterface;
import com.example.demo.Objects.Requests.RouteRequest;
import com.example.demo.Objects.Responses.StartRoutingResponse;
import com.example.demo.Sessions.InMemorySessionRepository;
import com.example.demo.Sessions.RoutingSession;
import com.example.demo.preproccess.Graphs.NormalGraph;
import com.example.demo.preproccess.Graphs.TempGraph;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class RoutingService {
    InMemorySessionRepository repository;
    RoutingEngine routingEngine;
    MapMatchingEngine matchingEngine;
    NormalGraph normalGraph;


    @Autowired
    public RoutingService(InMemorySessionRepository repository , RoutingEngine routingEngine , @Qualifier("rtree") MapMatchingEngine matchingEngine , NormalGraph normalGraph) {
        this.repository = repository;
        this.routingEngine = routingEngine;
        this.matchingEngine = matchingEngine;
        this.normalGraph = normalGraph;
    }

    public Map<String,Object> StartRouting(RouteRequest request) {
        RoutingSession session = new RoutingSession();
        TempGraph graph = new TempGraph(normalGraph);
        Long startId = matchingEngine.ClosestNode(request.startLat, request.startLng , graph);
        Long endId = matchingEngine.ClosestNode(request.endLat, request.endLng, graph);
        PathsInterface path = routingEngine.ShortestPath(startId,endId,graph);
        session.setGraph(graph);
        session.setRoute(path);
        session.setLastLocation(graph.GetNode(startId));
        return new StartRoutingResponse().GetRespons(session);
    }

//    public Map<String,Object> UpdateRouting(RouteRequest request) {
//
//    }
}
