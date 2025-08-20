package DAY6;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

import graphutil.GraphEdge;
import graphutil.WeightedAdjacencyGraphList;

public class KrushkalsMst {

    public static void main(String[] args) {
        WeightedAdjacencyGraphList graph = new WeightedAdjacencyGraphList(4);

        // Add undirected edges (bidirectional)
        graph.addUNDirectedWeight(0, 1, 5);
        graph.addUNDirectedWeight(0, 2, 3);
        graph.addUNDirectedWeight(1, 2, 2);
        graph.addUNDirectedWeight(2, 3, 7);

        List<GraphEdge>[] vertices = graph.getVertices();
        PriorityQueue<GraphEdge> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(GraphEdge::getWeight));
        for (List<GraphEdge> edges : vertices) {
            priorityQueue.addAll(edges);

        }

        Set<Integer> inMst = new HashSet<>();
        List<GraphEdge> mstEdges = new ArrayList<>();

        while (!priorityQueue.isEmpty()) {
            GraphEdge currEdge = priorityQueue.poll();

            int destination = currEdge.getDestination();
            int source = currEdge.getSource();
            if (inMst.contains(source) && inMst.contains(destination)) {
                continue;

            }
            mstEdges.add(currEdge);
            inMst.add(source);
            inMst.add(destination);

        }
        for (GraphEdge edge : mstEdges) {
            System.out.println(
                    "Edge: " + edge.getSource() + " - " + edge.getDestination() + " with weight: " + edge.getWeight());
        }

    }

}
