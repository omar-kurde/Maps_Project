package com.example.demo.Algorithms.RoutingAlgo;

import com.example.demo.Objects.Paths.PathsInterface;
import com.example.demo.preproccess.Graphs.Graph;

public interface RoutingEngine {
    PathsInterface ShortestPath(Long sorces , Long target , Graph graph);
}

