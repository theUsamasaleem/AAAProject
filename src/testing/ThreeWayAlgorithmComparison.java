import java.util.*;
import java.io.*;

/**
 * Comprehensive comparison of three shortest path algorithms:
 * 1. Dijkstra's Algorithm (1959) - O(m + n log n)
 * 2. A* Search (1968) - O(m + n log n) with heuristic optimization
 * 3. Modern SSSP (2025) - O(m log^(2/3) n) breakthrough algorithm
 */
public class ThreeWayAlgorithmComparison {
    
    /**
     * Enhanced comparison result class for three algorithms
     */
    public static class ComparisonResult {
        private String datasetType;
        private String startNode;
        private String endNode;
        private DijkstraAlgorithm.Result dijkstraResult;
        private AStarAlgorithm.Result astarResult;
        private ModernSSSPAlgorithm.Result modernResult;
        private int graphNodes;
        private int graphEdges;
        
        public ComparisonResult(String datasetType, String startNode, String endNode,
                              DijkstraAlgorithm.Result dijkstraResult, 
                              AStarAlgorithm.Result astarResult,
                              ModernSSSPAlgorithm.Result modernResult,
                              int graphNodes, int graphEdges) {
            this.datasetType = datasetType;
            this.startNode = startNode;
            this.endNode = endNode;
            this.dijkstraResult = dijkstraResult;
            this.astarResult = astarResult;
            this.modernResult = modernResult;
            this.graphNodes = graphNodes;
            this.graphEdges = graphEdges;
        }
        
        // Getters
        public String getDatasetType() { return datasetType; }
        public String getStartNode() { return startNode; }
        public String getEndNode() { return endNode; }
        public DijkstraAlgorithm.Result getDijkstraResult() { return dijkstraResult; }
        public AStarAlgorithm.Result getAstarResult() { return astarResult; }
        public ModernSSSPAlgorithm.Result getModernResult() { return modernResult; }
        public int getGraphNodes() { return graphNodes; }
        public int getGraphEdges() { return graphEdges; }
        
        public void printDetailedComparison() {
            System.out.println("========================================");
            System.out.printf("THREE-WAY COMPARISON: %s Dataset (%s -> %s)%n", 
                            datasetType, startNode, endNode);
            System.out.printf("Graph Size: %d nodes, %d edges%n", graphNodes, graphEdges);
            System.out.println("========================================");
            
            dijkstraResult.printResult();
            astarResult.printResult();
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
            double astarComplexity = m + n * Math.log(n); // Same worst case as Dijkstra
            double modernComplexity = m * Math.pow(Math.log(n), 2.0/3.0);
            
            System.out.printf("Dijkstra Theoretical: O(m + n log n) ≈ %.2f operations%n", 
                            dijkstraComplexity);
            System.out.printf("A* Theoretical: O(m + n log n) ≈ %.2f operations (with heuristic)%n", 
                            astarComplexity);
            System.out.printf("Modern SSSP Theoretical: O(m log^(2/3) n) ≈ %.2f operations%n", 
                            modernComplexity);
            
            System.out.printf("Theoretical Speedup (Modern vs Dijkstra): %.2fx%n", 
                            dijkstraComplexity / modernComplexity);
            System.out.println();
        }
        
        private void printPerformanceMetrics() {
            System.out.println("=== PRACTICAL PERFORMANCE COMPARISON ===");
            
            // Time comparison
            double dijkstraTime = dijkstraResult.getExecutionTimeMillis();
            double astarTime = astarResult.getExecutionTimeMillis();
            double modernTime = modernResult.getExecutionTimeMillis();
            
            System.out.printf("Dijkstra Time: %.3f ms%n", dijkstraTime);
            System.out.printf("A* Time: %.3f ms%n", astarTime);
            System.out.printf("Modern SSSP Time: %.3f ms%n", modernTime);
            
            // Speed improvements
            System.out.printf("A* vs Dijkstra Speedup: %.2fx%n", dijkstraTime / astarTime);
            System.out.printf("Modern vs Dijkstra Speedup: %.2fx%n", dijkstraTime / modernTime);
            System.out.printf("Modern vs A* Speedup: %.2fx%n", astarTime / modernTime);
            
            // Node exploration efficiency
            System.out.printf("Nodes Explored - Dijkstra: %d, A*: %d, Modern: %d%n",
                            dijkstraResult.getNodesExplored(),
                            astarResult.getNodesExplored(),
                            modernResult.getNodesExplored());
            
            // Memory usage
            System.out.printf("Memory Usage - Dijkstra: %d bytes, A*: %d bytes, Modern: %d bytes%n",
                            dijkstraResult.getMemoryUsedBytes(),
                            astarResult.getMemoryUsedBytes(),
                            modernResult.getMemoryUsedBytes());
        }
        
        /**
         * Generate comprehensive CSV row for data analysis
         */
        public String toCSV() {
            return String.format("%s,%s,%s,%d,%d," +
                               "%.3f,%.3f,%.3f," +
                               "%d,%d,%d," +
                               "%.2f,%.2f,%.2f," +
                               "%d,%d,%d,%d", 
                datasetType, startNode, endNode, graphNodes, graphEdges,
                dijkstraResult.getExecutionTimeMillis(), astarResult.getExecutionTimeMillis(), 
                modernResult.getExecutionTimeMillis(),
                dijkstraResult.getNodesExplored(), astarResult.getNodesExplored(), 
                modernResult.getNodesExplored(),
                dijkstraResult.getTotalDistance(), astarResult.getTotalDistance(), 
                modernResult.getTotalDistance(),
                dijkstraResult.getMemoryUsedBytes(), astarResult.getMemoryUsedBytes(), 
                modernResult.getMemoryUsedBytes(), modernResult.getDataStructureOperations());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("THREE-WAY ALGORITHM COMPARISON");
        System.out.println("Dijkstra (1959) vs A* (1968) vs Modern SSSP (2025)");
        System.out.println("==============================================\\n");
        
        List<ComparisonResult> results = new ArrayList<>();
        
        // Test on small dataset
        System.out.println("Testing on SMALL dataset...");
        Graph smallGraph = DatasetGenerator.generateSmallDataset();
        runSmallDatasetTests(smallGraph, results);
        
        // Test on large dataset
        System.out.println("\\nTesting on LARGE dataset...");
        Graph largeGraph = DatasetGenerator.generateLargeDataset();
        runLargeDatasetTests(largeGraph, results);
        
        // Save comprehensive results
        saveResultsToCSV(results, "three_way_algorithm_comparison.csv");
        
        // Generate detailed analysis
        generateAdvancedStatistics(results);
        
        System.out.println("\\n==============================================");
        System.out.println("ANALYSIS COMPLETE - Generated Files:");
        System.out.println("- three_way_algorithm_comparison.csv: Complete performance data");
        System.out.println("==============================================");
    }
    
    /**
     * Run tests on small dataset with all three algorithms
     */
    private static void runSmallDatasetTests(Graph graph, List<ComparisonResult> results) {
        // Multiple test cases with varying path lengths
        runThreeWayComparison(graph, "SMALL", 0, 3, "CityCenter", "Hospital", results);
        runThreeWayComparison(graph, "SMALL", 1, 8, "Airport", "Factory", results);
        runThreeWayComparison(graph, "SMALL", 7, 11, "Port", "Beach", results);
        runThreeWayComparison(graph, "SMALL", 0, 2, "CityCenter", "University", results);
        runThreeWayComparison(graph, "SMALL", 9, 4, "Stadium", "Mall", results);
    }
    
    /**
     * Run tests on large dataset with all three algorithms
     */
    private static void runLargeDatasetTests(Graph graph, List<ComparisonResult> results) {
        // Progressive distance tests to show scalability
        runThreeWayComparison(graph, "LARGE", 0, 25, "Node_0", "Node_25", results);
        runThreeWayComparison(graph, "LARGE", 50, 150, "Node_50", "Node_150", results);
        runThreeWayComparison(graph, "LARGE", 100, 300, "Node_100", "Node_300", results);
        runThreeWayComparison(graph, "LARGE", 10, 450, "Node_10", "Node_450", results);
        runThreeWayComparison(graph, "LARGE", 0, 499, "Node_0", "Node_499", results);
    }
    
    /**
     * Run a comprehensive three-way algorithm comparison
     */
    private static void runThreeWayComparison(Graph graph, String datasetType, 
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
        
        // Run all three algorithms
        System.gc(); // Clean memory before each test
        DijkstraAlgorithm.Result dijkstraResult = DijkstraAlgorithm.findShortestPath(graph, start, end);
        
        System.gc();
        AStarAlgorithm.Result astarResult = AStarAlgorithm.findShortestPath(graph, start, end);
        
        System.gc();
        ModernSSSPAlgorithm.Result modernResult = ModernSSSPAlgorithm.findShortestPath(graph, start, end);
        
        // Create comprehensive comparison result
        ComparisonResult comparison = new ComparisonResult(datasetType, startName, endName, 
                                                         dijkstraResult, astarResult, modernResult,
                                                         nodeCount, edgeCount);
        comparison.printDetailedComparison();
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
     * Save comprehensive results to CSV
     */
    private static void saveResultsToCSV(List<ComparisonResult> results, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Enhanced CSV Header
            writer.println("Dataset,StartNode,EndNode,Nodes,Edges," +
                         "DijkstraTimeMs,AStarTimeMs,ModernTimeMs," +
                         "DijkstraNodesExplored,AStarNodesExplored,ModernNodesExplored," +
                         "DijkstraDistance,AStarDistance,ModernDistance," +
                         "DijkstraMemory,AStarMemory,ModernMemory,ModernDataOps");
            
            for (ComparisonResult result : results) {
                writer.println(result.toCSV());
            }
            
            System.out.println("\\nComprehensive results saved to: " + filename);
        } catch (IOException e) {
            System.err.println("Error saving results: " + e.getMessage());
        }
    }
    
    /**
     * Generate advanced statistical analysis
     */
    private static void generateAdvancedStatistics(List<ComparisonResult> results) {
        System.out.println("\\n=== ADVANCED ALGORITHM ANALYSIS ===");
        
        // Separate results by dataset type
        List<ComparisonResult> smallResults = results.stream()
            .filter(r -> "SMALL".equals(r.getDatasetType()))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
            
        List<ComparisonResult> largeResults = results.stream()
            .filter(r -> "LARGE".equals(r.getDatasetType()))
            .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        
        printAlgorithmSummary("SMALL Dataset", smallResults);
        printAlgorithmSummary("LARGE Dataset", largeResults);
        
        // Cross-dataset scalability analysis
        printScalabilityAnalysis(smallResults, largeResults);
    }
    
    /**
     * Print detailed algorithm summary
     */
    private static void printAlgorithmSummary(String datasetName, List<ComparisonResult> results) {
        if (results.isEmpty()) return;
        
        System.out.println("\\n" + datasetName + " - Algorithm Performance:");
        System.out.println("----------------------------------------");
        
        double avgDijkstraTime = results.stream()
            .mapToDouble(r -> r.getDijkstraResult().getExecutionTimeMillis())
            .average().orElse(0.0);
        double avgAstarTime = results.stream()
            .mapToDouble(r -> r.getAstarResult().getExecutionTimeMillis())
            .average().orElse(0.0);
        double avgModernTime = results.stream()
            .mapToDouble(r -> r.getModernResult().getExecutionTimeMillis())
            .average().orElse(0.0);
        
        double avgDijkstraNodes = results.stream()
            .mapToDouble(r -> r.getDijkstraResult().getNodesExplored())
            .average().orElse(0.0);
        double avgAstarNodes = results.stream()
            .mapToDouble(r -> r.getAstarResult().getNodesExplored())
            .average().orElse(0.0);
        double avgModernNodes = results.stream()
            .mapToDouble(r -> r.getModernResult().getNodesExplored())
            .average().orElse(0.0);
        
        System.out.printf("Average Execution Times:%n");
        System.out.printf("  Dijkstra: %.3f ms%n", avgDijkstraTime);
        System.out.printf("  A*: %.3f ms (%.2fx faster than Dijkstra)%n", 
                        avgAstarTime, avgDijkstraTime / avgAstarTime);
        System.out.printf("  Modern SSSP: %.3f ms (%.2fx faster than Dijkstra)%n", 
                        avgModernTime, avgDijkstraTime / avgModernTime);
        
        System.out.printf("Average Nodes Explored:%n");
        System.out.printf("  Dijkstra: %.1f nodes%n", avgDijkstraNodes);
        System.out.printf("  A*: %.1f nodes (%.2fx more efficient)%n", 
                        avgAstarNodes, avgDijkstraNodes / avgAstarNodes);
        System.out.printf("  Modern SSSP: %.1f nodes (%.2fx more efficient)%n", 
                        avgModernNodes, avgDijkstraNodes / avgModernNodes);
    }
    
    /**
     * Analyze scalability across dataset sizes
     */
    private static void printScalabilityAnalysis(List<ComparisonResult> smallResults, 
                                               List<ComparisonResult> largeResults) {
        System.out.println("\\n=== SCALABILITY ANALYSIS ===");
        
        if (smallResults.isEmpty() || largeResults.isEmpty()) return;
        
        // Calculate average performance increase from small to large datasets
        double smallAvgNodes = smallResults.stream()
            .mapToDouble(r -> r.getGraphNodes()).average().orElse(1.0);
        double largeAvgNodes = largeResults.stream()
            .mapToDouble(r -> r.getGraphNodes()).average().orElse(1.0);
        
        double nodeScaleFactor = largeAvgNodes / smallAvgNodes;
        
        // Time scaling analysis
        double dijkstraSmallTime = smallResults.stream()
            .mapToDouble(r -> r.getDijkstraResult().getExecutionTimeMillis())
            .average().orElse(0.0);
        double dijkstraLargeTime = largeResults.stream()
            .mapToDouble(r -> r.getDijkstraResult().getExecutionTimeMillis())
            .average().orElse(0.0);
        
        double modernSmallTime = smallResults.stream()
            .mapToDouble(r -> r.getModernResult().getExecutionTimeMillis())
            .average().orElse(0.0);
        double modernLargeTime = largeResults.stream()
            .mapToDouble(r -> r.getModernResult().getExecutionTimeMillis())
            .average().orElse(0.0);
        
        System.out.printf("Graph size scaling: %.1fx increase (small to large)%n", nodeScaleFactor);
        System.out.printf("Dijkstra time scaling: %.2fx increase%n", 
                        dijkstraLargeTime / dijkstraSmallTime);
        System.out.printf("Modern SSSP time scaling: %.2fx increase%n", 
                        modernLargeTime / modernSmallTime);
        System.out.printf("Relative advantage of Modern SSSP on large graphs: %.2fx%n",
                        (dijkstraLargeTime / modernLargeTime) / (dijkstraSmallTime / modernSmallTime));
    }
}