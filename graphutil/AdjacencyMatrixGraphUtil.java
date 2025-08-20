package graphutil;

public class AdjacencyMatrixGraphUtil {

    int adjacencyMatrix[][];
    int numOfVertices;

    public AdjacencyMatrixGraphUtil(int numOfVertices) {

        this.numOfVertices = numOfVertices;
        this.adjacencyMatrix = new int[numOfVertices][numOfVertices];

    }

    public void addEdge(int i, int j) {
        adjacencyMatrix[i][j] = 1;
        adjacencyMatrix[j][i] = 1;

    }

    public void removeEdge(int i, int j) {
        adjacencyMatrix[i][j] = 0;
        adjacencyMatrix[j][i] = 0;

    }

    public void addVertex(int vertex) {

        int[][] temp = new int[numOfVertices + 1][numOfVertices + 1];

        for (int i = 0; i < numOfVertices; i++) {
            for (int j = 0; j < numOfVertices; j++) {
                temp[i][j] = adjacencyMatrix[i][j];
            }
        }
        adjacencyMatrix = temp;
        numOfVertices++;
    }

    public void removeVertex(int vertex) {

        int[][] temp = new int[numOfVertices - 1][numOfVertices - 1];

        for (int i = 0; i < numOfVertices; i++) {
            for (int j = 0; j < numOfVertices; j++) {
                if (i != vertex && j != vertex) {
                    temp[i][j] = adjacencyMatrix[i][j];
                }

            }
        }
        adjacencyMatrix = temp;
        numOfVertices--;
    }

}
