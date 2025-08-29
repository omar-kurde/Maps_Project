package com.example.demo.Objects.Nodes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javafx.util.Pair;
public abstract class Nodes {
    private Long id;
    private Long oldid;
    private Double Lat;
    private Double Lon;
    private List<Pair<Long,Double>> inedges = new ArrayList<>();
    private List<Pair<Long,Double>> outedges = new ArrayList<>();
    private List<Long> myWays = new ArrayList<>();
    private HashMap<String,String> tags = new HashMap<>();
    private boolean onway=false;
    public Nodes() {

    }
    public Nodes(Long id, Long oldid) {
        this.id = id;
        this.oldid = oldid;
    }


    public void SetID(Long id){
        this.id = id;
    }
    public Long GetID(){
        return id;
    }
    public void SetOldId(Long oldId){
        this.oldid = oldId;
    }
    public Long GetOldId(){
        return oldid;
    }

    public void SetLat(Double lat){
        this.Lat = lat;
    }
    public Double GetLat(){
        return Lat;
    }
    public void SetLon(Double lon){
        this.Lon = lon;
    }
    public Double GetLon(){
        return Lon;
    }

    public void AddInEdge(Pair<Long,Double> NextNode){
        inedges.add(NextNode);
    }
    public void AddOutEdge(Pair<Long,Double> PrevNode){
        outedges.add(PrevNode);
    }
    public void AddWay(Long id){
        myWays.add(id);
    }
    public List<Pair<Long,Double>> GetInEdges(){
        return inedges;
    }
    public List<Pair<Long,Double>> GetOutEdges(){
        return outedges;
    }
    public List<Long> GetWays(){
        return myWays;
    }

    public void SetTags(HashMap<String, String> tags){
        this.tags = tags;
    }
    public void AddTag(String key , String value){
        tags.put(key, value);
    }
    public String GetTag(String key){
        if(tags.containsKey(key)){
            return tags.get(key);
        }
        return null;
    }

    public boolean IsOnway(){
        return onway;
    }
    public void SetOnway(boolean onway){
        this.onway |= onway;
    }


}
