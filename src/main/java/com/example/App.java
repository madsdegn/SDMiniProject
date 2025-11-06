// Main class for Mini Project/Portfolio 3
// Mads Degn & Daniel Holst Pedersen
// 20/11-25
package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class App {

    public static void main(String[] args) {
        AdjListGraph g = new AdjListGraph();
        GraphAlgorithms.readGraph(g, "combi.txt");

        ArrayList<Set<Vertex>> groups = new ArrayList<>();
        List<Vertex> vertices = new ArrayList<>(g.vertices());
        Collections.shuffle(vertices);
        System.out.println(vertices);

        while (vertices.size() > 0) {
            Vertex v0 = vertices.get(0);
            Set<Vertex> group = new HashSet<>();
            group.add(v0);

            for (Vertex v1 : vertices) {
                boolean canBeAdded = true;
                for (Vertex v2 : group) {
                    if (g.getWeight(v1, v2) != null) {
                        canBeAdded = false;
                    }
                }
                if (canBeAdded) {
                    group.add(v1);
                }
            }

            System.out.println(group);
            vertices.removeAll(group);
            groups.add(group);
        }

        System.out.println(groups.size());
    }
}
