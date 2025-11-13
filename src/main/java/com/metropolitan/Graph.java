package com.metropolitan;

import java.util.*;

public class Graph {
    private final Map<String, Node> nodes = new HashMap<>();
    private final Map<Node, List<Edge>> adj = new HashMap<>();
    private boolean directed = false;

    public Graph() {}

    public void setDirected(boolean directed) {
        this.directed = directed;
    }

    public void addNode(Node n) {
        nodes.put(n.getId(), n);
        adj.putIfAbsent(n, new ArrayList<>());
    }

    public Node getNode(String id) {
        return nodes.get(id);
    }

    public Collection<Node> getNodes() {
        return nodes.values();
    }

    public void addEdge(Node a, Node b, double weight) {
        if (!nodes.containsKey(a.getId())) addNode(a);
        if (!nodes.containsKey(b.getId())) addNode(b);
        adj.get(a).add(new Edge(a, b, weight));
        if (!directed) {
            adj.get(b).add(new Edge(b, a, weight));
        }
    }

    public List<Edge> getNeighbors(Node n) {
        return adj.getOrDefault(n, Collections.emptyList());
    }
}
