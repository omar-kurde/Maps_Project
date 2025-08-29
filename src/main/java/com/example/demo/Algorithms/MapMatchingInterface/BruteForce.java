package com.example.demo.Algorithms.MapMatchingInterface;

import com.example.demo.preproccess.Graphs.NormalGraph;
import com.example.demo.preproccess.Graphs.TempGraph;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BruteForce implements MapMatchingEngine {
    @Autowired
    private NormalGraph graph;

    public Double Getcost(Double lat1 , Double lon1, Double lat2, Double lon2){

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        // convert to radians
        lat1 = Math.toRadians(lat1);
        lat2 = Math.toRadians(lat2);

        // apply formulae
        double a = Math.pow(Math.sin(dLat / 2), 2) +
                Math.pow(Math.sin(dLon / 2), 2) *
                        Math.cos(lat1) *
                        Math.cos(lat2);
        double rad = 6371;
        double c = 2 * Math.asin(Math.sqrt(a));
        return rad * c;

    }


    @Override
    public Long ClosestNode(Double lat1 , Double lon1, TempGraph graph2) {
        long startTime = System.nanoTime();

        Double MinDis = 1e9;
        Long Nodeid=-1L;
        for (Long inx = 0L ; inx< graph.NODES_LIST().size(); inx++) {
            if (!graph.GetNode(inx).IsOnway()){
                continue;
            }
            Double CurCost = Getcost(lat1,lon1,graph.GetNode(inx).GetLat() , graph.GetNode(inx).GetLon());
            if (CurCost < MinDis) {
                MinDis = CurCost;
                Nodeid = inx;
            }
        }
        long endtime = System.nanoTime();

        System.out.println("Time: " + (endtime - startTime)/1000000 + " ms");

        return Nodeid;
    }
}
