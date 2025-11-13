package com.metropolitan;

import java.util.*;

public class Dijkstra {
//    public static class Result {
//        public final Map<Node, Double> dist;
//        public final Map<Node, Node> prev;
//
//        public Result(Map<Node, Double> dist, Map<Node, Node> prev) {
//            this.dist = dist;
//            this.prev = prev;
//        }
//    }
//
//    public static Result run(Graph graph, Node source) {
//        Map<Node, Double> dist = new HashMap<>();
//        Map<Node, Node> prev = new HashMap<>();
//        for (Node n : graph.getNodes()) {
//            dist.put(n, Double.POSITIVE_INFINITY);
//            prev.put(n, null);
//        }
//        dist.put(source, 0.0);
//
//        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingDouble(dist::get));
//        pq.add(source);
//
//        while (!pq.isEmpty()) {
//            Node u = pq.poll();
//            double du = dist.get(u);
//
//            for (Edge e : graph.getNeighbors(u)) {
//                Node v = e.getTo();
//                double alt = du + e.getWeight();
//                if (alt < dist.getOrDefault(v, Double.POSITIVE_INFINITY)) {
//                    dist.put(v, alt);
//                    prev.put(v, u);
//                    // re-insert to update priority (simple approach)
//                    pq.remove(v);
//                    pq.add(v);
//                }
//            }
//        }
//
//        return new Result(dist, prev);
//    }
//
//    public static List<Node> reconstructPath(Map<Node, Node> prev, Node target) {
//        List<Node> path = new ArrayList<>();
//        for (Node at = target; at != null; at = prev.get(at)) {
//            path.add(at);
//        }
//        Collections.reverse(path);
//        return path;
//    }
}
