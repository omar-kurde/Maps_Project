package com.example.demo.Algorithms.MapMatchingInterface.KdTree;

import com.example.demo.Algorithms.MapMatchingInterface.MapMatchingEngine;
import com.example.demo.Objects.Nodes.Nodes;
import com.example.demo.preproccess.Graphs.NormalGraph;
import com.example.demo.preproccess.Graphs.TempGraph;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Component
public class KDtree  implements MapMatchingEngine {
    List<kdNode> KdNodes;
    List<kdNode> Xkey , Ykey;
    int dimension=2;
    @Autowired
    private NormalGraph graph;
    private kdNode root;
    @Override
    public Long ClosestNode(Double lat1 , Double lon1 , TempGraph graph2){
        kdNode node = findNearestNeighbor(new kdPoint(lat1,lon1));
        return node.getId();
    }
    @Autowired
    public KDtree(NormalGraph graph){
        this.graph=graph;

        Xkey = new ArrayList<>();
        Ykey = new ArrayList<>();
        KdNodes = new ArrayList<>();
        for (Nodes Node : graph.NODES_LIST()){
            if (!Node.IsOnway()){
                continue;
            }
            kdPoint point = new kdPoint(Node.GetLat() , Node.GetLon());
            kdNode kdnode = new kdNode(point);
            kdnode.setId(Node.GetID());
            KdNodes.add(kdnode);
            Xkey.add(kdnode);
            Ykey.add(kdnode);
        }
        Xkey.sort(new kdnodeComprator(0));
        Ykey.sort(new kdnodeComprator(1));
        List<List<kdNode>> temp = new ArrayList<>(Arrays.asList( Xkey,Ykey));
        this.root = BuildTree(temp , 0);

    }

    private kdNode BuildTree(List<List<kdNode>> nodes, int depth){

        if (nodes.isEmpty() || nodes.get(0).isEmpty()) return null;
        int axis = depth%dimension;
        kdNode medianNode = nodes.get(axis).get(nodes.get(axis).size()/2);
        List<List<kdNode>> left = new ArrayList<>();
        List<List<kdNode>> right = new ArrayList<>();

        left.add(new ArrayList<>());
        left.add(new ArrayList<>());

        right.add(new ArrayList<>());
        right.add(new ArrayList<>());

        for (int ax = 0; ax < dimension; ax++) {
            kdnodeComprator comp = new kdnodeComprator(axis);
            for (kdNode Cur : nodes.get(ax)) {
                if (comp.compare(Cur, medianNode) < 0) {
                    left.get(ax).add(Cur);
                } else if (comp.compare(Cur, medianNode) > 0) {
                    right.get(ax).add(Cur);
                }
            }
        }
        medianNode.left = BuildTree(left, (depth + 1) % 2);
        medianNode.right = BuildTree(right, (depth + 1) % 2);

        return medianNode;

    }

    private kdNode findNearestNeighbor(kdPoint query){

        return NearestNeighbor(root , query , null , Double.MAX_VALUE , 0);
    }
    private kdNode NearestNeighbor(kdNode curnode ,kdPoint query , kdNode best , Double bestDistance , int depth ){
        if (curnode == null)  return best;

        Double curDistance = query.Distance(curnode.point);

        if (curDistance < bestDistance) {
            bestDistance = curDistance;
            best = curnode;
        }

        int axis = depth%dimension;

        kdpointcomprator comp = new kdpointcomprator(axis);

        if (query.compareTo(best.point) == 0) {
            return best;
        }


        boolean leftFirst = comp.compare(query , curnode.point) < 0;

        kdNode first = leftFirst ? curnode.left : curnode.right;
        kdNode second = leftFirst ? curnode.right : curnode.left;

        best = NearestNeighbor(first , query , best , bestDistance , (depth+1)%2);
        bestDistance = query.Distance(best.point);

        Double outboundCost = Math.abs(query.getAxix(axis) - curnode.point.getAxix(axis));

        if (outboundCost * outboundCost < bestDistance) {
            best = NearestNeighbor(second , query , best , bestDistance , (depth+1)%2);
        }

        return best;
    }



}
