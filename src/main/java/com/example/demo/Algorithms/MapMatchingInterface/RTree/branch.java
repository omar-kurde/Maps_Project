package com.example.demo.Algorithms.MapMatchingInterface.RTree;

import java.util.ArrayList;
import java.util.List;

public class branch implements RNode{
    private int Max,Min,size;
    private boolean leaf;
    private RNode parent;
    private List<RNode> children;
    Rectangle rect;
    public branch(int Min, int Max, RNode parent) {
        this.size=0;
        this.leaf=false;
        this.Max=Max;
        this.Min=Min;
        this.children = new ArrayList<>();
        this.parent=parent;
        this.rect = new Rectangle();

    }
    public void UpdateChildren(List<RNode> ch){
        children.clear();
        rect = new Rectangle();
        this.size = 0;
        for (RNode child : ch) {
            Add_object(child);
        }

    }

    public void Add_object(RNode obj){
        this.children.add(obj);
        UpdateSize(1);
        rect.AddRect(obj);

    }
    private RNode chooseChild(SpatialObject obj){
        RNode best = null;
        double bestperimeter = Double.MAX_VALUE;

        for (RNode child : children){
            double temp = Rectangle.Union(child.GetMBR() ,obj.GetMBR()).perimeter() - child.GetMBR().perimeter();
            if (temp < bestperimeter){
                best = child;
                bestperimeter = temp;
            }
        }
        return best;
    }
    public RNode insert(SpatialObject obj){
        RNode next = chooseChild(obj);
        RNode newChild =  next.insert(obj);
        rect.AddRect(next);

        if (newChild != null){
            Add_object(newChild);
        }
        if (this.size > Max){
            return split();
        }
        return null;
    }
    RNode split(){
        List<RNode> cur = new ArrayList<>();
        List<RNode> neww = new ArrayList<>();
        RNode seed1 =null,seed2=null;
        double worst=-1;
        List<RNode> temp = new ArrayList<>(this.children);

        for (int i =0;i<temp.size() ; i++){
            for (int j=i+1;j<temp.size();j++){
                Rectangle rect1 =  temp.get(i).GetMBR();
                Rectangle rect2 = temp.get(j).GetMBR();
                Rectangle comp = Rectangle.Union(rect1,rect2);
                double cost = comp.area() - rect1.area() - rect2.area();
                if (cost > worst){
                    worst=cost;
                    seed1  = temp.get(i);
                    seed2 = temp.get(j);
                }
            }
        }
        cur.add(seed1);
        neww.add(seed2);
        temp.remove(seed1);
        temp.remove(seed2);

        for (RNode obj : temp){
            double enalr1 = Rectangle.enlargement(cur , obj);
            double enalr2 = Rectangle.enlargement(neww , obj);
            if (enalr1 < enalr2){
                cur.add(obj);
            }
            else
                neww.add(obj);
        }
        UpdateChildren(cur);
        branch newNode = new branch(Min,Max ,this.GetParent());
        newNode.UpdateChildren(neww);
        return newNode;

    }

    @Override
    public SpatialObject search(RPoint point ,DoubleRef dis){
        return search(point,dis,0D);
    }

    @Override
    public SpatialObject search(RPoint point ,DoubleRef dis,Double d){
        List<RNode> temp = new ArrayList<>(this.children);
        temp.sort((o1, o2) -> o1.GetMBR().distance(point) <o2.GetMBR().distance(point) ? 1 : -1);
        SpatialObject best = null;

        for (RNode child : temp){
            if (child.GetMBR().distance(point) > dis.value)
                continue;
            SpatialObject MayBeBest = child.search(point , dis, d);
            if (MayBeBest == null)continue;
            best = MayBeBest;
        }
        return best;
    }

    @Override
    public boolean isLeaf() {
        return leaf;
    }
    public int GetSize(){
        return size;
    }

    @Override
    public RNode  GetParent(){
        return this.parent;
    }
    public void SetParent(RNode parent){
        this.parent=parent;
    }
    private void UpdateSize(int value){
        size+=value;
    }
    public List<RNode> GetChildren(){
        return this.children;
    }
    @Override
    public Rectangle GetMBR(){
        return this.rect;
    }

}
