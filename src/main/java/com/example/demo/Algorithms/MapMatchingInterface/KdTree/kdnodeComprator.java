package com.example.demo.Algorithms.MapMatchingInterface.KdTree;

import java.util.Comparator;

public class kdnodeComprator implements Comparator<kdNode> {
    int axis;

    public kdnodeComprator(int axis) {
        this.axis = axis;
    }
    @Override
    public int compare(kdNode o1, kdNode o2) {
        for (int inx = axis ; inx < axis+2 ; inx++) {
            if (o1.point.getAxix(inx%2) < o2.point.getAxix(inx%2))
                return -1;
            if (o1.point.getAxix(inx%2) > o2.point.getAxix(inx%2))
                return 1;
        }
        return 0;

    }
}
