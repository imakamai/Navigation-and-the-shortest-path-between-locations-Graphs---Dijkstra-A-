package com.metropolitan;

import java.util.*;

public class AStar {
//    public static class Result {
//        public final Map<Node, Double> gScore;
//        public final Map<Node, Node> prev;
//
//        public Result(Map<Node, Double> gScore, Map<Node, Node> prev) {
//            this.gScore = gScore;
//            this.prev = prev;
//        }
//    }
//
//    public static Result run(Graph graph, Node start, Node goal) {
//        Map<Node, Double> gScore = new HashMap<>();
//        Map<Node, Double> fScore = new HashMap<>();
//        Map<Node, Node> prev = new HashMap<>();
//
//        for (Node n : graph.getNodes()) {
//            gScore.put(n, Double.POSITIVE_INFINITY);
//            fScore.put(n, Double.POSITIVE_INFINITY);
//            prev.put(n, null);
//        }
//        gScore.put(start, 0.0);
//        fScore.put(start, heuristic(start, goal));
//
//        PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingDouble(fScore::get));
//        open.add(start);
//
//        Set<Node> closed = new HashSet<>();
//
//        while (!open.isEmpty()) {
//            Node current = open.poll();
//            if (current.equals(goal)) {
//                return new Result(gScore, prev);
//            }
//            closed.add(current);
//
//            for (Edge e : graph.getNeighbors(current)) {
//                Node neighbor = e.getTo();
//                if (closed.contains(neighbor)) continue;
//
//                double tentativeG = gScore.get(current) + e.getWeight();
//                if (tentativeG < gScore.getOrDefault(neighbor, Double.POSITIVE_INFINITY)) {
//                    prev.put(neighbor, current);
//                    gScore.put(neighbor, tentativeG);
//                    fScore.put(neighbor, tentativeG + heuristic(neighbor, goal));
//                    if (!open.contains(neighbor)) {
//                        open.add(neighbor);
//                    } else {
//                        open.remove(neighbor);
//                        open.add(neighbor);
//                    }
//                }
//            }
//        }
//        return new Result(gScore, prev);
//    }
//
//    private static double heuristic(Node a, Node b) {
//        return a.distanceTo(b);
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
