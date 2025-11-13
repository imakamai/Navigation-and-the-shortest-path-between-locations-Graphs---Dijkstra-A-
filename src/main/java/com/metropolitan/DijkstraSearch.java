package com.metropolitan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class DijkstraSearch {
    public void execute(Node source) {
        source.setDistance(0);

        PriorityQueue<Node> priorityQueue = new PriorityQueue<>();
        priorityQueue.add(source);

        while (!priorityQueue.isEmpty()) {

            Node u = priorityQueue.poll();

            for (Edge edge : u.getAdjacencies()) {

                Node v = edge.getTarget();
                double newDistance = u.getDistance() + edge.getWeight();

                if (newDistance < v.getDistance()) {
                    priorityQueue.remove(v);
                    v.setDistance(newDistance);
                    v.setPredecessor(u);

                    priorityQueue.add(v);
                }
            }
        }
    }

    public List<Node> getShortestPathTo(Node target) {
        List<Node> shortestPath = new ArrayList<>();

        for (Node node = target; node != null; node = node.getPredecessor()) {
            shortestPath.add(node);
        }
        Collections.reverse(shortestPath);
        return shortestPath;
    }
}
