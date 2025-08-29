package com.example.demo.Objects.Responses;

import com.example.demo.Objects.Paths.PathsInterface;
import com.example.demo.preproccess.Graphs.Graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class RoutingResponse {

    Graph graph;

    public RoutingResponse(Graph graph) {
        this.graph = graph;
    }
    public Map<String ,Object> GetResponse(PathsInterface path){

        List<double[]> responsePath = new ArrayList<>();
        for (Integer inx = 0 ; inx<path.Path().size(); inx++){
            Long id = path.Path().get(inx);
            Double lat = graph.GetNode(id).GetLat();
            Double lon = graph.GetNode(id).GetLon();
            responsePath.add(new double[]{lat,lon});
        }
        Map<String ,Object> response = new HashMap<>();
        response.put("path",responsePath);
        response.put("distance" , path.distance());
        return response;
    }
}
