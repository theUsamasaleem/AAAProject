import java.util.*;
import java.io.*;

/**
 * Main class for running algorithm comparisons on different datasets
 */
public class AlgorithmComparison {
    
    /**
     * Comparison result class to store both algorithm results
     */
    public static class ComparisonResult {
        private String datasetType;
        private String startNode;
        private String endNode;
        private DijkstraAlgorithm.Result dijkstraResult;
        private AStarAlgorithm.Result astarResult;
        
        public ComparisonResult(String datasetType, String startNode, String endNode,
                              DijkstraAlgorithm.Result dijkstraResult, 
                              AStarAlgorithm.Result astarResult) {
            this.datasetType = datasetType;
            this.startNode = startNode;
            this.endNode = endNode;
            this.dijkstraResult = dijkstraResult;
            this.astarResult = astarResult;
        }
        
        // Getters
        public String getDatasetType() { return datasetType; }
        public String getStartNode() { return startNode; }
        public String getEndNode() { return endNode; }
        public DijkstraAlgorithm.Result getDijkstraResult() { return dijkstraResult; }
        public AStarAlgorithm.Result getAstarResult() { return astarResult; }
        
        public void printComparison() {
            System.out.println("========================================");
            System.out.printf("COMPARISON: %s Dataset (%s -> %s)%n", datasetType, startNode, endNode);
            System.out.println("========================================");
            
            dijkstraResult.printResult();
            astarResult.printResult();
            
            System.out.println("=== PERFORMANCE COMPARISON ===");
            double speedupRatio = (double) dijkstraResult.getExecutionTimeNanos() / 
                                astarResult.getExecutionTimeNanos();
            System.out.printf("Speed Improvement (A* vs Dijkstra): %.2fx faster%n", speedupRatio);
            
            double explorationRatio = (double) dijkstraResult.getNodesExplored() / 
                                    astarResult.getNodesExplored();
            System.out.printf("Node Exploration Efficiency: %.2fx fewer nodes explored%n", explorationRatio);
            
            System.out.printf("Memory Difference: %d bytes%n", 
                Math.abs(dijkstraResult.getMemoryUsedBytes() - astarResult.getMemoryUsedBytes()));
            
            System.out.println();
        }
        
        /**
         * Generate CSV row for data analysis
         */
        public String toCSV() {
            return String.format("%s,%s,%s,%.3f,%.3f,%d,%d,%.2f,%.2f,%d,%d", 
                datasetType, startNode, endNode,
                dijkstraResult.getExecutionTimeMillis(), astarResult.getExecutionTimeMillis(),
                dijkstraResult.getNodesExplored(), astarResult.getNodesExplored(),
                dijkstraResult.getTotalDistance(), astarResult.getTotalDistance(),
                dijkstraResult.getMemoryUsedBytes(), astarResult.getMemoryUsedBytes());
        }
    }
    
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("ALGORITHM COMPARISON: DIJKSTRA VS A*");
        System.out.println("==============================================\\n");
        
        List<ComparisonResult> results = new ArrayList<>();
        
        // Test on small dataset
        System.out.println("Generating and testing SMALL dataset...");
        Graph smallGraph = DatasetGenerator.generateSmallDataset();
        DatasetGenerator.saveDatasetToFile(smallGraph, "small_dataset.csv");
        
        // Run multiple test cases on small dataset
        runSmallDatasetTests(smallGraph, results);
        
        // Test on large dataset
        System.out.println("\\nGenerating and testing LARGE dataset...");
        Graph largeGraph = DatasetGenerator.generateLargeDataset();
        DatasetGenerator.saveDatasetToFile(largeGraph, "large_dataset.csv");
        
        // Run multiple test cases on large dataset
        runLargeDatasetTests(largeGraph, results);
        
        // Save results for visualization
        saveResultsToCSV(results, "algorithm_comparison_results.csv");
        
        // Generate summary statistics
        generateSummaryStatistics(results);
        
        System.out.println("\\n==============================================");
        System.out.println("COMPARISON COMPLETE - Check generated files:");
        System.out.println("- small_dataset.csv: Small graph data");
        System.out.println("- large_dataset.csv: Large graph data");  
        System.out.println("- algorithm_comparison_results.csv: Performance data");
        System.out.println("==============================================");
    }
    
    /**
     * Run tests on small dataset
     */
    private static void runSmallDatasetTests(Graph graph, List<ComparisonResult> results) {
        // Test case 1: Short distance
        runSingleComparison(graph, "SMALL", 0, 3, "CityCenter", "Hospital", results);
        
        // Test case 2: Medium distance
        runSingleComparison(graph, "SMALL", 1, 8, "Airport", "Factory", results);
        
        // Test case 3: Long distance
        runSingleComparison(graph, "SMALL", 7, 11, "Port", "Beach", results);
        
        // Test case 4: Cross-city route
        runSingleComparison(graph, "SMALL", 0, 2, "CityCenter", "University", results);
    }
    
    /**
     * Run tests on large dataset
     */
    private static void runLargeDatasetTests(Graph graph, List<ComparisonResult> results) {
        Random random = new Random(42);
        
        // Test case 1: Close nodes
        runSingleComparison(graph, "LARGE", 0, 25, "Node_0", "Node_25", results);
        
        // Test case 2: Medium distance
        runSingleComparison(graph, "LARGE", 50, 200, "Node_50", "Node_200", results);
        
        // Test case 3: Far nodes
        runSingleComparison(graph, "LARGE", 10, 450, "Node_10", "Node_450", results);
        
        // Test case 4: Random distant nodes
        runSingleComparison(graph, "LARGE", 75, 375, "Node_75", "Node_375", results);
        
        // Test case 5: Cross-graph traversal
        runSingleComparison(graph, "LARGE", 0, 499, "Node_0", "Node_499", results);
    }
    
    /**
     * Run a single algorithm comparison
     */
    private static void runSingleComparison(Graph graph, String datasetType, 
                                          int startId, int endId, 
                                          String startName, String endName,
                                          List<ComparisonResult> results) {
        GraphNode start = graph.getNode(startId);
        GraphNode end = graph.getNode(endId);
        
        if (start == null || end == null) {
            System.err.println("Invalid node IDs: " + startId + " or " + endId);
            return;
        }
        
        // Run Dijkstra
        DijkstraAlgorithm.Result dijkstraResult = DijkstraAlgorithm.findShortestPath(graph, start, end);
        
        // Run A*
        AStarAlgorithm.Result astarResult = AStarAlgorithm.findShortestPath(graph, start, end);
        
        // Create comparison result
        ComparisonResult comparison = new ComparisonResult(datasetType, startName, endName, 
                                                         dijkstraResult, astarResult);
        comparison.printComparison();
        results.add(comparison);
    }
    
    /**
     * Save all results to CSV file for visualization
     */
    private static void saveResultsToCSV(List<ComparisonResult> results, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // CSV Header
            writer.println("Dataset,StartNode,EndNode,DijkstraTimeMs,AStarTimeMs," +
                         "DijkstraNodesExplored,AStarNodesExplored,DijkstraDistance," +
                         "AStarDistance,DijkstraMemory,AStarMemory");
            
            // Write data rows
            for (ComparisonResult result : results) {
                writer.println(result.toCSV());
            }
            
            System.out.println("\\nResults saved to: " + filename);
        } catch (IOException e) {
            System.err.println("Error saving results: " + e.getMessage());
        }
    }
    
    /**
     * Generate summary statistics
     */
    private static void generateSummaryStatistics(List<ComparisonResult> results) {
        System.out.println("\\n=== SUMMARY STATISTICS ===");
        
        // Separate small and large dataset results
        List<ComparisonResult> smallResults = new ArrayList<>();
        List<ComparisonResult> largeResults = new ArrayList<>();
        
        for (ComparisonResult result : results) {
            if ("SMALL".equals(result.getDatasetType())) {
                smallResults.add(result);
            } else {
                largeResults.add(result);
            }
        }
        
        printDatasetSummary("SMALL Dataset", smallResults);
        printDatasetSummary("LARGE Dataset", largeResults);
    }
    
    /**
     * Print summary statistics for a dataset type
     */
    private static void printDatasetSummary(String datasetName, List<ComparisonResult> results) {
        if (results.isEmpty()) return;
        
        System.out.println("\\n" + datasetName + " Summary:");
        System.out.println("------------------------");
        
        double totalDijkstraTime = 0, totalAstarTime = 0;
        int totalDijkstraNodes = 0, totalAstarNodes = 0;
        
        for (ComparisonResult result : results) {
            totalDijkstraTime += result.getDijkstraResult().getExecutionTimeMillis();
            totalAstarTime += result.getAstarResult().getExecutionTimeMillis();
            totalDijkstraNodes += result.getDijkstraResult().getNodesExplored();
            totalAstarNodes += result.getAstarResult().getNodesExplored();
        }
        
        double avgDijkstraTime = totalDijkstraTime / results.size();
        double avgAstarTime = totalAstarTime / results.size();
        double avgDijkstraNodes = (double) totalDijkstraNodes / results.size();
        double avgAstarNodes = (double) totalAstarNodes / results.size();
        
        System.out.printf("Average Dijkstra Time: %.3f ms%n", avgDijkstraTime);
        System.out.printf("Average A* Time: %.3f ms%n", avgAstarTime);
        System.out.printf("Time Improvement: %.2fx faster%n", avgDijkstraTime / avgAstarTime);
        System.out.printf("Average Dijkstra Nodes: %.1f%n", avgDijkstraNodes);
        System.out.printf("Average A* Nodes: %.1f%n", avgAstarNodes);
        System.out.printf("Node Efficiency: %.2fx fewer%n", avgDijkstraNodes / avgAstarNodes);
    }
}