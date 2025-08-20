package DAY6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

import graphutil.GraphEdge;
import graphutil.WeightedAdjacencyGraphList;

public class DijkstraAlgo {

    public static void main(String[] args) {

        WeightedAdjacencyGraphList graph = new WeightedAdjacencyGraphList(4);

        // Add undirected edges (bidirectional)
        graph.addUNDirectedWeight(0, 1, 5);
        graph.addUNDirectedWeight(0, 2, 3);
        graph.addUNDirectedWeight(1, 2, 2);
        graph.addUNDirectedWeight(2, 3, 7);

        int[] distance = new int[graph.getVertices().length];

        int source = 0;

        Arrays.fill(distance, Integer.MAX_VALUE);

        PriorityQueue<GraphEdge> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(GraphEdge::getWeight));

        distance[source] = 0;

        priorityQueue.add(new GraphEdge(source, source, 0));

        while (!priorityQueue.isEmpty()) {
            GraphEdge currEdge = priorityQueue.poll();
            int destination = currEdge.getDestination();
            for (GraphEdge edge : graph.getVertices()[destination]) {
                int newDistance = distance[destination] + edge.getWeight();
                if (newDistance < distance[edge.getDestination()]) {
                    distance[edge.getDestination()] = newDistance;
                    priorityQueue.add(new GraphEdge(edge.getSource(), edge.getDestination(), newDistance));

                }
            }

        }

        for (int edge : distance) {
            System.out.println(edge);
        }

    }

}
