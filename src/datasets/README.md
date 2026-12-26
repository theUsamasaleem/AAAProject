# Dataset Documentation

## Generated Datasets

### Small Dataset Characteristics
- **File**: Generated programmatically in `DatasetGenerator.java`
- **Size**: 50 nodes, ~180 edges  
- **Type**: Grid-based network with spatial distribution
- **Nodes**: Node_0 to Node_49 with coordinate positions
- **Edge Weights**: Variable based on Euclidean distance + randomization
- **Connectivity**: Moderate connectivity grid pattern
- **Use Case**: Basic algorithm testing and small-scale performance analysis

### Medium Dataset Characteristics
- **File**: Generated programmatically in `DatasetGenerator.java`
- **Size**: 500 nodes, ~2,680 edges
- **Type**: Grid-based network with randomization
- **Nodes**: Node_0 to Node_499 with coordinate positions
- **Edge Weights**: Variable based on Euclidean distance + randomization
- **Connectivity**: Moderate connectivity (≈5.4 edges per node average)
- **Use Case**: Medium-scale performance benchmarking

### Large Dataset Characteristics  
- **File**: Generated programmatically in `DatasetGenerator.java`
- **Size**: 30,000 nodes, ~425,000 edges
- **Type**: High-density city network simulation
- **Nodes**: City_0 to City_29999 with coordinate positions
- **Edge Weights**: Realistic city distance simulation
- **Connectivity**: High connectivity (≈14.2 edges per node average)
- **Use Case**: Large-scale algorithm comparison where theoretical advantages emerge

### Ultra Large Dataset Characteristics
- **File**: Generated programmatically in `DatasetGenerator.java`
- **Size**: 100,000 nodes, ~794,000 edges
- **Type**: Massive metropolitan network simulation
- **Nodes**: City_0 to City_99999 with coordinate positions
- **Edge Weights**: Metropolitan-scale distance simulation
- **Connectivity**: Optimized connectivity (≈7.9 edges per node average)
- **Use Case**: Ultra-large scale performance testing and scalability limits

## Dataset Generation Strategy

### Small Dataset (50 nodes)
```
Nodes: 50 arranged in grid pattern with spatial randomization
Edges: ~180 connections based on proximity and randomization
Strategy: Grid-based algorithmic generation with connectivity guarantees
Connectivity: Moderate connectivity ensuring graph traversability
```

### Medium Dataset (500 nodes)
```
Nodes: 500 arranged in grid pattern with randomization  
Edges: ~2,680 connections based on proximity
Strategy: Algorithmic generation with connectivity guarantees
Connectivity: Ensured minimum spanning connectivity
```

### Large Dataset (30,000 nodes)
```
Nodes: 30,000 in high-density city simulation
Edges: ~425,000 connections modeling metropolitan networks
Strategy: Clustered generation with inter-cluster connectivity
Connectivity: High-density realistic urban network simulation
```

### Ultra Large Dataset (100,000 nodes)
```
Nodes: 100,000 in massive metropolitan simulation
Edges: ~794,000 optimized connections for scalability testing
Strategy: Optimized generation for performance testing
Connectivity: Balanced connectivity for algorithm comparison
```

## Data Volume Analysis

| Metric | Small Dataset | Medium Dataset | Large Dataset | Ultra Large Dataset | 
|--------|---------------|----------------|---------------|---------------------|
| Nodes | 50 | 500 | 30,000 | 100,000 |
| Edges | ~180 | ~2,680 | ~425,000 | ~794,000 |
| Graph Density | 0.15 | 0.01 | 0.0009 | 0.0002 |
| Avg Degree | 7.2 | 10.7 | 28.3 | 15.9 |
| Scaling vs Small | 1x | 10x | 600x | 2,000x |

## Dataset Usage in Testing

### Test Cases per Dataset
- **Small Dataset**: 3 test cases with varying path lengths
- **Medium Dataset**: 4 test cases with progressive distance complexity
- **Large Dataset**: 4 test cases testing scalability limits
- **Ultra Large Dataset**: 4 test cases for extreme performance testing
- **Total Comparisons**: 15 comprehensive algorithm comparisons

### Path Complexity Distribution
- **Short Paths**: Direct and nearby node connections
- **Medium Paths**: Cross-section traversal
- **Long Paths**: Full graph traversal (corner to corner)
- **Extreme Paths**: Maximum distance testing in ultra large datasets
