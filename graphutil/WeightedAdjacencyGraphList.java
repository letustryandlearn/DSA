package graphutil;

import java.util.ArrayList;
import java.util.List;

public class WeightedAdjacencyGraphList {

   

    List<GraphEdge>[] weightedList;

    int vertices;

    public WeightedAdjacencyGraphList(int nodes) {

        weightedList = new ArrayList[nodes];
        this.vertices = nodes;
        for (int i = 0; i < nodes; i++) {
            weightedList[i] = new ArrayList<>();

        }

    }

    public void addDirectedWeight(int source, int destination, int weight) {

        GraphEdge graphEdge = new GraphEdge(source, destination, weight);

        weightedList[source].add(graphEdge);

    }

    public void addUNDirectedWeight(int source, int destination, int weight) {

        GraphEdge graphEdge1 = new GraphEdge(source, destination, weight);
        GraphEdge graphEdge2 = new GraphEdge(destination, source, weight);

        weightedList[source].add(graphEdge1);
        weightedList[destination].add(graphEdge2);

    }

    public List<GraphEdge>[] getVertices() {
        return weightedList;
    }

}
