package com.example.demo.Algorithms.MapMatchingInterface.RTree;

import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.temp.Edge;

public class REdge implements SpatialObject , Edge {

    Long id;
    public RPoint Start, End;
    Long n1 ,n2;
    Double wight;
    private boolean oneway ;

    Long WayId;
    REdge(Long id,Long Start, Long End , RPoint r1,RPoint r2) {
        this.id = id;
        n1=Start;
        n2=End;
        this.Start=r1;
        this.End=r2;
    }
    REdge(Edge edge,RPoint r1,RPoint r2) {
        this.id = edge.GetId();
        this.n1 = edge.GetStartNodeId();
        this.n2 = edge.GetEndNodeId();
        this.WayId = edge.GetWayId();
        this.wight = edge.GetWight();
        this.Start=r1;
        this.End=r2;

    }
    @Override
    public boolean oneWay(){
        return false;
    }

    @Override
    public Long GetWayId() {
        return this.WayId;
    }

    @Override
    public Double GetWight() {
        return this.wight;
    }

    @Override
    public Long GetStartNodeId() {
        return n1;
    }

    @Override
    public Long GetEndNodeId() {
        return n2;
    }

    @Override
    public Long GetId() {
        return id;
    }



    @Override
    public Rectangle GetMBR(){
        return new Rectangle(this.Start , this.End);
    }

}
