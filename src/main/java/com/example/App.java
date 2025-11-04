// Main class for Mini Project/Portfolio 3
// Mads Degn & Daniel Holst Pedersen
// 20/11-25
package com.example;

public class App {

    public static void main(String[] args) {
        AdjListGraph g = new AdjListGraph();
        GraphAlgorithms.readGraph(g, "combi.txt");
        GraphAlgorithms.printGraph(g);
    }
}
