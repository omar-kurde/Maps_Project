package com.example.demo.Algorithms.MapMatchingInterface.KdTree;

public class kdPoint implements Comparable<kdPoint>{
    Double[] coordinates;

    public kdPoint(Double... coordinates) {
        this.coordinates = coordinates;
    }
    public Double getAxix(int axis){
        return coordinates[axis];
    }

    public Double Distance(kdPoint other){
        Double sum = 0D;
        for (int i = 0; i < coordinates.length; i++) {
            Double diff = coordinates[i] - other.coordinates[i];
            sum += diff * diff;
        }
        return sum;

    }
    @Override
    public int compareTo(kdPoint other) {
        for (int d = 0 ; d < 2 ; d++){
            if (this.getAxix(d) < other.getAxix(d))
                return -1;
            else if (this.getAxix(d) > other.getAxix(d)){
                return 1;
            }
        }
        return 0;
    }





}
