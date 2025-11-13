package com.metropolitan;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Node a = new Node("A");
        Node b = new Node("B");
        Node c = new Node("C");
        Node d = new Node("D");
        Node e = new Node("E");
        Node f = new Node("F");

        a.addAdjacency(new Edge(10, b));
        a.addAdjacency(new Edge(15, c));

        b.addAdjacency(new Edge(12, d));
        b.addAdjacency(new Edge(15, f));

        c.addAdjacency(new Edge(10, e));

        d.addAdjacency(new Edge(1, f));
        d.addAdjacency(new Edge(2, e));

        f.addAdjacency(new Edge(5, e));

        Node source = a;
        Node target = e;

        DijkstraSearch search = new DijkstraSearch();
        search.execute(source);

        System.out.println("Shortest distance from " + source + " to " + target + ": " + target.getDistance());

        List<Node> path = search.getShortestPathTo(target);
        System.out.print("Path: ");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }
    }
}
