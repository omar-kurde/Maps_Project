package com.example.demo.Objects.Paths;


import java.util.ArrayList;
import java.util.List;

public class NormalPath implements PathsInterface{
    private List<Long> path;
    private Double cost;
    public NormalPath(){
        this.cost = 0.0;
        this.path = new ArrayList<Long>();
    }
    @Override
    public double distance() {
        return cost;
    }

    @Override
    public List<Long> Path() {
        return path;
    }

    public void AddNode(Long nodeid){
        this.path.add(nodeid);
    }
    public void updatecost(Double Newcost){
        this.cost = Newcost;
    }



}
