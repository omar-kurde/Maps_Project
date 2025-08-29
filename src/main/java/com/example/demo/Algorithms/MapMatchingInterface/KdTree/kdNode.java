package com.example.demo.Algorithms.MapMatchingInterface.KdTree;

public class kdNode implements Comparable<kdNode>{
    public Long id;
    public kdPoint point;
    public kdNode left , right;
    public kdNode(kdPoint point) {
        this.point = point;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public Long getId() {
        return id;
    }

    @Override
    public int compareTo(kdNode other) {
        for (int d = 0 ; d < 2 ; d++){
            if (this.point.getAxix(d) < other.point.getAxix(d))
                return -1;
            else if (this.point.getAxix(d) > other.point.getAxix(d)){
                return 1;
            }
        }
        return 0;
    }
}
