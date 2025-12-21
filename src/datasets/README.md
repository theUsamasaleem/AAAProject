# Dataset Documentation

## Generated Datasets

### Small Dataset Characteristics
- **File**: Generated programmatically in `DatasetGenerator.java`
- **Size**: 12 nodes, 40 edges  
- **Type**: City network simulation
- **Nodes**: CityCenter, Airport, University, Hospital, Mall, Station, Park, Port, Factory, Stadium, Library, Beach
- **Edge Weights**: 6.1 to 25.3 units (realistic city distances)
- **Connectivity**: Highly connected urban network
- **Use Case**: Algorithm correctness testing, small-scale performance analysis

### Large Dataset Characteristics  
- **File**: Generated programmatically in `DatasetGenerator.java`
- **Size**: 500 nodes, 2,612 edges
- **Type**: Grid-based network with randomization
- **Nodes**: Node_0 to Node_499 with coordinate positions
- **Edge Weights**: Variable based on Euclidean distance + randomization
- **Connectivity**: Sparse connectivity (≈5.2 edges per node average)
- **Use Case**: Scalability testing, performance benchmarking

## Dataset Generation Strategy

### Small Dataset (Realistic City Network)
```
Nodes: 12 strategic locations in a city
Edges: 40 bidirectional connections
Strategy: Manual placement with realistic distances
Connectivity: Multiple paths between all locations
```

### Large Dataset (Scalability Testing)
```
Nodes: 500 arranged in grid pattern with randomization  
Edges: 2,612 connections based on proximity
Strategy: Algorithmic generation with connectivity guarantees
Connectivity: Ensured minimum spanning connectivity
```

## Data Volume Analysis

| Metric | Small Dataset | Large Dataset | Scaling Factor |
|--------|---------------|---------------|----------------|
| Nodes | 12 | 500 | 41.7x |
| Edges | 40 | 2,612 | 65.3x |
| Graph Density | 0.61 | 0.02 | 0.03x |
| Avg Degree | 6.67 | 10.45 | 1.57x |

## Dataset Usage in Testing

### Test Cases per Dataset
- **Small Dataset**: 5 test cases with varying path lengths
- **Large Dataset**: 5 test cases with progressive distance complexity
- **Total Comparisons**: 10 comprehensive algorithm comparisons

### Path Complexity Distribution
- **Short Paths**: 1-2 hops (direct connections)
- **Medium Paths**: 3-5 hops (neighborhood traversal)  
- **Long Paths**: 6+ hops (cross-network traversal)