package DAY5;

import graphutil.AdjacencyListGraphUtil;

public class TestAdjacencyList {
    public static void main(String[] args) {

        AdjacencyListGraphUtil graph = new AdjacencyListGraphUtil();
        // Adding vertices
        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);

        // Adding edges
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 1);

        System.out.println("Graph after adding vertices and edges:");
        graph.bfsIterative(3);

        // Displaying the graph
        // System.out.println("Graph after adding vertices and edges:");
        // graph.printGraph();

        // Removing vertex 2
        // graph.removeVertex(2);
        // graph.removeVertex(1);
        // System.out.println("\nGraph after removing vertex 2:");
        // graph.printGraph();

        // // Removing edge (3, 1)
        // graph.removeEdge(3, 1);
        // System.out.println("\nGraph after removing edge (3, 1):");
        // graph.printGraph();




    }

}
