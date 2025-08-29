package com.example.demo.Algorithms.MapMatchingInterface.RTree;

import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.Objects.temp.Point;

public class RPoint implements Point {
    private double Lat, Lon;
    public RPoint(double Lat, double Lon) {
        this.Lat = Lat;
        this.Lon = Lon;
    }
    public RPoint(Nodes node) {
        this.Lat = node.GetLat();
        this.Lon = node.GetLon();
    }


    public double distance(RPoint point) {
        double lat1 = Math.toRadians(this.Lat);
        double lon1 = Math.toRadians(this.Lon);
        double lat2 = Math.toRadians(point.GetLat());
        double lon2 = Math.toRadians(point.GetLng());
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

    @Override
    public Double GetLat() {
        return this.Lat;
    }

    @Override
    public Double GetLng() {
        return this.Lon;
    }
    public void SetLat(double lat) {
         this.Lat=lat;
    }

    public void SetLng(double lon) {
         this.Lon=lon;
    }
    // طرح نقطتين لإنتاج متجه
    RPoint subtract(RPoint p) {
        return new RPoint(this.GetLat() - p.GetLat(), this.GetLng() - p.GetLng());
    }

    // ضرب متجهي dot product
    double dot(RPoint p) {
        return this.GetLat() * p.GetLat() + this.GetLng() * p.GetLng();
    }

    // ضرب متجه بسكالار
    RPoint scale(double t) {
        return new RPoint(this.GetLat() * t, this.GetLng() * t);
    }

    // جمع متجهين
    RPoint add(RPoint p) {
        return new RPoint(this.GetLat() + p.GetLat(), this.GetLng() + p.GetLng());
    }

    @Override
    public Point create(double lat ,double lon){
        return new RPoint(lat,lon);
    }
    @Override
    public String toString() {
        return "(" + GetLat() + ", " + GetLng() + ")";
    }
}
