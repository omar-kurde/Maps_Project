package com.example.demo.Algorithms.MapMatchingInterface.RTree;

import com.example.demo.Algorithms.MapMatchingInterface.MapMatchingEngine;
import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.temp.Edge;
import com.example.demo.preproccess.Graphs.NormalGraph;
import com.example.demo.preproccess.Graphs.TempGraph;
import javafx.util.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static com.example.demo.Algorithms.MapMatchingInterface.RTree.Projection.closestPointOnLine;

@Component
public class Rtree implements MapMatchingEngine {
    private RNode root;
    private final NormalGraph graph;
    private final REdgeFactory redgeFactory;
    private final int Min = 2 , Max =4;
    @Autowired
    Rtree(NormalGraph graph , REdgeFactory redgeFactory) {
        this.graph = graph;
        this.redgeFactory = redgeFactory;
        this.root = new leaf(Min,Max , null);
        for (Nodes Node : graph.NODES_LIST()){
            if (!Node.IsOnway()){
                continue;
            }
            for ( Long NextEdge : Node.GetOutEdges()){
                Edge edge = graph.GetEdge(NextEdge);
                REdge street = redgeFactory.create(edge);
                insert(street);
            }
        }
    }

    public void insert(SpatialObject e){
        RNode newNode = this.root.insert(e);
        if (newNode != null){ // add root
            branch newroot = new branch(Min,Max , null);
            newroot.Add_object(newNode);
            newroot.Add_object(root);
            newNode.SetParent(newroot);
            root.SetParent(newroot);
            root = newroot;
        }
    }



    public SpatialObject search(RPoint point){
        return search(point , new DoubleRef(Double.MAX_VALUE));
    }
    protected SpatialObject search(RPoint point , DoubleRef dis) {
        return search(point,dis , 0D);
    }

    protected SpatialObject search(RPoint point , DoubleRef dis , Double mn) {
        return root.search(point,dis ,mn);
    }

    @Override
    public Long ClosestNode(Double lat1 , Double lon1, TempGraph graph2){
        REdge edge = (REdge) search(new RPoint(lat1 , lon1));
        RPoint p = (RPoint) closestPointOnLine(edge.Start,  edge.End, new RPoint(lat1 , lon1));
        Long id=graph2.AddNode((REdge) edge, p);
        return id;
    }
    public List<REdge> ClosestEdges(Double lat1, Double lon1, int count){
        DoubleRef mx = new DoubleRef(Double.MAX_VALUE);
        Double mn=0D;
        List<REdge> l =new ArrayList<>();
        for (int i=1;i<=count;i++){
            l.add((REdge) search(new RPoint(lat1 , lon1) , mx , mn));
            mn=mx.value;
            mx.value = Double.MAX_VALUE;
        }
        return l;
    }


}
