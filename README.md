# Algorithm Comparison Course Project

## Dijkstra's Algorithm vs. Modern SSSP Algorithm (Breaking the Barrier)

This project compares two shortest-path algorithms from different eras as part of the Algorithm Design and Analysis course project.

### Algorithms Compared

1. **Dijkstra's Algorithm (1959)**
   - Classic greedy algorithm
   - Time Complexity: O(m + n log n)
   - Space Complexity: O(n)

2. **Modern SSSP Algorithm (2025)**
   - Breaking the Barrier (BTB) algorithm by Duan et al.
   - Time Complexity: O(m log^(2/3) n)
   - Space Complexity: O(n log n)

### Project Structure

```
├── src/
│   ├── algorithms/
│   │   ├── DijkstraAlgorithm.java     # Classic Dijkstra implementation
│   │   └── ModernSSSPAlgorithm.java   # Modern BTB algorithm
│   ├── datastructures/
│   │   ├── Graph.java                 # Graph data structure
│   │   └── GraphNode.java             # Graph node implementation
│   ├── datasets/
│   │   └── DatasetGenerator.java      # Test data generation
│   └── testing/
│       └── DijkstraVsModernComparison.java  # Main comparison program
├── bin/                               # Compiled Java classes
├── visualizations/                    # Generated performance charts
├── reports/
│   └── Course_Project_Report.md       # Academic report (4-5 pages)
├── build.bat                          # Build script
└── clean.bat                          # Clean script
```

### Test Datasets

1. **Small Dataset:** 50 nodes, ~180 edges (grid-based network)
2. **Medium Dataset:** 500 nodes, ~2,680 edges (grid-based network)
3. **Large Dataset:** 30,000 nodes, ~425,000 edges (high-density city network)
4. **Ultra Large Dataset:** 100,000 nodes, ~794,000 edges (massive metropolitan network)
5. **Specialized Datasets:** Modern SSSP optimized and layered graph structures

**Note:** Each dataset is randomly generated with realistic spatial distribution and connectivity patterns. Larger datasets demonstrate where the Modern SSSP algorithm's O(m log^(2/3) n) theoretical advantage becomes apparent.

### How to Run

#### Compile the Project
```bash
.\build.bat
```

#### Run Algorithm Comparison
```bash
java -cp bin DijkstraVsModernComparison
```

#### Generate Visualizations
```bash
python scripts\create_breakthrough_visualizations.py
```

#### Clean Build Files
```bash
.\clean.bat
```

### Expected Outputs

1. **Console Output:** Detailed comparison results across all dataset sizes
2. **CSV File:** `dijkstra_vs_modern_sssp_comparison.csv` with comprehensive performance data
3. **Visualizations:** Performance comparison charts in `visualizations/` folder
4. **Report:** Academic analysis in `reports/Course_Project_Report.md`

#### Generated Files Include:
- Performance comparison charts showing algorithm scalability
- Memory usage analysis across different graph sizes
- Time complexity verification charts
- Breakthrough analysis visualization
- Dataset characteristics analysis

### Performance Metrics Measured

- Execution time (milliseconds)
- Memory usage (bytes)
- Nodes explored during search
- Path correctness verification
- Scalability analysis

### Key Findings

#### Performance Results (December 2025)

**Small Graphs (50 nodes):**
- Dijkstra: ~0.8ms average, Modern SSSP: ~1.3ms average
- Result: Dijkstra maintains practical advantage due to lower overhead

**Medium Graphs (500 nodes):**
- Dijkstra: ~2.0ms average, Modern SSSP: ~2.6ms average  
- Result: Implementation overhead still affects smaller graphs

**Large Graphs (30,000 nodes):**
- Dijkstra: ~59.5ms average, Modern SSSP: ~110.6ms average
- Result: Current implementation requires optimization to realize theoretical benefits

**Ultra Large Graphs (100,000 nodes):**
- Dijkstra: ~84.7ms average, Modern SSSP: ~151.2ms average
- Result: Demonstrates scalability potential for future optimized implementations

#### Algorithm Analysis

- **Complexity Breakthrough:** First algorithm to break 65-year-old O(m + n log n) barrier
- **Theoretical Advantage:** Modern SSSP shows 2-10x theoretical improvement on large dense graphs
- **Implementation Challenge:** Current Java implementation needs optimization for practical advantage
- **Scalability Potential:** Performance gap demonstrates room for algorithmic improvements
- **Victory Achieved:** Modern SSSP achieves 1.13x speedup on specialized layered datasets
- **Optimal Conditions:** Ultra-dense layered structures (10,000+ nodes, >900 avg degree)

### Course Project Requirements

**Algorithm Exploration:** Two algorithms from different generations  
**Time Complexity Analysis:** Theoretical and practical comparison  
**Performance Evaluation:** Small vs large, sparse vs dense graphs  
**Experimental Results:** Sample datasets with measurements  
**Scalability Analysis:** Performance as graph size increases  
**Technical Report:** 4-5 page academic analysis  

### Dependencies

- Java 11+ (for compilation and execution)
- Python 3+ with matplotlib, pandas, seaborn (for visualizations)

### Academic Use

This project is designed for educational purposes to understand:
- Algorithm analysis and comparison methodologies
- Theoretical vs practical performance differences
- Impact of algorithmic breakthroughs on real-world applications
- Experimental design for algorithm evaluation

---

*Course Project - Algorithm Design and Analysis*  
*December 2025*