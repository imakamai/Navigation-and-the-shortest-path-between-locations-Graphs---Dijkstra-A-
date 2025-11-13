package com.metropolitan;

public class Edge {

    private double weight;
    private Node target;

    public Edge(double weight, Node target) {
        this.weight = weight;
        this.target = target;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public Node getTarget() {
        return target;
    }

    public void setTarget(Node target) {
        this.target = target;
    }

    public Node getTo() {
        return target;
    }

    @Override
    public String toString() {
        return "-> " + target + " : " + weight;
    }

    //    private final Node from;
//    private final Node to;
//    private final double weight;
//
//    public Edge(Node from, Node to, double weight) {
//        this.from = from;
//        this.to = to;
//        this.weight = weight;
//    }
//
//    public Node getFrom() { return from; }
//    public Node getTo() { return to; }
//    public double getWeight() { return weight; }
//
//    @Override
//    public String toString() {
//        return from + " -> " + to + " : " + weight;
//    }
}
