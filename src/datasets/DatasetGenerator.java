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
     * Generate a small graph dataset (50 nodes) for basic testing
     */
    public static Graph generateSmallDataset() {
        return generateSmallDataset(50);
    }

    /**
     * Generate a small graph dataset with specified number of nodes
     */
    public static Graph generateSmallDataset(int nodeCount) {
        Graph graph = new Graph();

        if (nodeCount == 12) {
            // Original small city network for backward compatibility
            return generateOriginalSmallDataset();
        }

        Random random = new Random(42); // Fixed seed for reproducibility

        // Create nodes in a grid-like pattern
        int gridSize = (int) Math.ceil(Math.sqrt(nodeCount));
        for (int i = 0; i < nodeCount; i++) {
            int gridX = i % gridSize;
            int gridY = i / gridSize;

            double x = gridX * 10 + random.nextDouble() * 5;
            double y = gridY * 10 + random.nextDouble() * 5;

            graph.addNode("Node_" + i, x, y);
        }

        // Add edges to create a connected graph
        for (int i = 0; i < nodeCount; i++) {
            GraphNode currentNode = graph.getNode(i);

            // Connect to nearby nodes
            for (int j = i + 1; j < nodeCount; j++) {
                GraphNode otherNode = graph.getNode(j);
                double distance = currentNode.getHeuristicDistance(otherNode);

                if (distance < 20 && random.nextDouble() < 0.4) {
                    double weight = distance * (0.8 + random.nextDouble() * 0.4);
                    graph.addBidirectionalEdge(i, j, weight);
                }
            }
        }

        // Ensure connectivity
        addMinimumConnectivity(graph, random);

        return graph;
    }

    /**
     * Generate the original small city dataset for backward compatibility
     */
    private static Graph generateOriginalSmallDataset() {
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
     * Generate a very large graph dataset (30,000+ nodes) for advanced performance testing
     */
    public static Graph generateVeryLargeDataset() {
        return generateVeryLargeDataset(30000);
    }

    /**
     * Generate an ultra large graph dataset (100,000+ nodes) for extreme performance testing
     */
    public static Graph generateUltraLargeDataset() {
        return generateUltraLargeDataset(100000);
    }

    /**
     * Generate an ultra large graph dataset with specified number of nodes
     */
    public static Graph generateUltraLargeDataset(int nodeCount) {
        System.out.println("Generating ultra large dataset with " + nodeCount + " nodes...");
        System.out.println("This may take several minutes...");

        Graph graph = new Graph();
        Random random = new Random(42); // Fixed seed for reproducibility

        // Create nodes in a more efficient grid pattern for very large graphs
        int gridSize = (int) Math.ceil(Math.sqrt(nodeCount));
        System.out.println("Creating nodes...");

        for (int i = 0; i < nodeCount; i++) {
            if (i % 10000 == 0) {
                System.out.println("Created " + i + " nodes...");
            }

            int gridX = i % gridSize;
            int gridY = i / gridSize;

            // Add some randomization to coordinates for realistic distribution
            double x = gridX * 3 + random.nextGaussian() * 1.5;
            double y = gridY * 3 + random.nextGaussian() * 1.5;

            graph.addNode("City_" + i, x, y);
        }

        System.out.println("Creating edges (optimized for ultra-large graphs)...");
        int edgesCreated = 0;

        // More efficient edge creation for ultra-large graphs
        for (int i = 0; i < nodeCount; i++) {
            if (i % 5000 == 0) {
                System.out.println("Processing node " + i + ", edges created: " + edgesCreated);
            }

            GraphNode currentNode = graph.getNode(i);

            // Connect each node to a limited number of nearby nodes (smaller radius for performance)
            List<Integer> candidates = new ArrayList<>();

            // Add nearby nodes in grid pattern (smaller neighborhood)
            int gridX = i % gridSize;
            int gridY = i / gridSize;

            // Check surrounding grid cells (2x2 neighborhood for performance)
            for (int dx = -1; dx <= 1; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    if (dx == 0 && dy == 0) continue;

                    int newX = gridX + dx;
                    int newY = gridY + dy;

                    if (newX >= 0 && newX < gridSize && newY >= 0 && newY < gridSize) {
                        int candidateId = newY * gridSize + newX;
                        if (candidateId < nodeCount && candidateId > i) {
                            candidates.add(candidateId);
                        }
                    }
                }
            }

            // Also add some random long-distance connections (fewer for performance)
            for (int k = 0; k < 2; k++) {
                int randomId = random.nextInt(nodeCount);
                if (randomId > i) {
                    candidates.add(randomId);
                }
            }

            // Connect to a subset of candidates (fewer connections for performance)
            Collections.shuffle(candidates, random);
            int connectionsToMake = Math.min(6, candidates.size());

            for (int j = 0; j < connectionsToMake; j++) {
                int targetId = candidates.get(j);
                GraphNode targetNode = graph.getNode(targetId);
                double distance = currentNode.getHeuristicDistance(targetNode);

                // Only connect if not too far (smaller radius for performance)
                if (distance < 10 || (distance < 25 && random.nextDouble() < 0.05)) {
                    double weight = distance * (0.9 + random.nextDouble() * 0.2);
                    graph.addBidirectionalEdge(i, targetId, weight);
                    edgesCreated += 2; // Bidirectional
                }
            }
        }

        System.out.println("Ensuring connectivity for ultra-large graph...");
        addMinimumConnectivity(graph, random);

        System.out.println("Ultra large dataset created successfully!");
        System.out.println("Nodes: " + graph.getNodeCount());
        System.out.println("Total edges: " + countTotalEdges(graph));

        return graph;
    }

    /**
     * Generate a very large graph dataset with specified number of nodes
     */
    public static Graph generateVeryLargeDataset(int nodeCount) {
        System.out.println("Generating very large dataset with " + nodeCount + " nodes...");
        System.out.println("This may take a few minutes...");

        Graph graph = new Graph();
        Random random = new Random(42); // Fixed seed for reproducibility

        // Create nodes in a grid-like pattern for better spatial distribution
        int gridSize = (int) Math.ceil(Math.sqrt(nodeCount));
        System.out.println("Creating nodes...");

        for (int i = 0; i < nodeCount; i++) {
            if (i % 5000 == 0) {
                System.out.println("Created " + i + " nodes...");
            }

            int gridX = i % gridSize;
            int gridY = i / gridSize;

            // Add some randomization to coordinates for realistic distribution
            double x = gridX * 5 + random.nextGaussian() * 2;
            double y = gridY * 5 + random.nextGaussian() * 2;

            graph.addNode("City_" + i, x, y);
        }

        System.out.println("Creating edges...");
        int edgesCreated = 0;

        // Create edges more efficiently for large graphs
        for (int i = 0; i < nodeCount; i++) {
            if (i % 2000 == 0) {
                System.out.println("Processing node " + i + ", edges created: " + edgesCreated);
            }

            GraphNode currentNode = graph.getNode(i);

            // Connect each node to a limited number of nearby nodes
            List<Integer> candidates = new ArrayList<>();

            // Add nearby nodes in grid pattern
            int gridX = i % gridSize;
            int gridY = i / gridSize;

            // Check surrounding grid cells (3x3 neighborhood)
            for (int dx = -2; dx <= 2; dx++) {
                for (int dy = -2; dy <= 2; dy++) {
                    if (dx == 0 && dy == 0) continue;

                    int newX = gridX + dx;
                    int newY = gridY + dy;

                    if (newX >= 0 && newX < gridSize && newY >= 0 && newY < gridSize) {
                        int candidateId = newY * gridSize + newX;
                        if (candidateId < nodeCount && candidateId > i) {
                            candidates.add(candidateId);
                        }
                    }
                }
            }

            // Also add some random long-distance connections
            for (int k = 0; k < 3; k++) {
                int randomId = random.nextInt(nodeCount);
                if (randomId > i) {
                    candidates.add(randomId);
                }
            }

            // Connect to a subset of candidates
            Collections.shuffle(candidates, random);
            int connectionsToMake = Math.min(8, candidates.size());

            for (int j = 0; j < connectionsToMake; j++) {
                int targetId = candidates.get(j);
                GraphNode targetNode = graph.getNode(targetId);
                double distance = currentNode.getHeuristicDistance(targetNode);

                // Only connect if not too far and with some probability
                if (distance < 20 || (distance < 50 && random.nextDouble() < 0.1)) {
                    double weight = distance * (0.9 + random.nextDouble() * 0.2);
                    graph.addBidirectionalEdge(i, targetId, weight);
                    edgesCreated += 2; // Bidirectional
                }
            }
        }

        System.out.println("Ensuring connectivity...");
        addMinimumConnectivity(graph, random);
        
        System.out.println("Very large dataset created successfully!");
        System.out.println("Nodes: " + graph.getNodeCount());
        System.out.println("Total edges: " + countTotalEdges(graph));

        return graph;
    }
    
    /**
     * Count total edges in the graph
     */
    private static int countTotalEdges(Graph graph) {
        int totalEdges = 0;
        for (GraphNode node : graph.getAllNodes()) {
            totalEdges += node.getEdges().size();
        }
        return totalEdges;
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