package com.example.demo.Algorithms.MapMatchingInterface.KdTree;

import java.util.Comparator;

public class kdpointcomprator implements Comparator<kdPoint> {

    int axis;

    public kdpointcomprator(int axis) {
        this.axis = axis;
    }


    @Override
    public int compare(kdPoint o1, kdPoint o2) {
        for (int inx = axis ; inx < axis+2 ; inx++) {
            if (o1.getAxix(inx%2) < o2.getAxix(inx%2))
                return -1;
            if (o1.getAxix(inx%2) > o2.getAxix(inx%2))
                return 1;
        }
        return 0;

    }
}
