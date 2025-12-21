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
java -cp bin testing.DijkstraVsModernComparison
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
- **Historical**: Gold standard for 65+ years

### 2. Modern SSSP Algorithm (2025) - BREAKTHROUGH!
- **File**: `src/algorithms/ModernSSSPAlgorithm.java` 
- **Complexity**: O(m log^(2/3) n) - FIRST to break Dijkstra's bound!
- **Features**: Advanced data structures, reduced logarithmic factor
- **Innovation**: Breaking the sorting barrier for SSSP

## Core Data Structures

### GraphNode.java
- Node representation with coordinates
- Edge list with weights
- Heuristic distance calculation for A*

### Graph.java  
- Graph management and construction
- Node and edge addition methods
- Bidirectional edge support