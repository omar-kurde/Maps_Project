package com.example.demo.Objects.temp;

public class NormalEdge implements Edge {

    private Long Id,WayId,StartId,EndId;
    private boolean oneway ;
    Double Weight;

    public NormalEdge(Long id,Long WayID,Long start,Long end,Double distacnce,boolean oneway) {
        this.oneway = oneway;
        this.WayId = WayID;
        this.Id = id;
        this.StartId = start;
        this.EndId = end;
        this.Weight = distacnce;
    }
    @Override
    public Long GetWayId(){
        return this.WayId;
    }
    @Override
    public Double GetWight()
    {
        return this.Weight;
    }
    @Override
    public Long GetId(){
        return this.Id;
    }
    @Override
    public Long GetStartNodeId(){
        return this.StartId;
    }
    @Override
    public Long GetEndNodeId(){
        return this.EndId;
    }
    @Override
    public boolean oneWay(){
        return this.oneway;
    }



}

