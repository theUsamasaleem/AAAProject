import java.util.*;

/**
 * Quick test to demonstrate Modern SSSP advantages on specific datasets
 */
public class QuickModernSSSPTest {

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("QUICK MODERN SSSP ADVANTAGE TEST");
        System.out.println("Testing smaller optimized datasets");
        System.out.println("==============================================\n");

        // Test 1: Dense clustered graph (5,000 nodes)
        System.out.println("=== TEST 1: Dense Clustered Graph (5,000 nodes) ===");
        testDenseGraph();

        // Test 2: High connectivity graph (3,000 nodes)
        System.out.println("\n=== TEST 2: High Connectivity Graph (3,000 nodes) ===");
        testHighConnectivity();

        // Test 3: Layered graph (10,000 nodes)
        System.out.println("\n=== TEST 3: Layered Priority Graph (10,000 nodes) ===");
        testLayeredGraph();

        System.out.println("\n==============================================");
        System.out.println("QUICK TEST COMPLETE");
        System.out.println("==============================================");
    }

    private static void testDenseGraph() {
        System.out.println("Creating dense clustered graph...");
        Graph graph = DatasetGenerator.generateModernOptimizedDataset(5000);
        printStats(graph);

        // Test strategic paths
        runQuickTest(graph, "Dense Cluster", 0, 2500, "Cluster_Start", "Cluster_Mid");
        runQuickTest(graph, "Dense Cluster", 1000, 4500, "Dense_1000", "Dense_4500");
    }

    private static void testHighConnectivity() {
        System.out.println("Creating high connectivity graph...");
        Graph graph = createHighConnectivityGraph(3000);
        printStats(graph);

        // Test high-connectivity scenarios
        runQuickTest(graph, "High Connectivity", 0, 1500, "HighConn_Start", "HighConn_Mid");
        runQuickTest(graph, "High Connectivity", 500, 2999, "HighConn_500", "HighConn_End");
    }

    private static void testLayeredGraph() {
        System.out.println("Creating layered priority graph...");
        Graph graph = DatasetGenerator.generateLayeredOptimizedDataset(10000);
        printStats(graph);

        // Test layer traversals
        runQuickTest(graph, "Layered Priority", 0, 9999, "Layer_Start", "Layer_End");
        runQuickTest(graph, "Layered Priority", 1000, 8000, "Layer_1000", "Layer_8000");
    }

    private static Graph createHighConnectivityGraph(int nodeCount) {
        Graph graph = new Graph();
        Random random = new Random(42);

        // Create nodes in circular pattern
        for (int i = 0; i < nodeCount; i++) {
            double angle = 2 * Math.PI * i / nodeCount;
            double radius = 50 + random.nextGaussian() * 10;

            double x = radius * Math.cos(angle);
            double y = radius * Math.sin(angle);

            graph.addNode("HighConn_" + i, x, y);
        }

        // Create high-density connections
        for (int i = 0; i < nodeCount; i++) {
            GraphNode currentNode = graph.getNode(i);

            // Connect to nearby nodes with high probability
            for (int j = i + 1; j < nodeCount && currentNode.getEdges().size() < 25; j++) {
                GraphNode otherNode = graph.getNode(j);
                double distance = currentNode.getHeuristicDistance(otherNode);

                // High connection probability for nearby nodes
                double connectionProb = Math.exp(-distance / 30.0);
                if (random.nextDouble() < connectionProb) {
                    double weight = distance * (0.7 + random.nextDouble() * 0.6);
                    graph.addBidirectionalEdge(i, j, weight);
                }
            }
        }

        return graph;
    }

    private static void runQuickTest(Graph graph, String type, int startId, int endId,
                                   String startName, String endName) {
        GraphNode start = graph.getNode(startId);
        GraphNode end = graph.getNode(endId);

        if (start == null || end == null) {
            System.err.println("Invalid nodes: " + startId + " or " + endId);
            return;
        }

        System.out.printf("Testing %s: %s -> %s%n", type, startName, endName);

        // Warm up
        System.gc();

        // Run multiple times for accuracy
        long dijkstraTotal = 0;
        long modernTotal = 0;
        DijkstraAlgorithm.Result dijkstraResult = null;
        ModernSSSPAlgorithm.Result modernResult = null;

        int runs = 5;
        for (int i = 0; i < runs; i++) {
            System.gc();

            // Dijkstra
            long start1 = System.nanoTime();
            dijkstraResult = DijkstraAlgorithm.findShortestPath(graph, start, end);
            dijkstraTotal += System.nanoTime() - start1;

            System.gc();

            // Modern SSSP
            long start2 = System.nanoTime();
            modernResult = ModernSSSPAlgorithm.findShortestPath(graph, start, end);
            modernTotal += System.nanoTime() - start2;
        }

        double avgDijkstra = (dijkstraTotal / runs) / 1_000_000.0;
        double avgModern = (modernTotal / runs) / 1_000_000.0;
        double speedup = avgDijkstra / avgModern;

        String winner = speedup > 1.0 ? "MODERN SSSP" : "DIJKSTRA";
        String performance = speedup > 1.0 ?
                           String.format("%.2fx FASTER", speedup) :
                           String.format("%.2fx SLOWER", 1.0/speedup);

        System.out.printf("  Dijkstra: %.3f ms, Modern SSSP: %.3f ms%n", avgDijkstra, avgModern);
        System.out.printf("  Winner: %s (%s)%n", winner, performance);

        // Verify correctness
        double distanceDiff = Math.abs(dijkstraResult.getTotalDistance() - modernResult.getTotalDistance());
        if (distanceDiff > 0.01) {
            System.out.printf("  ⚠️ WARNING: Distance mismatch (%.3f)%n", distanceDiff);
        } else {
            System.out.println("  ✅ Results verified: PASSED");
        }

        // Additional metrics
        System.out.printf("  Nodes explored - Dijkstra: %d, Modern: %d%n",
                         dijkstraResult.getNodesExplored(), modernResult.getNodesExplored());
        System.out.printf("  Memory - Dijkstra: %d bytes, Modern: %d bytes%n",
                         dijkstraResult.getMemoryUsedBytes(), modernResult.getMemoryUsedBytes());
        System.out.printf("  Modern data ops: %d%n", modernResult.getDataStructureOperations());

        System.out.println();
    }

    private static void printStats(Graph graph) {
        int nodeCount = graph.getNodeCount();
        int edgeCount = 0;
        for (GraphNode node : graph.getAllNodes()) {
            edgeCount += node.getEdges().size();
        }
        double avgDegree = edgeCount / (double) nodeCount;

        System.out.printf("Graph: %d nodes, %d edges, %.1f avg degree%n",
                         nodeCount, edgeCount, avgDegree);
    }
}
