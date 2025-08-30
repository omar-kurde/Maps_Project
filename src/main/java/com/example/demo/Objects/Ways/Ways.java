package com.example.demo.Objects.Ways;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public abstract class Ways {
    private Long id;
    private Long oldid;
    private List<Long> myNodes = new ArrayList<>();
    private HashMap<String,String> tags = new HashMap<>();
    private boolean oneway;
    public Ways() {

    }
    public Ways(Long id , Long oldid ) {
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

    public void AddTag(String key , String value){
        tags.put(key, value);
    }
    public void SetTags(HashMap<String, String> tags){
        this.tags = tags;
    }
    public boolean containsTag(String key){
        return tags.containsKey(key);
    }
    public String GetTag(String key){
        if(tags.containsKey(key)){
            return tags.get(key);
        }
        return null;
    }





    public void AddNode(Long id){
        myNodes.add(id);
    }

    public Long NumberOFNodes(){
        return (long)myNodes.size();
    }
    public boolean oneWay(){
        return oneway;
    }
    public void setOneWay(boolean oneway){
        this.oneway = oneway;
    }
    public Long GetNode(int idx){
        return myNodes.get(idx);
    }
    public List<Long> GetAllNodes(){
        return myNodes;
    }

}
