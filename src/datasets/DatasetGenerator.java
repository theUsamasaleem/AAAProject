import java.util.*;
import java.io.*;

/**
 * Dataset generator for creating small and large graph datasets
 */
public class DatasetGenerator {
    private Random random;
    
    public DatasetGenerator() {
        this.random = new Random(); // Random seed for varied results
    }
    
    /**
     * Generate a small graph dataset (12 nodes) representing a city network
     */
    public static Graph generateSmallDataset() {
        Graph graph = new Graph();
        
        // Add nodes with realistic city coordinates (scaled down for simplicity)
        graph.addNode("CityCenter", 50, 50);    // 0
        graph.addNode("Airport", 20, 80);       // 1
        graph.addNode("University", 80, 70);    // 2
        graph.addNode("Hospital", 30, 30);      // 3
        graph.addNode("Mall", 70, 40);          // 4
        graph.addNode("Station", 60, 60);       // 5
        graph.addNode("Park", 40, 70);          // 6
        graph.addNode("Port", 10, 20);          // 7
        graph.addNode("Factory", 90, 30);       // 8
        graph.addNode("Stadium", 20, 60);       // 9
        graph.addNode("Library", 65, 25);       // 10
        graph.addNode("Beach", 80, 90);         // 11
        
        // Add bidirectional edges with realistic distances
        // Main highways (faster routes)
        graph.addBidirectionalEdge(0, 1, 15.2); // CityCenter to Airport
        graph.addBidirectionalEdge(0, 2, 12.5); // CityCenter to University  
        graph.addBidirectionalEdge(0, 3, 8.3);  // CityCenter to Hospital
        graph.addBidirectionalEdge(0, 4, 10.7); // CityCenter to Mall
        graph.addBidirectionalEdge(0, 5, 6.1);  // CityCenter to Station
        
        // Secondary roads
        graph.addBidirectionalEdge(1, 6, 11.8); // Airport to Park
        graph.addBidirectionalEdge(1, 9, 7.4);  // Airport to Stadium
        graph.addBidirectionalEdge(2, 4, 9.2);  // University to Mall
        graph.addBidirectionalEdge(2, 11, 13.6); // University to Beach
        graph.addBidirectionalEdge(3, 7, 14.1); // Hospital to Port
        graph.addBidirectionalEdge(4, 8, 18.5); // Mall to Factory
        graph.addBidirectionalEdge(4, 10, 12.3); // Mall to Library
        graph.addBidirectionalEdge(5, 6, 8.7);  // Station to Park
        graph.addBidirectionalEdge(6, 9, 16.2); // Park to Stadium
        graph.addBidirectionalEdge(7, 8, 22.1); // Port to Factory
        graph.addBidirectionalEdge(8, 10, 14.8); // Factory to Library
        graph.addBidirectionalEdge(10, 11, 19.4); // Library to Beach
        
        // Some longer alternate routes
        graph.addBidirectionalEdge(1, 3, 20.5); // Airport to Hospital
        graph.addBidirectionalEdge(2, 7, 25.3); // University to Port
        graph.addBidirectionalEdge(5, 8, 17.9); // Station to Factory
        
        return graph;
    }
    
    /**
     * Generate a large graph dataset (500 nodes) for performance testing
     */
    public static Graph generateLargeDataset() {
        Graph graph = new Graph();
        Random random = new Random(); // Random seed for varied results

        // Create nodes in a grid-like pattern with some randomization
        int gridSize = (int) Math.ceil(Math.sqrt(500));
        for (int i = 0; i < 500; i++) {
            int gridX = i % gridSize;
            int gridY = i / gridSize;
            
            // Add some randomization to coordinates
            double x = gridX * 10 + random.nextDouble() * 5;
            double y = gridY * 10 + random.nextDouble() * 5;
            
            graph.addNode("Node_" + i, x, y);
        }
        
        // Add edges to create a connected graph
        for (int i = 0; i < 500; i++) {
            GraphNode currentNode = graph.getNode(i);
            
            // Connect to nearby nodes (within reasonable distance)
            for (int j = i + 1; j < 500; j++) {
                GraphNode otherNode = graph.getNode(j);
                double distance = currentNode.getHeuristicDistance(otherNode);
                
                // Connect nodes that are reasonably close
                if (distance < 25 && random.nextDouble() < 0.3) {
                    // Add some randomization to edge weights
                    double weight = distance * (0.8 + random.nextDouble() * 0.4);
                    graph.addBidirectionalEdge(i, j, weight);
                }
            }
        }
        
        // Ensure connectivity by adding a minimum spanning tree
        addMinimumConnectivity(graph, random);
        
        return graph;
    }
    
    /**
     * Ensure the large graph is connected by adding necessary edges
     */
    private static void addMinimumConnectivity(Graph graph, Random random) {
        // Simple approach: ensure each node has at least 2 connections
        for (int i = 0; i < graph.getNodeCount(); i++) {
            GraphNode node = graph.getNode(i);
            if (node.getEdges().size() < 2) {
                // Find closest unconnected nodes
                List<Integer> candidates = new ArrayList<>();
                for (int j = 0; j < graph.getNodeCount(); j++) {
                    if (i != j && !isConnected(node, graph.getNode(j))) {
                        candidates.add(j);
                    }
                }
                
                // Connect to 2-3 random candidates
                Collections.shuffle(candidates, random);
                int connectionsToAdd = Math.min(3 - node.getEdges().size(), candidates.size());
                for (int k = 0; k < connectionsToAdd; k++) {
                    int targetId = candidates.get(k);
                    GraphNode target = graph.getNode(targetId);
                    double distance = node.getHeuristicDistance(target);
                    graph.addBidirectionalEdge(i, targetId, distance);
                }
            }
        }
    }
    
    /**
     * Check if two nodes are already connected
     */
    private static boolean isConnected(GraphNode from, GraphNode to) {
        for (GraphNode.Edge edge : from.getEdges()) {
            if (edge.getDestination().equals(to)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Save graph dataset to file for later analysis
     */
    public static void saveDatasetToFile(Graph graph, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("# Graph Dataset - Nodes: " + graph.getNodeCount());
            writer.println("# Format: NodeID,Name,X,Y");
            writer.println("NODES");
            
            for (GraphNode node : graph.getAllNodes()) {
                writer.printf("%d,%s,%.2f,%.2f%n", 
                    node.getId(), node.getName(), node.getX(), node.getY());
            }
            
            writer.println("EDGES");
            writer.println("# Format: SourceID,DestinationID,Weight");
            
            for (GraphNode node : graph.getAllNodes()) {
                for (GraphNode.Edge edge : node.getEdges()) {
                    writer.printf("%d,%d,%.2f%n", 
                        node.getId(), edge.getDestination().getId(), edge.getWeight());
                }
            }
            
            System.out.println("Dataset saved to: " + filename);
        } catch (IOException e) {
            System.err.println("Error saving dataset: " + e.getMessage());
        }
    }
}