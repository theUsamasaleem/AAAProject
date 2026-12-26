import java.util.*;

/**
 * Implementation of Dijkstra's shortest path algorithm
 */
public class DijkstraAlgorithm {
    
    /**
     * Result class to store algorithm performance metrics
     */
    public static class Result {
        private List<GraphNode> path;
        private double totalDistance;
        private long executionTimeNanos;
        private int nodesExplored;
        private long memoryUsedBytes;
        
        public Result(List<GraphNode> path, double totalDistance, long executionTimeNanos, 
                     int nodesExplored, long memoryUsedBytes) {
            this.path = path;
            this.totalDistance = totalDistance;
            this.executionTimeNanos = executionTimeNanos;
            this.nodesExplored = nodesExplored;
            this.memoryUsedBytes = memoryUsedBytes;
        }
        
        // Getters
        public List<GraphNode> getPath() { return path; }
        public double getTotalDistance() { return totalDistance; }
        public long getExecutionTimeNanos() { return executionTimeNanos; }
        public double getExecutionTimeMillis() { return executionTimeNanos / 1_000_000.0; }
        public int getNodesExplored() { return nodesExplored; }
        public long getMemoryUsedBytes() { return memoryUsedBytes; }
        
        public void printResult() {
            System.out.println("=== DIJKSTRA'S ALGORITHM RESULTS ===");
            System.out.println("Path found: " + (path != null && !path.isEmpty()));
            if (path != null && !path.isEmpty()) {
                System.out.print("Path: ");
                for (int i = 0; i < path.size(); i++) {
                    GraphNode current = path.get(i);
                    System.out.print(current.getName() + " [ID:" + current.getId() + "]");
                    if (i < path.size() - 1) {
                        // Find the edge weight to the next node
                        GraphNode next = path.get(i + 1);
                        double edgeWeight = findEdgeWeight(current, next);
                        System.out.printf(" --(%.2f)--> ", edgeWeight);
                    }
                }
                System.out.println();
                System.out.printf("Total Distance: %.2f%n", totalDistance);

                // Show detailed edge connections
                System.out.println("\nDetailed Path Analysis:");
                for (int i = 0; i < path.size(); i++) {
                    GraphNode current = path.get(i);
                    System.out.printf("Node %d: %s (%.2f, %.2f)",
                        current.getId(), current.getName(), current.getX(), current.getY());

                    if (i < path.size() - 1) {
                        GraphNode next = path.get(i + 1);
                        double edgeWeight = findEdgeWeight(current, next);
                        System.out.printf(" -> Edge to %s: weight %.2f", next.getName(), edgeWeight);
                    }
                    System.out.println();
                }
            }
            System.out.printf("Execution Time: %.3f ms%n", getExecutionTimeMillis());
            System.out.println("Nodes Explored: " + nodesExplored);
            System.out.println("Memory Used: " + memoryUsedBytes + " bytes");
            System.out.println();
        }

        private double findEdgeWeight(GraphNode from, GraphNode to) {
            for (GraphNode.Edge edge : from.getEdges()) {
                if (edge.getDestination().equals(to)) {
                    return edge.getWeight();
                }
            }
            return 0.0; // Should not happen in a valid path
        }
    }
    
    /**
     * Find shortest path using Dijkstra's algorithm
     */
    public static Result findShortestPath(Graph graph, GraphNode start, GraphNode end) {
        long startTime = System.nanoTime();
        Runtime runtime = Runtime.getRuntime();
        long startMemory = runtime.totalMemory() - runtime.freeMemory();
        
        // Distance map and priority queue
        Map<GraphNode, Double> distances = new HashMap<>();
        Map<GraphNode, GraphNode> previousNodes = new HashMap<>();
        PriorityQueue<NodeDistance> priorityQueue = new PriorityQueue<>();
        Set<GraphNode> visited = new HashSet<>();
        int nodesExplored = 0;
        
        // Initialize distances
        for (GraphNode node : graph.getAllNodes()) {
            distances.put(node, Double.POSITIVE_INFINITY);
        }
        distances.put(start, 0.0);
        priorityQueue.offer(new NodeDistance(start, 0.0));
        
        while (!priorityQueue.isEmpty()) {
            NodeDistance current = priorityQueue.poll();
            GraphNode currentNode = current.node;
            
            if (visited.contains(currentNode)) {
                continue;
            }
            
            visited.add(currentNode);
            nodesExplored++;
            
            // If we reached the target
            if (currentNode.equals(end)) {
                break;
            }
            
            // Check all neighbors
            for (GraphNode.Edge edge : currentNode.getEdges()) {
                GraphNode neighbor = edge.getDestination();
                double newDistance = distances.get(currentNode) + edge.getWeight();
                
                if (newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    previousNodes.put(neighbor, currentNode);
                    priorityQueue.offer(new NodeDistance(neighbor, newDistance));
                }
            }
        }
        
        // Reconstruct path
        List<GraphNode> path = reconstructPath(previousNodes, start, end);
        double totalDistance = distances.get(end);
        
        long endTime = System.nanoTime();
        long endMemory = runtime.totalMemory() - runtime.freeMemory();
        long memoryUsed = Math.max(0, endMemory - startMemory);
        
        return new Result(path, totalDistance, endTime - startTime, nodesExplored, memoryUsed);
    }
    
    /**
     * Helper method to reconstruct the shortest path
     */
    private static List<GraphNode> reconstructPath(Map<GraphNode, GraphNode> previousNodes, 
                                                  GraphNode start, GraphNode end) {
        List<GraphNode> path = new ArrayList<>();
        GraphNode current = end;
        
        // If no path exists
        if (!previousNodes.containsKey(end) && !start.equals(end)) {
            return path; // Empty path
        }
        
        // Build path backwards
        while (current != null) {
            path.add(0, current);
            current = previousNodes.get(current);
        }
        
        return path;
    }
    
    /**
     * Helper class for priority queue
     */
    private static class NodeDistance implements Comparable<NodeDistance> {
        GraphNode node;
        double distance;
        
        NodeDistance(GraphNode node, double distance) {
            this.node = node;
            this.distance = distance;
        }
        
        @Override
        public int compareTo(NodeDistance other) {
            return Double.compare(this.distance, other.distance);
        }
    }
}