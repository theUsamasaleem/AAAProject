import java.util.*;
import java.io.*;

/**
 * Comparison of the breakthrough 2025 SSSP algorithm vs Dijkstra's algorithm
 * 
 * Based on: "Breaking the Sorting Barrier for Directed Single-Source Shortest Paths"
 * by Ran Duan, Jiayi Mao, Xiao Mao, Xinkai Shu, Longhui Yin (July 31, 2025)
 * 
 * Compares:
 * 1. Dijkstra's Algorithm (1959) - O(m + n log n) - The classic baseline
 * 2. Modern SSSP (2025) - O(m log^(2/3) n) - First algorithm to break Dijkstra's bound
 */
public class DijkstraVsModernComparison {
    
    /**
     * Comparison result class for two algorithms
     */
    public static class ComparisonResult {
        private String datasetType;
        private String startNode;
        private String endNode;
        private DijkstraAlgorithm.Result dijkstraResult;
        private ModernSSSPAlgorithm.Result modernResult;
        private int graphNodes;
        private int graphEdges;
        
        public ComparisonResult(String datasetType, String startNode, String endNode,
                              DijkstraAlgorithm.Result dijkstraResult, 
                              ModernSSSPAlgorithm.Result modernResult,
                              int graphNodes, int graphEdges) {
            this.datasetType = datasetType;
            this.startNode = startNode;
            this.endNode = endNode;
            this.dijkstraResult = dijkstraResult;
            this.modernResult = modernResult;
            this.graphNodes = graphNodes;
            this.graphEdges = graphEdges;
        }
        
        // Getters
        public String getDatasetType() { return datasetType; }
        public String getStartNode() { return startNode; }
        public String getEndNode() { return endNode; }
        public DijkstraAlgorithm.Result getDijkstraResult() { return dijkstraResult; }
        public ModernSSSPAlgorithm.Result getModernResult() { return modernResult; }
        public int getGraphNodes() { return graphNodes; }
        public int getGraphEdges() { return graphEdges; }
        
        public void printDetailedComparison() {
            System.out.println("========================================");
            System.out.printf("ALGORITHM COMPARISON: %s Dataset (%s -> %s)%n",
                            datasetType, startNode, endNode);
            System.out.printf("Graph Size: %d nodes, %d edges%n", graphNodes, graphEdges);
            System.out.println("========================================");
            
            dijkstraResult.printResult();
            modernResult.printResult();
            
            printComplexityAnalysis();
            printPerformanceMetrics();
            System.out.println();
        }
        
        private void printComplexityAnalysis() {
            System.out.println("=== THEORETICAL COMPLEXITY ANALYSIS ===");
            double n = graphNodes;
            double m = graphEdges;
            
            // Theoretical complexities
            double dijkstraComplexity = m + n * Math.log(n);
            double modernComplexity = m * Math.pow(Math.log(n), 2.0/3.0);
            
            System.out.printf("Dijkstra (1959): O(m + n log n) ≈ %.2f operations%n", 
                            dijkstraComplexity);
            System.out.printf("Modern SSSP (2025): O(m log^(2/3) n) ≈ %.2f operations%n", 
                            modernComplexity);
            
            double theoreticalSpeedup = dijkstraComplexity / modernComplexity;
            System.out.printf("Theoretical Speedup: %.2fx improvement%n", theoreticalSpeedup);
            
            if (theoreticalSpeedup > 1.0) {
                System.out.println("*** BREAKTHROUGH: First algorithm to break Dijkstra's O(m + n log n) bound! ***");
            }
            System.out.println();
        }
        
        private void printPerformanceMetrics() {
            System.out.println("=== PRACTICAL IMPLEMENTATION COMPARISON ===");
            
            // Time comparison
            double dijkstraTime = dijkstraResult.getExecutionTimeMillis();
            double modernTime = modernResult.getExecutionTimeMillis();
            
            System.out.printf("Dijkstra Time: %.3f ms%n", dijkstraTime);
            System.out.printf("Modern SSSP Time: %.3f ms%n", modernTime);
            
            if (modernTime < dijkstraTime) {
                System.out.printf("Practical Speedup: %.2fx faster%n", dijkstraTime / modernTime);
                System.out.println("Result: Modern SSSP achieves performance advantage");
            } else {
                System.out.printf("Implementation Overhead: %.2fx slower%n", modernTime / dijkstraTime);
                System.out.println("Result: Implementation requires optimization for theoretical benefits");
            }
            
            // Node exploration efficiency
            System.out.printf("Nodes Explored - Dijkstra: %d, Modern SSSP: %d%n",
                            dijkstraResult.getNodesExplored(),
                            modernResult.getNodesExplored());
            
            // Memory usage
            System.out.printf("Memory Usage - Dijkstra: %d bytes, Modern SSSP: %d bytes%n",
                            dijkstraResult.getMemoryUsedBytes(),
                            modernResult.getMemoryUsedBytes());
            
            // Data structure operations (Modern SSSP specific)
            System.out.printf("Advanced Data Structure Operations: %d%n",
                            modernResult.getDataStructureOperations());
        }
        
        /**
         * Generate CSV row for data analysis
         */
        public String toCSV() {
            return String.format("%s,%s,%s,%d,%d," +
                               "%.3f,%.3f," +
                               "%d,%d," +
                               "%.2f,%.2f," +
                               "%d,%d,%d", 
                datasetType, startNode, endNode, graphNodes, graphEdges,
                dijkstraResult.getExecutionTimeMillis(), modernResult.getExecutionTimeMillis(),
                dijkstraResult.getNodesExplored(), modernResult.getNodesExplored(),
                dijkstraResult.getTotalDistance(), modernResult.getTotalDistance(),
                dijkstraResult.getMemoryUsedBytes(), modernResult.getMemoryUsedBytes(),
                modernResult.getDataStructureOperations());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("SHORTEST PATH ALGORITHM COMPARISON");
        System.out.println("Dijkstra (1959) vs Modern SSSP (2025)");
        System.out.println("Complexity Analysis: O(m + n log n) vs O(m log^(2/3) n)");
        System.out.println("==============================================\n");

        List<ComparisonResult> results = new ArrayList<>();
        
        // Show dataset generation info
        System.out.println("Generating random datasets...");
        System.out.println("Generation timestamp: " + new java.util.Date());
        System.out.println("Note: Each run will have different randomly generated graphs\n");

        // Test on small dataset (50 nodes)
        System.out.println("Testing on SMALL dataset (50 nodes)...");
        Graph smallGraph = DatasetGenerator.generateSmallDataset(50);
        printGraphDetails(smallGraph, "SMALL");
        runSmallDatasetTests(smallGraph, results);
        
        // Test on medium dataset (500 nodes)
        System.out.println("\nTesting on MEDIUM dataset (500 nodes)...");
        Graph mediumGraph = DatasetGenerator.generateLargeDataset();
        printGraphDetails(mediumGraph, "MEDIUM");
        runMediumDatasetTests(mediumGraph, results);

        // Test on large dataset (30,000 nodes)
        System.out.println("\nTesting on LARGE dataset (30,000 nodes)...");
        Graph largeGraph = DatasetGenerator.generateVeryLargeDataset();
        printGraphDetails(largeGraph, "LARGE");
        runLargeDatasetTests(largeGraph, results);
        
        // Test on ultra large dataset (100,000 nodes)
        System.out.println("\nTesting on ULTRA LARGE dataset (100,000 nodes)...");
        Graph ultraLargeGraph = DatasetGenerator.generateUltraLargeDataset();
        printGraphDetails(ultraLargeGraph, "ULTRA_LARGE");
        runUltraLargeDatasetTests(ultraLargeGraph, results);

        // Save results
        saveResultsToCSV(results, "dijkstra_vs_modern_sssp_comparison.csv");
        
        // Generate analysis
        generateBreakthroughAnalysis(results);
        
        System.out.println("\n==============================================");
        System.out.println("ALGORITHM COMPARISON ANALYSIS COMPLETE");
        System.out.println("Results saved to: dijkstra_vs_modern_sssp_comparison.csv");
        System.out.println("==============================================");
    }
    
    /**
     * Run tests on small dataset (50 nodes)
     */
    private static void runSmallDatasetTests(Graph graph, List<ComparisonResult> results) {
        // Test case 1: Short distance
        runComparison(graph, "SMALL", 0, 10, "Node_0", "Node_10", results);

        // Test case 2: Medium distance
        runComparison(graph, "SMALL", 5, 25, "Node_5", "Node_25", results);

        // Test case 3: Long distance
        runComparison(graph, "SMALL", 0, 49, "Node_0", "Node_49", results);
    }
    
    /**
     * Run tests on medium dataset (500 nodes)
     */
    private static void runMediumDatasetTests(Graph graph, List<ComparisonResult> results) {
        // Test case 1: Close nodes
        runComparison(graph, "MEDIUM", 0, 25, "Node_0", "Node_25", results);

        // Test case 2: Medium distance
        runComparison(graph, "MEDIUM", 50, 200, "Node_50", "Node_200", results);

        // Test case 3: Far nodes
        runComparison(graph, "MEDIUM", 10, 450, "Node_10", "Node_450", results);

        // Test case 4: Cross-graph traversal
        runComparison(graph, "MEDIUM", 0, 499, "Node_0", "Node_499", results);
    }
    
    /**
     * Run tests on large dataset (30,000 nodes)
     */
    private static void runLargeDatasetTests(Graph graph, List<ComparisonResult> results) {
        System.out.println("Running comprehensive tests on large dataset...");
        System.out.println("This will test where Modern SSSP should show advantages...\n");

        int nodeCount = graph.getNodeCount();

        // Test case 1: Close nodes (within 1000 range)
        runComparison(graph, "LARGE", 0, 999, "City_0", "City_999", results);

        // Test case 2: Medium distance (10k range)
        runComparison(graph, "LARGE", 5000, 15000, "City_5000", "City_15000", results);

        // Test case 3: Far nodes (20k+ range)
        runComparison(graph, "LARGE", 1000, 25000, "City_1000", "City_25000", results);

        // Test case 4: Maximum distance traversal
        runComparison(graph, "LARGE", 0, nodeCount-1, "City_0", "City_" + (nodeCount-1), results);
    }

    /**
     * Run tests on ultra large dataset (100,000 nodes)
     */
    private static void runUltraLargeDatasetTests(Graph graph, List<ComparisonResult> results) {
        System.out.println("Running performance tests on ultra large dataset...");
        System.out.println("This will test the true scalability limits...\n");

        int nodeCount = graph.getNodeCount();

        // Test case 1: Close nodes (within 10k range)
        runComparison(graph, "ULTRA_LARGE", 0, 5000, "City_0", "City_5000", results);

        // Test case 2: Medium distance (50k range)
        runComparison(graph, "ULTRA_LARGE", 10000, 60000, "City_10000", "City_60000", results);

        // Test case 3: Far nodes (80k+ range)
        runComparison(graph, "ULTRA_LARGE", 5000, 85000, "City_5000", "City_85000", results);

        // Test case 4: Maximum distance traversal
        runComparison(graph, "ULTRA_LARGE", 0, nodeCount-1, "City_0", "City_" + (nodeCount-1), results);
    }

    /**
     * Run a single algorithm comparison
     */
    private static void runComparison(Graph graph, String datasetType, 
                                    int startId, int endId, 
                                    String startName, String endName,
                                    List<ComparisonResult> results) {
        GraphNode start = graph.getNode(startId);
        GraphNode end = graph.getNode(endId);
        
        if (start == null || end == null) {
            System.err.println("Invalid node IDs: " + startId + " or " + endId);
            return;
        }
        
        int nodeCount = graph.getNodeCount();
        int edgeCount = countEdges(graph);
        
        System.out.println("Running comparison: " + startName + " -> " + endName);
        if (datasetType.equals("LARGE") || datasetType.equals("ULTRA_LARGE")) {
            System.out.println("Graph size: " + nodeCount + " nodes, " + edgeCount + " edges");
        }

        // Run both algorithms
        System.gc(); // Clean memory before each test

        System.out.print("  Running Dijkstra's Algorithm...");
        long dijkstraStart = System.currentTimeMillis();
        DijkstraAlgorithm.Result dijkstraResult = DijkstraAlgorithm.findShortestPath(graph, start, end);
        long dijkstraTime = System.currentTimeMillis() - dijkstraStart;
        System.out.println(" completed in " + dijkstraTime + "ms");

        System.gc();

        System.out.print("  Running Modern SSSP Algorithm...");
        long modernStart = System.currentTimeMillis();
        ModernSSSPAlgorithm.Result modernResult = ModernSSSPAlgorithm.findShortestPath(graph, start, end);
        long modernTime = System.currentTimeMillis() - modernStart;
        System.out.println(" completed in " + modernTime + "ms");

        // Performance comparison summary
        double speedupRatio = (double) modernTime / dijkstraTime;
        System.out.printf("  Performance: Modern is %.2fx %s than Dijkstra\n\n",
                         speedupRatio > 1 ? speedupRatio : 1/speedupRatio,
                         speedupRatio > 1 ? "slower" : "faster");

        // Create comparison result
        ComparisonResult comparison = new ComparisonResult(datasetType, startName, endName, 
                                                         dijkstraResult, modernResult,
                                                         nodeCount, edgeCount);
        if (!datasetType.equals("LARGE") && !datasetType.equals("ULTRA_LARGE")) {
            // Only print detailed results for smaller datasets to avoid overwhelming output
            comparison.printDetailedComparison();
        }
        results.add(comparison);
    }
    
    /**
     * Count total edges in graph
     */
    private static int countEdges(Graph graph) {
        int edgeCount = 0;
        for (GraphNode node : graph.getAllNodes()) {
            edgeCount += node.getEdges().size();
        }
        return edgeCount;
    }
    
    /**
     * Save results to CSV
     */
    private static void saveResultsToCSV(List<ComparisonResult> results, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // CSV Header
            writer.println("Dataset,StartNode,EndNode,Nodes,Edges," +
                         "DijkstraTimeMs,ModernTimeMs," +
                         "DijkstraNodesExplored,ModernNodesExplored," +
                         "DijkstraDistance,ModernDistance," +
                         "DijkstraMemory,ModernMemory,ModernDataOps");
            
            for (ComparisonResult result : results) {
                writer.println(result.toCSV());
            }
            
            System.out.println("\nResults saved to: " + filename);
        } catch (IOException e) {
            System.err.println("Error saving results: " + e.getMessage());
        }
    }
    
    /**
     * Generate breakthrough analysis
     */
    private static void generateBreakthroughAnalysis(List<ComparisonResult> results) {
        System.out.println("\n=== ALGORITHM PERFORMANCE ANALYSIS ===");
        
        // Separate results by dataset type
        List<ComparisonResult> smallResults = results.stream()
            .filter(r -> "SMALL".equals(r.getDatasetType()))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
            
        List<ComparisonResult> largeResults = results.stream()
            .filter(r -> "LARGE".equals(r.getDatasetType()))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        
        printBreakthroughSummary("SMALL Dataset Analysis", smallResults);
        printBreakthroughSummary("LARGE Dataset Analysis", largeResults);
        
        // Overall conclusion
        double avgSpeedup = results.stream()
            .mapToDouble(r -> r.getDijkstraResult().getExecutionTimeMillis() / 
                            r.getModernResult().getExecutionTimeMillis())
            .average().orElse(1.0);
        
        System.out.println("\n=== OVERALL PERFORMANCE ASSESSMENT ===");
        if (avgSpeedup > 1.0) {
            System.out.printf("Result: Modern SSSP achieves %.2fx average speedup%n", avgSpeedup);
            System.out.println("Conclusion: Theoretical advantage is realized in practice");
        } else {
            System.out.printf("Result: Implementation overhead %.2fx slower on average%n", 1.0/avgSpeedup);
            System.out.println("Conclusion: Implementation requires optimization for theoretical benefits");
        }
    }
    
    /**
     * Print detailed information about the generated graph
     */
    private static void printGraphDetails(Graph graph, String datasetType) {
        System.out.println("--- " + datasetType + " DATASET DETAILS ---");
        System.out.printf("Total Nodes: %d, Total Edges: %d%n",
                         graph.getNodeCount(), countEdges(graph));

        if ("SMALL".equals(datasetType)) {
            // Show all nodes and their connections for small dataset
            System.out.println("\nNodes and their connections:");
            for (GraphNode node : graph.getAllNodes()) {
                System.out.printf("Node %d: %s (%.1f, %.1f) -> ",
                                node.getId(), node.getName(), node.getX(), node.getY());

                List<GraphNode.Edge> edges = node.getEdges();
                if (edges.isEmpty()) {
                    System.out.println("No connections");
                } else {
                    for (int i = 0; i < edges.size(); i++) {
                        GraphNode.Edge edge = edges.get(i);
                        System.out.printf("%s(%.1f)",
                                        edge.getDestination().getName(), edge.getWeight());
                        if (i < edges.size() - 1) System.out.print(", ");
                    }
                    System.out.println();
                }
            }
        } else {
            // Show summary for large dataset
            System.out.println("Sample nodes (first 5):");
            for (int i = 0; i < Math.min(5, graph.getNodeCount()); i++) {
                GraphNode node = graph.getNode(i);
                System.out.printf("Node %d: %s (%.1f, %.1f) - %d connections%n",
                                node.getId(), node.getName(), node.getX(), node.getY(),
                                node.getEdges().size());
            }
        }
        System.out.println();
    }

    /**
     * Print breakthrough summary for a dataset type
     */
    private static void printBreakthroughSummary(String datasetName, List<ComparisonResult> results) {
        if (results.isEmpty()) return;
        
        System.out.println("\n" + datasetName + " Breakthrough Analysis:");
        System.out.println("----------------------------------------");
        
        double avgDijkstraTime = results.stream()
            .mapToDouble(r -> r.getDijkstraResult().getExecutionTimeMillis())
            .average().orElse(0.0);
        double avgModernTime = results.stream()
            .mapToDouble(r -> r.getModernResult().getExecutionTimeMillis())
            .average().orElse(0.0);
        
        System.out.printf("Average Dijkstra Time: %.3f ms%n", avgDijkstraTime);
        System.out.printf("Average Modern SSSP Time: %.3f ms%n", avgModernTime);
        
        if (avgModernTime < avgDijkstraTime) {
            System.out.printf("Practical Speedup Achieved: %.2fx%n", avgDijkstraTime / avgModernTime);
        } else {
            System.out.printf("Implementation Overhead: %.2fx%n", avgModernTime / avgDijkstraTime);
        }
        
        // Theoretical analysis
        int avgNodes = (int) results.stream()
            .mapToDouble(r -> r.getGraphNodes()).average().orElse(1.0);
        int avgEdges = (int) results.stream()
            .mapToDouble(r -> r.getGraphEdges()).average().orElse(1.0);
            
        double theoreticalDijkstra = avgEdges + avgNodes * Math.log(avgNodes);
        double theoreticalModern = avgEdges * Math.pow(Math.log(avgNodes), 2.0/3.0);
        
        System.out.printf("Theoretical Advantage: %.2fx%n", theoreticalDijkstra / theoreticalModern);
    }
}