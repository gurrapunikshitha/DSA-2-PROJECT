import java.util.*;

public class SportsAnalytics_C04 {

    // Edge class
    static class Edge {

        int source;
        int destination;
        int weight;

        Edge(int source, int destination, int weight) {

            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    // Graph class
    static class Graph {

        int vertices;
        ArrayList<Edge> edges;

        Graph(int vertices) {

            this.vertices = vertices;
            edges = new ArrayList<>();
        }

        // Add edge
        void addEdge(int source, int destination, int weight) {

            edges.add(new Edge(source, destination, weight));
        }

        // Bellman-Ford Algorithm
        void bellmanFord(int source) {

            int[] distance = new int[vertices];

            Arrays.fill(distance, Integer.MAX_VALUE);

            distance[source] = 0;

            // Relax all edges V-1 times
            for (int i = 1; i < vertices; i++) {

                for (Edge edge : edges) {

                    int u = edge.source;
                    int v = edge.destination;
                    int w = edge.weight;

                    if (distance[u] != Integer.MAX_VALUE
                            && distance[u] + w < distance[v]) {

                        distance[v] = distance[u] + w;
                    }
                }
            }

            // Check for negative cycle
            for (Edge edge : edges) {

                int u = edge.source;
                int v = edge.destination;
                int w = edge.weight;

                if (distance[u] != Integer.MAX_VALUE
                        && distance[u] + w < distance[v]) {

                    System.out.println(
                            "Negative Weight Cycle Detected");

                    return;
                }
            }

            printShortestPath(distance);
        }

        // Display shortest paths
        void printShortestPath(int[] distance) {

            String[] locations = {

                    "Athlete A",
                    "Training Center",
                    "Team Camp",
                    "Tournament Venue",
                    "Final Stadium"
            };

            System.out.println("\nShortest Distance from Athlete A\n");

            for (int i = 0; i < vertices; i++) {

                System.out.println(
                        locations[i]
                                + " : "
                                + distance[i]);
            }
        }
    }

    public static void main(String[] args) {

        System.out.println(
                "Sports Analytics - Athlete Performance & Tournament Management System");

        Graph graph = new Graph(5);

        // Graph connections

        graph.addEdge(0, 1, 4);

        graph.addEdge(0, 2, 2);

        graph.addEdge(1, 2, 3);

        graph.addEdge(1, 3, 2);

        graph.addEdge(2, 3, 4);

        graph.addEdge(2, 4, 5);

        graph.addEdge(3, 4, 1);

        // Source node = Athlete A

        graph.bellmanFord(0);
    }
}