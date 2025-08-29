package com.example.demo.Algorithms.MapMatchingInterface.RTree;

import java.util.ArrayList;
import java.util.List;

import static com.example.demo.Algorithms.MapMatchingInterface.RTree.Projection.closestPointOnLine;

public class leaf  implements RNode{
    private int Max,Min,size;
    private boolean leaf;
    private RNode parent;
    Rectangle rect;
    private List<SpatialObject> children;
    public leaf(int Min, int Max, RNode parent) {
        this.size=0;
        this.leaf=false;
        this.Max=Max;
        this.Min=Min;
        this.parent=parent;
        this.children=new ArrayList<>();
        this.rect = new Rectangle();
    }


    public void UpdateChildren(List<SpatialObject> ch){
        children.clear();
        rect = new Rectangle();
        this.size = 0;
        for (SpatialObject child : ch) {
            Add_object(child);
        }

    }

    @Override
    public boolean isLeaf() {
        return leaf;
    }

    public int GetSize() {
        return size;
    }

    public void Add_object(SpatialObject obj) {
        this.children.add(obj);
        UpdateSize(1);
        rect.AddRect(obj.GetMBR());
    }

    public RNode insert(SpatialObject obj) {
        Add_object(obj);
        if (this.size > Max) {
            return split();
        }
        return null;
    }

    private RNode split(){

        List<SpatialObject> cur = new ArrayList<>();
        List<SpatialObject> neww = new ArrayList<>();
        SpatialObject seed1 =null,seed2=null;
        double worst=-1;
        List<SpatialObject> temp = new ArrayList<>(this.children);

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

        for (SpatialObject obj : temp){
            double enalr1 = Rectangle.enlargement(cur , obj);
            double enalr2 = Rectangle.enlargement(neww , obj);
            if (enalr1 < enalr2){
                cur.add(obj);
            }
            else
                neww.add(obj);
        }
        UpdateChildren(cur);
        leaf newNode = new leaf(Min,Max ,this.GetParent());
        newNode.UpdateChildren(neww);
        return newNode;


    }
    @Override
    public SpatialObject search(RPoint point,DoubleRef dis){
        return search(point , dis,0D);

    }
    @Override
    public SpatialObject search(RPoint point , DoubleRef dis,Double d) {
        List<SpatialObject> temp = new ArrayList<>(this.children);
        temp.sort((o1, o2) -> o1.GetMBR().distance(point) <o2.GetMBR().distance(point) ? 1 : -1 );
        SpatialObject best = null;

        for (SpatialObject child : temp){
            if (child.GetMBR().distance(point) > dis.value )
                continue;
            Double cost = ((RPoint)point).distance((RPoint) closestPointOnLine(
                    ((REdge)child).Start,((REdge)child).End , point));

            if (cost<=d)continue;
            if (cost<dis.value){
                dis.value = cost;
                best = child;
            }
        }
        return best;
    }


    @Override
    public RNode  GetParent() {
        return this.parent;
    }
    public void SetParent(RNode parent){
        this.parent=parent;
    }
    public List<SpatialObject> GetChildren(){
        return this.children;
    }

    private void UpdateSize(int value){
        size+=value;
    }
    public Rectangle GetMBR(){
        return this.rect;
    }

}
