package com.example.demo.Sessions;

import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.Paths.PathsInterface;
import com.example.demo.preproccess.Graphs.Graph;

import java.util.UUID;

public class RoutingSession {
    private String sessionId;
    private String progress ;
    private Nodes lastLocation;
    private PathsInterface route;
    private Graph graph;
    public RoutingSession() {
        this.sessionId = UUID.randomUUID().toString();
        this.progress = "started";
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getProgress() {
        return this.progress;
    }
    public void setProgress(String progress) {
        this.progress = progress;
    }
    public Nodes getLastLocation() {
        return this.lastLocation;
    }
    public void setLastLocation(Nodes lastLocation) {
        this.lastLocation = lastLocation;
    }
    public PathsInterface getRoute() {
        return this.route; // as reference
    }
    public void setRoute(PathsInterface route) {
        this.route = route;
    }
    public Graph getGraph() {
        return this.graph;
    }
    public void setGraph(Graph graph) {
        this.graph = graph;
    }




}
