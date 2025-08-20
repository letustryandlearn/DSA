package DAY6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

import graphutil.GraphEdge;
import graphutil.WeightedAdjacencyGraphList;

public class PrimsAlgo {
    public static void main(String[] args) {
        WeightedAdjacencyGraphList graph = new WeightedAdjacencyGraphList(4);

        // Add undirected edges (bidirectional)
        graph.addUNDirectedWeight(0, 1, 5);
        graph.addUNDirectedWeight(0, 2, 3);
        graph.addUNDirectedWeight(1, 2, 2);
        graph.addUNDirectedWeight(2, 3, 7);

        List<GraphEdge>[] vertices = graph.getVertices();

        boolean[] inMst = new boolean[vertices.length];

        PriorityQueue<GraphEdge> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(GraphEdge::getWeight));

        List<GraphEdge> mstEdges = new ArrayList<>();

        int startVertex = 0;
        inMst[startVertex] = true;
        priorityQueue.addAll(vertices[startVertex]);

        while (!priorityQueue.isEmpty()) {
            GraphEdge currEdge = priorityQueue.poll();

            int destination = currEdge.getDestination();
            if (inMst[destination]) {
                continue;

            }
            mstEdges.add(currEdge);

            inMst[destination] = true;
            priorityQueue.addAll(vertices[destination]);

        }
        for (GraphEdge edge : mstEdges) {
            System.out.println(

                    "Edge: " + edge.getSource() + " - " + edge.getDestination() + " with weight: " + edge.getWeight());
        }
       
    }

}
