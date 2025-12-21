import matplotlib.pyplot as plt
import numpy as np
from matplotlib.patches import FancyBboxPatch, ConnectionPatch

def create_unique_graph_visualization():
    """Create a unique artistic visualization of graph data structures"""

    fig, ax = plt.subplots(1, 1, figsize=(14, 10))
    ax.set_xlim(-10, 10)
    ax.set_ylim(-8, 8)
    ax.axis('off')
    ax.set_facecolor('#1a1a1a')

    # Color palette
    colors = ['#FF6B6B', '#4ECDC4', '#45B7D1', '#96CEB4', '#FFEAA7', '#DDA0DD']

    # Central hub
    central = plt.Circle((0, 0), 1.5, facecolor='#2C3E50', edgecolor='#3498DB', linewidth=3)
    ax.add_patch(central)
    ax.text(0, 0, 'GRAPH\nDATA\nSTRUCTURES', ha='center', va='center',
            fontsize=12, fontweight='bold', color='white')

    # Adjacency List - Spiral representation
    angles = np.linspace(0, 2*np.pi, 6, endpoint=False)
    for i, angle in enumerate(angles):
        x, y = 3 * np.cos(angle), 3 * np.sin(angle)
        node = FancyBboxPatch((x-0.6, y-0.3), 1.2, 0.6,
                             boxstyle="round,pad=0.1", facecolor=colors[0])
        ax.add_patch(node)
        ax.text(x, y, f'Node{i}', ha='center', va='center', fontsize=9, fontweight='bold')

    ax.text(0, 3.5, 'ADJACENCY LIST', ha='center', fontsize=11, fontweight='bold', color=colors[0])

    # Adjacency Matrix - Grid
    for i in range(4):
        for j in range(4):
            rect = plt.Rectangle((5 + i*0.5, 2 - j*0.5), 0.5, 0.5,
                               facecolor=colors[1] if (i+j) % 2 else '#34495E',
                               edgecolor='white', alpha=0.8)
            ax.add_patch(rect)

    ax.text(6.5, 3.2, 'ADJACENCY MATRIX', ha='center', fontsize=11, fontweight='bold', color=colors[1])

    # Edge List - Linear
    for i in range(5):
        edge_box = FancyBboxPatch((-7, 1 - i*0.6), 2.5, 0.5,
                                 boxstyle="round,pad=0.1", facecolor=colors[2])
        ax.add_patch(edge_box)
        ax.text(-6, 1.25 - i*0.6, f'({chr(65+i)}→{chr(66+i)})', ha='center', fontsize=8)

    ax.text(-6, 2.2, 'EDGE LIST', ha='center', fontsize=11, fontweight='bold', color=colors[2])

    # Graph Types - Circular
    types = ['Directed', 'Undirected', 'Weighted', 'Unweighted']
    for i, t in enumerate(types):
        angle = i * np.pi/2
        x, y = -3 + 2*np.cos(angle), 3 + 2*np.sin(angle)
        circle = plt.Circle((x, y), 0.7, facecolor=colors[3], alpha=0.8)
        ax.add_patch(circle)
        ax.text(x, y, t, ha='center', va='center', fontsize=8, fontweight='bold')

    ax.text(-3, 5.5, 'GRAPH TYPES', ha='center', fontsize=11, fontweight='bold', color=colors[3])

    # Algorithms - Bottom
    algos = ['DFS', 'BFS', 'Dijkstra', 'A*']
    for i, algo in enumerate(algos):
        algo_box = FancyBboxPatch((2 + i*1.5 - 0.75, -4), 1.5, 0.6,
                                 boxstyle="round,pad=0.1", facecolor=colors[4])
        ax.add_patch(algo_box)
        ax.text(2 + i*1.5, -3.7, algo, ha='center', fontsize=9, fontweight='bold')

    ax.text(3.75, -2.5, 'ALGORITHMS', ha='center', fontsize=11, fontweight='bold', color=colors[4])

    # Incidence Matrix - Top right
    for i in range(3):
        for j in range(4):
            rect = plt.Rectangle((6 + j*0.4, 5 - i*0.4), 0.4, 0.4,
                               facecolor=colors[5] if np.random.random() > 0.5 else '#34495E')
            ax.add_patch(rect)

    ax.text(7.2, 6.2, 'INCIDENCE MATRIX', ha='center', fontsize=10, fontweight='bold', color=colors[5])

    # Title
    ax.text(0, 7, 'UNIQUE GRAPH DATA STRUCTURES', ha='center',
            fontsize=16, fontweight='bold', color='white')

    plt.savefig('unique_graph_structures.png', dpi=300, bbox_inches='tight',
                facecolor='#1a1a1a')
    plt.close()

    print("Created unique graph visualization: unique_graph_structures.png")

if __name__ == "__main__":
    create_unique_graph_visualization()</content>
<parameter name="filePath">c:\Users\ASHYA ENT\Desktop\AAAProject\create_unique_graph_visualization.py