package com.example.demo.Algorithms.MapMatchingInterface.RTree;

public interface RNode {


    boolean isLeaf();

    RNode GetParent();

    Rectangle GetMBR();

    RNode insert(SpatialObject spatialObject);
    SpatialObject search(RPoint point , DoubleRef dis);
    SpatialObject search(RPoint point ,DoubleRef dis , Double mn);
    void SetParent(RNode parent);

}
