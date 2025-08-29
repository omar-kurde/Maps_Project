package com.example.demo.Algorithms.MapMatchingInterface.RTree;

import java.util.List;

public class Rectangle{
    double minX , minY, maxX, maxY;

    Rectangle(double minX, double minY, double maxX, double maxY) {
        this.minX = minX;
        this.minY = minY;
        this.maxX = maxX;
        this.maxY = maxY;
    }

    Rectangle(){
        this.minX = Double.MAX_VALUE;
        this.minY = Double.MAX_VALUE;
        this.maxX = Double.MIN_VALUE;
        this.maxY = Double.MIN_VALUE;
    }
    Rectangle(RPoint p1 , RPoint p2 ){
        this.minX = Math.min(p1.GetLat() , p2.GetLat());
        this.maxX = Math.max(p1.GetLat() , p2.GetLat());
        this.minY = Math.min(p1.GetLng() , p2.GetLng());
        this.maxY = Math.max(p1.GetLng() , p2.GetLng());

    }
    public void AddPoint(RPoint point){
        this.minX = Math.min(minX  ,point.GetLat());
        this.minY = Math.min(minX  ,point.GetLng());
        this.maxX = Math.max(maxX  ,point.GetLat());
        this.maxY = Math.max(maxY  ,point.GetLng());
    }
    public void AddRect(RNode node){
        this.minX = Math.min(minX  ,node.GetMBR().GetMinX());
        this.minY = Math.min(minY  ,node.GetMBR().GetMinY());
        this.maxX = Math.max(maxX  ,node.GetMBR().GetMaxX());
        this.maxY = Math.max(maxY  ,node.GetMBR().GetMaxY());
    }
    public void AddRect(Rectangle rect){
        this.minX = Math.min(minX  ,rect.GetMinX());
        this.minY = Math.min(minY  ,rect.GetMinY());
        this.maxX = Math.max(maxX  ,rect.GetMaxX());
        this.maxY = Math.max(maxY  ,rect.GetMaxY());
    }
    static Rectangle Union(Rectangle rect1 ,Rectangle rect2){
        Rectangle result = new Rectangle();
        result.AddRect(rect1);
        result.AddRect(rect2);
        return result;
    }
    static  double enlargement(Rectangle rect1 ,Rectangle rect2){
        return rect1.area() - Union(rect1,rect2).area();
    }
    static  double enlargement(List<SpatialObject> group , SpatialObject other){
        Rectangle result = new Rectangle();
        result.AddRect(other.GetMBR());
        for (SpatialObject obj : group){
            result = Union(result , obj.GetMBR());
        }
        return result.area();
    }
    static  double enlargement(List<RNode> group , RNode other){
        Rectangle result = new Rectangle();
        result.AddRect(other.GetMBR());
        for (RNode obj : group){
            if (obj == null)continue;
            result = Union(result , obj.GetMBR());
        }
        return result.area();
    }
    public double perimeter(){
        return (this.maxX - this.minX)*2  + (this.maxY - this.minY)*2;
    }
    public double area(){
        return (maxX - minX) * (maxY - minY);
    }
    public double distance(RPoint point){

        double lat1 = Math.toRadians(point.GetLat());
        double lon1 = Math.toRadians(point.GetLng());
        double lat2 = Math.toRadians(Math.max(GetMinX(), Math.min(point.GetLat(), GetMaxX())));
        double lon2 = Math.toRadians(Math.max(GetMinY(), Math.min(point.GetLng(), GetMaxY())));
        double dLat = lat2 - lat1;
        double dLon = lon2 - lon1;

        // apply formulae
        double a = Math.pow(Math.sin(dLat / 2), 2) +
                Math.pow(Math.sin(dLon / 2), 2) *
                        Math.cos(lat1) *
                        Math.cos(lat2);
        double rad = 6371;
        double c = 2 * Math.asin(Math.sqrt(a));

        return rad * c;
    }



    public double GetMaxX() {
        return maxX;
    }
    public double GetMaxY() {
        return maxY;
    }
    public double GetMinX() {
        return minX;
    }
    public double GetMinY() {
        return minY;
    }
}
