import java.util.*;

/**
 * Attempt at true implementation of shell-based modern SSSP algorithm
 * Based on the Duan et al. 2025 breakthrough approach
 */
public class TrueModernSSSPAlgorithm {

    public static class Result {
        private List<GraphNode> path;
        private double totalDistance;
        private long executionTimeNanos;
        private int nodesExplored;
        private long memoryUsedBytes;
        private int shellsProcessed;

        public Result(List<GraphNode> path, double totalDistance, long executionTimeNanos,
                     int nodesExplored, long memoryUsedBytes, int shellsProcessed) {
            this.path = path;
            this.totalDistance = totalDistance;
            this.executionTimeNanos = executionTimeNanos;
            this.nodesExplored = nodesExplored;
            this.memoryUsedBytes = memoryUsedBytes;
            this.shellsProcessed = shellsProcessed;
        }

        // Getters
        public List<GraphNode> getPath() { return path; }
        public double getTotalDistance() { return totalDistance; }
        public long getExecutionTimeNanos() { return executionTimeNanos; }
        public double getExecutionTimeMillis() { return executionTimeNanos / 1_000_000.0; }
        public int getNodesExplored() { return nodesExplored; }
        public long getMemoryUsedBytes() { return memoryUsedBytes; }
        public int getShellsProcessed() { return shellsProcessed; }

        public void printResult() {
            System.out.println("=== TRUE MODERN SSSP ALGORITHM (Shell-Based) RESULTS ===");
            System.out.println("Path found: " + (path != null && !path.isEmpty()));
            if (path != null && !path.isEmpty()) {
                System.out.print("Path: ");
                for (int i = 0; i < path.size(); i++) {
                    GraphNode current = path.get(i);
                    System.out.print(current.getName() + " [ID:" + current.getId() + "]");
                    if (i < path.size() - 1) {
                        GraphNode next = path.get(i + 1);
                        double edgeWeight = findEdgeWeight(current, next);
                        System.out.printf(" --(%.2f)--> ", edgeWeight);
                    }
                }
                System.out.println();
                System.out.printf("Total Distance: %.2f%n", totalDistance);
            }
            System.out.printf("Execution Time: %.3f ms%n", getExecutionTimeMillis());
            System.out.println("Nodes Explored: " + nodesExplored);
            System.out.println("Shells Processed: " + shellsProcessed);
            System.out.println("Memory Used: " + memoryUsedBytes + " bytes");
            System.out.println();
        }

        private double findEdgeWeight(GraphNode from, GraphNode to) {
            for (GraphNode.Edge edge : from.getEdges()) {
                if (edge.getDestination().equals(to)) {
                    return edge.getWeight();
                }
            }
            return 0.0;
        }
    }

    /**
     * True shell-based modern SSSP algorithm implementation
     */
    public static Result findShortestPath(Graph graph, GraphNode start, GraphNode end) {
        long startTime = System.nanoTime();
        Runtime runtime = Runtime.getRuntime();
        long startMemory = runtime.totalMemory() - runtime.freeMemory();

        int n = graph.getNodeCount();
        int shellCount = (int) Math.ceil(Math.sqrt(n)); // √n shells
        int nodesExplored = 0;
        int shellsProcessed = 0;

        // Initialize distances
        Map<GraphNode, Double> distances = new HashMap<>();
        Map<GraphNode, GraphNode> previousNodes = new HashMap<>();
        for (GraphNode node : graph.getAllNodes()) {
            distances.put(node, Double.POSITIVE_INFINITY);
        }
        distances.put(start, 0.0);

        // Step 1: Divide vertices into shells based on distance ranges
        List<Set<GraphNode>> shells = new ArrayList<>();
        for (int i = 0; i < shellCount; i++) {
            shells.add(new HashSet<>());
        }

        // Initial shell assignment using rough distance estimation
        Queue<GraphNode> bfsQueue = new LinkedList<>();
        Set<GraphNode> visited = new HashSet<>();
        Map<GraphNode, Integer> levels = new HashMap<>();

        bfsQueue.offer(start);
        visited.add(start);
        levels.put(start, 0);

        while (!bfsQueue.isEmpty()) {
            GraphNode current = bfsQueue.poll();
            int level = levels.get(current);
            int shellIndex = Math.min(level * shellCount / n, shellCount - 1);
            shells.get(shellIndex).add(current);

            for (GraphNode.Edge edge : current.getEdges()) {
                GraphNode neighbor = edge.getDestination();
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    levels.put(neighbor, level + 1);
                    bfsQueue.offer(neighbor);
                }
            }
        }

        // Step 2: Process each shell using modified Bellman-Ford approach
        for (int shellIndex = 0; shellIndex < shellCount; shellIndex++) {
            Set<GraphNode> currentShell = shells.get(shellIndex);
            if (currentShell.isEmpty()) continue;

            shellsProcessed++;

            // Identify frontier nodes (boundary of current shell)
            Set<GraphNode> frontier = new HashSet<>();
            for (GraphNode node : currentShell) {
                for (GraphNode.Edge edge : node.getEdges()) {
                    GraphNode neighbor = edge.getDestination();
                    // If neighbor is in a later shell, this node is on frontier
                    for (int laterShell = shellIndex + 1; laterShell < shellCount; laterShell++) {
                        if (shells.get(laterShell).contains(neighbor)) {
                            frontier.add(node);
                            break;
                        }
                    }
                }
            }

            // Apply limited-scope Bellman-Ford on current shell
            boolean improved = true;
            int iterations = 0;
            while (improved && iterations < currentShell.size()) {
                improved = false;
                iterations++;

                for (GraphNode node : currentShell) {
                    if (distances.get(node) == Double.POSITIVE_INFINITY) continue;

                    for (GraphNode.Edge edge : node.getEdges()) {
                        GraphNode neighbor = edge.getDestination();
                        double newDistance = distances.get(node) + edge.getWeight();

                        if (newDistance < distances.get(neighbor)) {
                            distances.put(neighbor, newDistance);
                            previousNodes.put(neighbor, node);
                            improved = true;
                            nodesExplored++;
                        }
                    }
                }
            }

            // Early termination if target found
            if (currentShell.contains(end) && distances.get(end) != Double.POSITIVE_INFINITY) {
                break;
            }
        }

        // Step 3: Final optimization pass
        boolean finalImprovement = true;
        while (finalImprovement) {
            finalImprovement = false;
            for (GraphNode node : graph.getAllNodes()) {
                if (distances.get(node) == Double.POSITIVE_INFINITY) continue;

                for (GraphNode.Edge edge : node.getEdges()) {
                    GraphNode neighbor = edge.getDestination();
                    double newDistance = distances.get(node) + edge.getWeight();

                    if (newDistance < distances.get(neighbor)) {
                        distances.put(neighbor, newDistance);
                        previousNodes.put(neighbor, node);
                        finalImprovement = true;
                    }
                }
            }
        }

        // Reconstruct path
        List<GraphNode> path = reconstructPath(previousNodes, start, end);
        double totalDistance = distances.get(end);

        long endTime = System.nanoTime();
        long endMemory = runtime.totalMemory() - runtime.freeMemory();
        long memoryUsed = Math.max(0, endMemory - startMemory);

        return new Result(path, totalDistance, endTime - startTime, nodesExplored,
                         memoryUsed, shellsProcessed);
    }

    private static List<GraphNode> reconstructPath(Map<GraphNode, GraphNode> previousNodes,
                                                  GraphNode start, GraphNode end) {
        List<GraphNode> path = new ArrayList<>();
        GraphNode current = end;

        if (!previousNodes.containsKey(end) && !start.equals(end)) {
            return path; // Empty path
        }

        while (current != null) {
            path.add(0, current);
            current = previousNodes.get(current);
        }

        return path;
    }
}
