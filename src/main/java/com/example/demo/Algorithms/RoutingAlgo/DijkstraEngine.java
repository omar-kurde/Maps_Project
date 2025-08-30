package com.example.demo.Algorithms.RoutingAlgo;

import com.example.demo.Objects.Paths.NormalPath;
import com.example.demo.Objects.Paths.PathsInterface;
import com.example.demo.Objects.temp.Edge;
import com.example.demo.preproccess.Graphs.Graph;
import javafx.util.Pair;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DijkstraEngine implements RoutingEngine {



    @Override
    public PathsInterface ShortestPath(Long sorces , Long target , Graph graph) {
        NormalPath Path = new NormalPath();
        HashSet<Long> visited = new HashSet<>();
        HashMap<Long,Long> parents = new HashMap<>();
        HashMap<Long,Double> distances = new HashMap<>();
        PriorityQueue<Long> Queue = new PriorityQueue<>(Comparator.comparingDouble((Long node) -> distances.get(node)));

        Queue.add(sorces);
        distances.put(sorces,0.0);

        while (!Queue.isEmpty()) {
            Long Current = Queue.poll();

            if (visited.contains(Current)) {
                continue;
            }
            visited.add(Current);
            if (Current.equals(target)) {
                break;
            }
            Double cost = distances.get(Current);


            for (Long NextEdge : graph.NextEdges(Current)) {
                Edge edge = graph.GetEdge(NextEdge);
                if (visited.contains(edge.GetEndNodeId())) {
                    continue;
                }
                Double NewDistance = cost + edge.GetWight();//NextNode.getValue();
                if (NewDistance < distances.getOrDefault(edge.GetEndNodeId() , 1e9)) {
                    distances.put(edge.GetEndNodeId(), NewDistance);
                    parents.put(edge.GetEndNodeId(), Current);
                    Queue.add(edge.GetEndNodeId());
                }
            }
        }

        Path.updatecost(distances.get(target));
        Long id=target;
        Path.AddNode(id);
        while (!id.equals(sorces)) {
            id=parents.get(id);
            Path.AddNode(id);
        }

        Collections.reverse(Path.Path());

        return Path;
    }

}

