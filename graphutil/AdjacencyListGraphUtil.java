package graphutil;

import java.security.KeyStore.Entry;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.List;

public class AdjacencyListGraphUtil {

    Map<Integer, List<Integer>> adjacencyList;

    public AdjacencyListGraphUtil() {
        adjacencyList = new ConcurrentHashMap<>();
    }

    public void addVertex(int vertex) {
        adjacencyList.put(vertex, new LinkedList<Integer>());
    }

    public void removeVertex(Integer vertex) {


        // adjacencyList.remove(vertex);
        // // Remove edges pointing to the removed vertex
        // for (List<Integer> neighbors : adjacencyList.values()) {
        //     neighbors.remove(vertex);
        // }

        for (int v : adjacencyList.get(vertex)) {// 5,6,7
            if (adjacencyList.get(v) != null && adjacencyList.get(v).contains(vertex)) {
                adjacencyList.get(v).remove(vertex);
            }

        }
        adjacencyList.remove(vertex);
    }

    public void addEdge(int v1, int v2) {
        adjacencyList.get(v1).add(v2);
        adjacencyList.get(v2).add(v1);
    }

    public void removeEdge(Integer v1, Integer v2) {
        adjacencyList.get(v1).remove(v2);
        adjacencyList.get(v2).remove(v1);
    }

    public void printGraph() {
        for (Map.Entry<Integer, List<Integer>> e : adjacencyList.entrySet()) {
            System.out.print(e.getKey() + " --> ");
            for (int val : e.getValue()) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public void dfsIterative(int startVertex) {

        Set<Integer> visited = new HashSet<>();
        Stack<Integer> neighbours = new Stack<>();

        neighbours.push(startVertex);

        while (!neighbours.isEmpty()) {

            int currVertex = neighbours.pop();

            if (!visited.contains(currVertex)) {
                visited.add(currVertex);
                System.out.println(currVertex);
                List<Integer> vertexList = adjacencyList.getOrDefault(currVertex, Collections.emptyList());

                for (int v : vertexList) {

                    if (!visited.contains(v)) {

                        neighbours.push(v);
                    }
                }

            }

        }

    }

    public void bfsIterative(int startVertex) {

        Set<Integer> visited = new HashSet<>();
        Queue<Integer> neighbours = new LinkedList<>();

        neighbours.add(startVertex);

        while (!neighbours.isEmpty()) {

            int currVertex = neighbours.poll();

            if (!visited.contains(currVertex)) {
                visited.add(currVertex);
                System.out.println(currVertex);
                List<Integer> vertexList = adjacencyList.getOrDefault(currVertex, Collections.emptyList());

                for (int v : vertexList) {

                    if (!visited.contains(v)) {

                        neighbours.add(v);
                    }
                }

            }

        }

    }

}
