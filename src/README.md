# Java Source Code Documentation

## Project Structure

```
src/
├── algorithms/          # Algorithm implementations
├── datastructures/      # Core data structures  
├── datasets/           # Dataset generation
└── testing/            # Performance testing frameworks

bin/                     # Compiled .class files (organized)
├── algorithms/          # Algorithm .class files
├── datastructures/      # Data structure .class files
├── datasets/           # Dataset .class files
└── testing/            # Testing .class files
```

## Compilation Instructions

### Compile All Files:
```bash
cd "c:\Users\ASHYA ENT\Desktop\AAAProject"
javac -d bin -cp bin src/datastructures/*.java src/algorithms/*.java src/datasets/*.java src/testing/*.java
```

### Run Main Comparison:
```bash
java -cp bin testing.ThreeWayAlgorithmComparison
```

### Clean Compiled Files:
```bash
Remove-Item -Recurse -Force bin
```

## Algorithm Implementations

### 1. Dijkstra's Algorithm (1959)
- **File**: `src/algorithms/DijkstraAlgorithm.java`
- **Complexity**: O(m + n log n)
- **Features**: Classic shortest path with priority queue
- **Best For**: Guaranteed optimal solutions, educational purposes

### 2. A* Search Algorithm (1968) 
- **File**: `src/algorithms/AStarAlgorithm.java`
- **Complexity**: O(m + n log n) worst case, much better with heuristics
- **Features**: Euclidean distance heuristic optimization
- **Best For**: Real-world applications, coordinate-based graphs

### 3. Modern SSSP Algorithm (2025)
- **File**: `src/algorithms/ModernSSSPAlgorithm.java` 
- **Complexity**: O(m log^(2/3) n) - BREAKTHROUGH!
- **Features**: Advanced data structures, reduced logarithmic factor
- **Best For**: Theoretical research, very large graphs

## Core Data Structures

### GraphNode.java
- Node representation with coordinates
- Edge list with weights
- Heuristic distance calculation for A*

### Graph.java  
- Graph management and construction
- Node and edge addition methods
- Bidirectional edge support