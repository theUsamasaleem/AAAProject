import matplotlib.pyplot as plt
import numpy as np

def create_unique_graph_visual():
    """Create a unique artistic visualization of graph data structures"""

    fig, ax = plt.subplots(figsize=(12, 8))
    ax.set_xlim(-8, 8)
    ax.set_ylim(-6, 6)
    ax.axis('off')
    ax.set_facecolor('#1a1a1a')

    # Central hub
    central = plt.Circle((0, 0), 1.2, facecolor='#2C3E50', edgecolor='#3498DB', linewidth=2)
    ax.add_patch(central)
    ax.text(0, 0, 'GRAPH\nDATA\nSTRUCTURES', ha='center', va='center',
            fontsize=10, fontweight='bold', color='white')

    # Adjacency List - Spiral
    angles = np.linspace(0, 2*np.pi, 5, endpoint=False)
    for i, angle in enumerate(angles):
        x, y = 2.5 * np.cos(angle), 2.5 * np.sin(angle)
        rect = plt.Rectangle((x-0.5, y-0.25), 1, 0.5, facecolor='#FF6B6B',
                           edgecolor='white', linewidth=1)
        ax.add_patch(rect)
        ax.text(x, y, f'Node{i}', ha='center', va='center', fontsize=8, fontweight='bold')

    ax.text(0, 3.2, 'ADJACENCY LIST', ha='center', fontsize=10, fontweight='bold', color='#FF6B6B')

    # Adjacency Matrix - Grid
    for i in range(3):
        for j in range(3):
            rect = plt.Rectangle((4 + i*0.4, 1.5 - j*0.4), 0.4, 0.4,
                               facecolor='#4ECDC4' if (i+j) % 2 else '#34495E',
                               edgecolor='white', alpha=0.8)
            ax.add_patch(rect)

    ax.text(5.2, 2.5, 'ADJACENCY MATRIX', ha='center', fontsize=10, fontweight='bold', color='#4ECDC4')

    # Edge List - Linear
    for i in range(4):
        rect = plt.Rectangle((-6, 0.5 - i*0.4), 2, 0.35, facecolor='#45B7D1')
        ax.add_patch(rect)
        ax.text(-5, 0.675 - i*0.4, f'({chr(65+i)}→{chr(66+i)})', ha='center', fontsize=7)

    ax.text(-5, 1.5, 'EDGE LIST', ha='center', fontsize=10, fontweight='bold', color='#45B7D1')

    # Graph Types - Circular
    types = ['Directed', 'Undirected', 'Weighted']
    for i, t in enumerate(types):
        angle = i * 2*np.pi/3
        x, y = -2.5 + 1.5*np.cos(angle), 2.5 + 1.5*np.sin(angle)
        circle = plt.Circle((x, y), 0.5, facecolor='#96CEB4', alpha=0.8)
        ax.add_patch(circle)
        ax.text(x, y, t, ha='center', va='center', fontsize=7, fontweight='bold')

    ax.text(-2.5, 4.2, 'GRAPH TYPES', ha='center', fontsize=10, fontweight='bold', color='#96CEB4')

    # Algorithms - Bottom
    algos = ['DFS', 'BFS', 'Dijkstra']
    for i, algo in enumerate(algos):
        rect = plt.Rectangle((1.5 + i*1.2 - 0.6, -3), 1.2, 0.4, facecolor='#FFEAA7')
        ax.add_patch(rect)
        ax.text(1.5 + i*1.2, -2.8, algo, ha='center', fontsize=8, fontweight='bold')

    ax.text(2.4, -2, 'ALGORITHMS', ha='center', fontsize=10, fontweight='bold', color='#FFEAA7')

    # Title
    ax.text(0, 5.2, 'UNIQUE GRAPH DATA STRUCTURES VISUALIZATION', ha='center',
            fontsize=14, fontweight='bold', color='white')

    plt.savefig('unique_graph_structures.png', dpi=300, bbox_inches='tight',
                facecolor='#1a1a1a')
    plt.close()

    print("Created unique graph visualization: unique_graph_structures.png")

if __name__ == "__main__":
    create_unique_graph_visual()