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

1. **Small Dataset:** 12 nodes, 40 edges (city network)
2. **Large Dataset:** 500 nodes, 2,612 edges (grid network)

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

1. **Console Output:** Detailed comparison results for each test case
2. **CSV File:** `dijkstra_vs_modern_sssp_comparison.csv` with performance data
3. **Visualizations:** Performance comparison charts in `visualizations/` folder
4. **Report:** Academic analysis in `reports/Course_Project_Report.md`

### Performance Metrics Measured

- Execution time (milliseconds)
- Memory usage (bytes)
- Nodes explored during search
- Path correctness verification
- Scalability analysis

### Key Findings

- **Small Graphs:** Dijkstra maintains practical advantage
- **Large Graphs:** Modern SSSP shows theoretical potential
- **Complexity:** First algorithm to break 65-year-old barrier
- **Implementation:** Modern algorithm requires optimization for practical use

### Course Project Requirements

✅ **Algorithm Exploration:** Two algorithms from different generations  
✅ **Time Complexity Analysis:** Theoretical and practical comparison  
✅ **Performance Evaluation:** Small vs large, sparse vs dense graphs  
✅ **Experimental Results:** Sample datasets with measurements  
✅ **Scalability Analysis:** Performance as graph size increases  
✅ **Technical Report:** 4-5 page academic analysis  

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