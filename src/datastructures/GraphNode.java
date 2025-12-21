import java.util.*;

/**
 * Represents a node in the graph with its connections and coordinates for A* heuristic
 */
public class GraphNode {
    private int id;
    private String name;
    private double x, y; // Coordinates for A* heuristic calculation
    private List<Edge> edges;
    
    public GraphNode(int id, String name, double x, double y) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
        this.edges = new ArrayList<>();
    }
    
    public void addEdge(GraphNode destination, double weight) {
        edges.add(new Edge(destination, weight));
    }
    
    public double getHeuristicDistance(GraphNode target) {
        // Euclidean distance for A* heuristic
        return Math.sqrt(Math.pow(x - target.x, 2) + Math.pow(y - target.y, 2));
    }
    
    // Getters and setters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getX() { return x; }
    public double getY() { return y; }
    public List<Edge> getEdges() { return edges; }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        GraphNode node = (GraphNode) obj;
        return id == node.id;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Node(" + id + ":" + name + ")";
    }
    
    /**
     * Inner class representing an edge to another node
     */
    public static class Edge {
        private GraphNode destination;
        private double weight;
        
        public Edge(GraphNode destination, double weight) {
            this.destination = destination;
            this.weight = weight;
        }
        
        public GraphNode getDestination() { return destination; }
        public double getWeight() { return weight; }
    }
}