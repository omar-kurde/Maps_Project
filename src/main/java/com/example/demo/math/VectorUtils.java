package com.example.demo.math;

import com.example.demo.Objects.temp.Point;

public class VectorUtils {
    public static Point subtract(Point p1 , Point p2) {
        return p1.create(p1.GetLat() - p2.GetLat(), p1.GetLng() - p2.GetLng());
    }
    public static double dot(Point p1 , Point p2) {
        return p1.GetLat() * p2.GetLat() + p1.GetLng() * p2.GetLng();
    }
    public static Point scale(Point p1,double t) {
        return p1.create(p1.GetLat() * t, p1.GetLng() * t);
    }
    public static Point add(Point p1,Point p2) {
        return p1.create(p1.GetLat() + p2.GetLat(), p1.GetLng() + p2.GetLng());
    }
}
