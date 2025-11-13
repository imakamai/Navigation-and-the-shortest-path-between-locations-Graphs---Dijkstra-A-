package com.metropolitan;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Node implements Comparable<Node>{

    private String name;
    private List<Edge> adjacencies;
    private double distance = Double.POSITIVE_INFINITY;
    private Node predecessor;

    public Node(String name) {
        this.name = name;
        this.adjacencies = new ArrayList<>();
    }

    public void addAdjacency(Edge edge) {
        this.adjacencies.add(edge);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Edge> getAdjacencies() {
        return adjacencies;
    }

    public void setAdjacencies(List<Edge> adjacencies) {
        this.adjacencies = adjacencies;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public Node getPredecessor() {
        return predecessor;
    }

    public void setPredecessor(Node predecessor) {
        this.predecessor = predecessor;
    }

    @Override
    public String toString() {
        return this.name;
    }
    @Override
    public int compareTo(Node otherNode) {
        return Double.compare(this.distance, otherNode.distance);
    }

//    private final String id;
//    private final String name;
//    private final double x;
//    private final double y;
//
//    public Node(String id, String name, double x, double y) {
//        this.id = id;
//        this.name = name;
//        this.x = x;
//        this.y = y;
//    }
//
//    public String getId() { return id; }
//    public String getName() { return name; }
//    public double getX() { return x; }
//    public double getY() { return y; }
//
//    public double distanceTo(Node other) {
//        double dx = this.x - other.x;
//        double dy = this.y - other.y;
//        return Math.hypot(dx, dy);
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof Node)) return false;
//        Node node = (Node) o;
//        return id.equals(node.id);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id);
//    }
//
//    @Override
//    public String toString() {
//        return name + "(" + id + ")";
//    }
}
