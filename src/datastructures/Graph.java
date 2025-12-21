import java.util.*;

/**
 * Graph class that manages nodes and provides algorithms for pathfinding
 */
public class Graph {
    private Map<Integer, GraphNode> nodes;
    private int nodeCount;
    
    public Graph() {
        this.nodes = new HashMap<>();
        this.nodeCount = 0;
    }
    
    public void addNode(String name, double x, double y) {
        GraphNode node = new GraphNode(nodeCount++, name, x, y);
        nodes.put(node.getId(), node);
    }
    
    public void addEdge(int sourceId, int destId, double weight) {
        GraphNode source = nodes.get(sourceId);
        GraphNode dest = nodes.get(destId);
        if (source != null && dest != null) {
            source.addEdge(dest, weight);
        }
    }
    
    public void addBidirectionalEdge(int sourceId, int destId, double weight) {
        addEdge(sourceId, destId, weight);
        addEdge(destId, sourceId, weight);
    }
    
    public GraphNode getNode(int id) {
        return nodes.get(id);
    }
    
    public Collection<GraphNode> getAllNodes() {
        return nodes.values();
    }
    
    public int getNodeCount() {
        return nodeCount;
    }
    
    public void printGraph() {
        System.out.println("Graph with " + nodeCount + " nodes:");
        for (GraphNode node : nodes.values()) {
            System.out.print(node.toString() + " -> ");
            for (GraphNode.Edge edge : node.getEdges()) {
                System.out.print(edge.getDestination().toString() + 
                               "(w:" + String.format("%.1f", edge.getWeight()) + ") ");
            }
            System.out.println();
        }
    }
}