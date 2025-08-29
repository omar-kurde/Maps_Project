package com.example.demo.Algorithms.MapMatchingInterface.RTree;

import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.temp.Edge;

public class REdge implements SpatialObject , Edge {

    RPoint Start, End;
    Nodes n1 ,n2;
    REdge(Nodes Start, Nodes End) {
        n1=Start;
        n2=End;
        this.Start = new RPoint(Start.GetLat() , Start.GetLon());
        this.End = new RPoint(End.GetLat() , End.GetLon());
    }
    @Override
    public Long GetIdStart(){
        return n1.GetID();
    }
    @Override
    public Long GetIdEnd(){
        return n2.GetID();
    }

    @Override
    public Rectangle GetMBR(){
        return new Rectangle(this.Start , this.End);
    }

}
