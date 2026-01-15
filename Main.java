import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws IOException {
        // Read the graph input files.
        Graph graph1 = readGraphFromFile("C:\\Users\\User\\IdeaProjects\\Assignment2\\src\\graph1_input.txt");
        Graph graph2 = readGraphFromFile("C:\\Users\\User\\IdeaProjects\\Assignment2\\src\\graph2_input.txt");

        // Find the minimum cost of keeping the cities connected in the damaged road network.
        int minCost1 = findMinCost(graph1);

        // Find the minimum cost of keeping the cities connected in the damaged road network after the additional routes are repaired.
        int minCost2 = findMinCost(graph2);

        // Print the output.
        System.out.println("Question 1:");
        System.out.println("Number of sections: " + minCost1);
        System.out.println("Edge list: " + getEdgeList(graph1, minCost1));

        System.out.println("Question 2:");
        System.out.println("Minimum cost of connecting the cities: " + minCost2);
    }

    private static Graph readGraphFromFile(String fileName) throws IOException {
        // Create a graph to represent the road network.
        Graph graph = new Graph();

        // Open the file.
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String source = parts[0].trim();
                String destination = parts[1].trim();
                int weight = Integer.parseInt(parts[2].trim());
                graph.addEdge(source, destination, weight);
            }
        } catch (IOException e) {
            System.err.println("Error reading the input file: " + e.getMessage());

        }

        return graph;
    }

    private static int findMinCost(Graph graph) {
        // Find the minimum spanning tree of the graph.
        Graph mst = PrimsAlgorithm.findMinimumSpanningTree(graph);

        // Count the number of edges in the minimum spanning tree.
        int minCost = mst.getEdges().size();

        return minCost;
    }

    private static List<Edge> getEdgeList(Graph graph, int minCost) {
        // Create a list to store the edges in the minimum spanning tree.
        Graph mst = PrimsAlgorithm.findMinimumSpanningTree(graph);
        List<Edge> edgeList = new ArrayList<>();

        // Iterate over the edges in the graph and add them to the list if they are part of the minimum spanning tree.
        for (Edge edge : graph.getEdges()) {
            if (mst.containsEdge(edge)) {
                edgeList.add(edge);
            }
        }

        return edgeList;
    }
}

class Graph {
    private Map<String, List<Edge>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    public void addEdge(String source, String destination, int weight) {
        Edge edge = new Edge(source, destination, weight);

        if (!adjacencyList.containsKey(source)) {
            adjacencyList.put(source, new ArrayList<>());
        }

        adjacencyList.get(source).add(edge);
    }

    public List<Edge> getEdges() {
        List<Edge> edges = new ArrayList<>();

        for (String vertex : adjacencyList.keySet()) {
            edges.addAll(adjacencyList.get(vertex));
        }

        return edges;
    }

    public boolean containsEdge(Edge edge) {
        if (!adjacencyList.containsKey(edge.getSource())) {
            return false;
        }

        return adjacencyList.get(edge.getSource()).contains(edge);
    }
}

class Edge {
    private String source;
    private String destination;
    private int weight;

    public Edge(String source, String destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getWeight() {
        return weight;
    }
}

class PrimsAlgorithm {

    public static Graph findMinimumSpanningTree(Graph graph) {
        // Create a new graph to store the minimum spanning tree.
        Graph mst = new Graph();

        // Create a priority queue to store the edges of the graph, sorted by weight.
        PriorityQueue<Edge> queue = new PriorityQueue<>((e1, e2) -> e1.getWeight() - e2.getWeight());

        // Add the edges of the graph to the priority queue.
        for (Edge edge : graph.getEdges()) {
            queue.add(edge);
        }

        // Start with an empty set of visited vertices.
        Set<String> visited = new HashSet<>();

        // While the priority queue is not empty, do the following:
        while (!queue.isEmpty()) {
            // Remove the edge with the smallest weight from the priority queue.
            Edge edge = queue.poll();

            // If either vertex of the edge is already in the visited set, skip the edge.
            if (visited.contains(edge.getSource()) || visited.contains(edge.getDestination())) {
                continue;
            }

            // Add the edge to the minimum spanning tree.
            mst.addEdge(edge.getSource(), edge.getDestination(), edge.getWeight());

            // Add both vertices of the edge to the visited set.
            visited.add(edge.getSource());
            visited.add(edge.getDestination());
        }

        return mst;
    }
}