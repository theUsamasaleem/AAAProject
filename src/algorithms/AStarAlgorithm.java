import java.util.*;

/**
 * Implementation of A* search algorithm - a modern heuristic pathfinding algorithm
 */
public class AStarAlgorithm {
    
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
            System.out.println("=== A* ALGORITHM RESULTS ===");
            System.out.println("Path found: " + (path != null && !path.isEmpty()));
            if (path != null && !path.isEmpty()) {
                System.out.print("Path: ");
                for (int i = 0; i < path.size(); i++) {
                    System.out.print(path.get(i).getName());
                    if (i < path.size() - 1) System.out.print(" -> ");
                }
                System.out.println();
                System.out.printf("Total Distance: %.2f%n", totalDistance);
            }
            System.out.printf("Execution Time: %.3f ms%n", getExecutionTimeMillis());
            System.out.println("Nodes Explored: " + nodesExplored);
            System.out.println("Memory Used: " + memoryUsedBytes + " bytes");
            System.out.println();
        }
    }
    
    /**
     * Find shortest path using A* algorithm
     */
    public static Result findShortestPath(Graph graph, GraphNode start, GraphNode end) {
        long startTime = System.nanoTime();
        Runtime runtime = Runtime.getRuntime();
        long startMemory = runtime.totalMemory() - runtime.freeMemory();
        
        // A* specific data structures
        Map<GraphNode, Double> gScore = new HashMap<>(); // Cost from start
        Map<GraphNode, Double> fScore = new HashMap<>(); // gScore + heuristic
        Map<GraphNode, GraphNode> previousNodes = new HashMap<>();
        PriorityQueue<AStarNode> openSet = new PriorityQueue<>();
        Set<GraphNode> closedSet = new HashSet<>();
        int nodesExplored = 0;
        
        // Initialize scores
        for (GraphNode node : graph.getAllNodes()) {
            gScore.put(node, Double.POSITIVE_INFINITY);
            fScore.put(node, Double.POSITIVE_INFINITY);
        }
        
        gScore.put(start, 0.0);
        fScore.put(start, start.getHeuristicDistance(end));
        openSet.offer(new AStarNode(start, fScore.get(start)));
        
        while (!openSet.isEmpty()) {
            AStarNode current = openSet.poll();
            GraphNode currentNode = current.node;
            
            if (closedSet.contains(currentNode)) {
                continue;
            }
            
            closedSet.add(currentNode);
            nodesExplored++;
            
            // If we reached the target
            if (currentNode.equals(end)) {
                break;
            }
            
            // Check all neighbors
            for (GraphNode.Edge edge : currentNode.getEdges()) {
                GraphNode neighbor = edge.getDestination();
                
                if (closedSet.contains(neighbor)) {
                    continue;
                }
                
                double tentativeGScore = gScore.get(currentNode) + edge.getWeight();
                
                if (tentativeGScore < gScore.get(neighbor)) {
                    previousNodes.put(neighbor, currentNode);
                    gScore.put(neighbor, tentativeGScore);
                    double heuristic = neighbor.getHeuristicDistance(end);
                    fScore.put(neighbor, tentativeGScore + heuristic);
                    
                    // Add to open set if not already there with better score
                    openSet.offer(new AStarNode(neighbor, fScore.get(neighbor)));
                }
            }
        }
        
        // Reconstruct path
        List<GraphNode> path = reconstructPath(previousNodes, start, end);
        double totalDistance = gScore.get(end);
        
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
     * Helper class for priority queue in A*
     */
    private static class AStarNode implements Comparable<AStarNode> {
        GraphNode node;
        double fScore;
        
        AStarNode(GraphNode node, double fScore) {
            this.node = node;
            this.fScore = fScore;
        }
        
        @Override
        public int compareTo(AStarNode other) {
            return Double.compare(this.fScore, other.fScore);
        }
    }
}