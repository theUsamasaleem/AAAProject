#!/usr/bin/env python3
"""
Create accurate visualization based on the True Modern SSSP (Duan Algorithm) results
Shows Dijkstra vs shell-based implementation with correct labeling
"""

import pandas as pd
import matplotlib.pyplot as plt
import numpy as np
import seaborn as sns

# Set professional style
plt.style.use('default')
sns.set_palette("husl")

def create_duan_algorithm_analysis():
    """Create comprehensive analysis of Duan algorithm vs Dijkstra"""

    # Load actual results
    try:
        df = pd.read_csv('dijkstra_vs_modern_sssp_comparison.csv')
    except FileNotFoundError:
        print("CSV file not found. Please run the comparison first.")
        return

    # Create comprehensive figure
    fig, ((ax1, ax2), (ax3, ax4)) = plt.subplots(2, 2, figsize=(16, 12))
    fig.suptitle('Duan Shell-Based Algorithm vs Dijkstra: Complete Performance Analysis',
                 fontsize=16, fontweight='bold')

    # Colors
    dijkstra_color = '#1f77b4'  # Blue
    duan_color = '#ff7f0e'      # Orange
    theory_color = '#2ca02c'    # Green

    # 1. Performance Comparison with Reality Check
    ax1.loglog(df['Nodes'], df['DijkstraTimeMs'], 'o-', color=dijkstra_color,
               linewidth=3, markersize=8, label='Dijkstra (1959) - Practical')
    ax1.loglog(df['Nodes'], df['ModernTimeMs'], 's-', color=duan_color,
               linewidth=3, markersize=8, label='Duan Shell-Based (2025) - Practical')

    # Theoretical complexity lines
    nodes_theory = np.logspace(1.7, 5, 100)
    m_theory = 10 * nodes_theory  # Assume average degree of 10
    dijkstra_theory = (m_theory + nodes_theory * np.log(nodes_theory)) / 100000
    duan_theory = (m_theory * np.power(np.log(nodes_theory), 2/3)) / 100000

    ax1.plot(nodes_theory, dijkstra_theory, '--', color=dijkstra_color, alpha=0.6,
             linewidth=2, label='Dijkstra Theoretical O(m + n log n)')
    ax1.plot(nodes_theory, duan_theory, '--', color=theory_color, alpha=0.8,
             linewidth=2, label='Duan Theoretical O(m log^(2/3) n)')

    ax1.set_xlabel('Number of Nodes', fontsize=12)
    ax1.set_ylabel('Execution Time (ms)', fontsize=12)
    ax1.set_title('A) Performance Reality: Dijkstra Still Wins', fontsize=14, fontweight='bold')
    ax1.legend(fontsize=10)
    ax1.grid(True, alpha=0.3)

    # Add annotations showing performance gaps
    for i, (nodes, dijkstra_time, duan_time) in enumerate(zip(df['Nodes'].iloc[::3],
                                                              df['DijkstraTimeMs'].iloc[::3],
                                                              df['ModernTimeMs'].iloc[::3])):
        ratio = duan_time / dijkstra_time
        ax1.annotate(f'{ratio:.1f}x\nslower',
                    xy=(nodes, duan_time),
                    xytext=(nodes * 2, duan_time * 0.6),
                    arrowprops=dict(arrowstyle='->', color='red', alpha=0.7),
                    fontsize=9, color='red', ha='center')

    # 2. Shell Processing Overhead Analysis
    ax2.loglog(df['Nodes'], df['ShellsProcessed'], 'o-', color=duan_color,
               linewidth=3, markersize=8, label='Actual Shells Processed')

    # Theoretical √n line
    sqrt_n = np.sqrt(df['Nodes'])
    ax2.loglog(df['Nodes'], sqrt_n, '--', color=theory_color, alpha=0.8,
               linewidth=2, label='√n Theoretical')

    ax2.set_xlabel('Number of Nodes', fontsize=12)
    ax2.set_ylabel('Shells Processed', fontsize=12)
    ax2.set_title('B) Shell Partitioning Complexity', fontsize=14, fontweight='bold')
    ax2.legend(fontsize=10)
    ax2.grid(True, alpha=0.3)

    # 3. Performance Advantage Analysis
    performance_ratio = df['ModernTimeMs'] / df['DijkstraTimeMs']

    # Group by dataset type
    dataset_types = df['Dataset'].unique()
    dataset_avg_ratio = []
    dataset_nodes = []

    for dataset in dataset_types:
        dataset_data = df[df['Dataset'] == dataset]
        avg_ratio = dataset_data['ModernTimeMs'].mean() / dataset_data['DijkstraTimeMs'].mean()
        avg_nodes = dataset_data['Nodes'].iloc[0]
        dataset_avg_ratio.append(avg_ratio)
        dataset_nodes.append(avg_nodes)

    bars = ax3.bar(range(len(dataset_types)), dataset_avg_ratio,
                   color=[duan_color if ratio > 1 else dijkstra_color for ratio in dataset_avg_ratio],
                   alpha=0.7, edgecolor='black')

    ax3.axhline(y=1, color='gray', linestyle='--', alpha=0.7, label='Equal Performance')
    ax3.set_xlabel('Dataset Size', fontsize=12)
    ax3.set_ylabel('Performance Ratio (Duan/Dijkstra)', fontsize=12)
    ax3.set_title('C) Dijkstra Advantage Across All Scales', fontsize=14, fontweight='bold')
    ax3.set_xticks(range(len(dataset_types)))
    ax3.set_xticklabels([f'{dataset}\\n({nodes:,} nodes)'
                        for dataset, nodes in zip(dataset_types, dataset_nodes)],
                       fontsize=9)
    ax3.legend(fontsize=10)
    ax3.grid(True, alpha=0.3)

    # Add value labels on bars
    for i, (bar, ratio) in enumerate(zip(bars, dataset_avg_ratio)):
        height = bar.get_height()
        ax3.annotate(f'{ratio:.1f}x',
                    xy=(bar.get_x() + bar.get_width() / 2, height),
                    xytext=(0, 3),  # 3 points vertical offset
                    textcoords="offset points",
                    ha='center', va='bottom', fontweight='bold',
                    color='red' if ratio > 1 else 'green')

    # 4. Algorithm Structure and Explanation
    ax4.text(0.02, 0.98, 'WHY DIJKSTRA STILL WINS:', fontsize=14, fontweight='bold',
             transform=ax4.transAxes, verticalalignment='top', color='darkred')

    explanations = [
        '1. Shell Partitioning Overhead:',
        '   • √n shells require complex management',
        '   • Non-sequential memory access patterns',
        '   • Cache performance degradation',
        '',
        '2. Implementation Complexity:',
        '   • Bellman-Ford iterations on frontiers',
        '   • Dynamic programming merge operations',
        '   • Higher constant factors than theory predicts',
        '',
        '3. Graph Structure Dependency:',
        '   • Random spatial graphs favor greedy expansion',
        '   • Duan algorithm needs specific topologies',
        '   • Real networks don\\'t match assumptions',
        '',
        '4. Classic Algorithm Advantages:',
        '   • 65+ years of optimization',
        '   • Simple, cache-friendly operations',
        '   • Proven practical efficiency'
    ]

    y_pos = 0.85
    for line in explanations:
        if line.startswith(('1.', '2.', '3.', '4.')):
            ax4.text(0.02, y_pos, line, transform=ax4.transAxes, fontweight='bold', fontsize=11)
        else:
            ax4.text(0.02, y_pos, line, transform=ax4.transAxes, fontsize=10)
        y_pos -= 0.05

    ax4.set_xlim(0, 1)
    ax4.set_ylim(0, 1)
    ax4.set_title('D) Analysis: Theory vs Practice Gap', fontsize=14, fontweight='bold')
    ax4.axis('off')

    plt.tight_layout()
    plt.savefig('visualizations/duan_algorithm_reality_check.png', dpi=300, bbox_inches='tight')
    plt.show()
    print("Generated: visualizations/duan_algorithm_reality_check.png")

def create_focused_performance_chart():
    """Create a focused performance comparison chart"""

    try:
        df = pd.read_csv('dijkstra_vs_modern_sssp_comparison.csv')
    except FileNotFoundError:
        print("CSV file not found.")
        return

    plt.figure(figsize=(14, 8))

    # Main performance comparison
    plt.loglog(df['Nodes'], df['DijkstraTimeMs'], 'o-', color='#1f77b4',
               linewidth=4, markersize=12, label='Dijkstra (1959) - The Winner', zorder=3)
    plt.loglog(df['Nodes'], df['ModernTimeMs'], 's-', color='#ff7f0e',
               linewidth=4, markersize=12, label='Duan Shell-Based (2025) - Implementation', zorder=3)

    # Fill area showing Dijkstra advantage
    plt.fill_between(df['Nodes'], df['DijkstraTimeMs'], df['ModernTimeMs'],
                     alpha=0.2, color='blue', label='Dijkstra Performance Advantage')

    # Theoretical crossover point
    nodes_theory = np.logspace(1.5, 6, 100)
    m_theory = 15 * nodes_theory
    dijkstra_theory = (m_theory + nodes_theory * np.log(nodes_theory)) / 50000
    duan_theory = (m_theory * np.power(np.log(nodes_theory), 2/3)) / 50000

    plt.plot(nodes_theory, duan_theory, '--', color='#2ca02c', alpha=0.8,
             linewidth=3, label='Duan Theoretical Advantage O(m log^(2/3) n)')

    # Find theoretical crossover
    crossover_idx = np.where(duan_theory < dijkstra_theory)[0]
    if len(crossover_idx) > 0:
        crossover_n = nodes_theory[crossover_idx[0]]
        plt.axvline(x=crossover_n, color='purple', linestyle=':', alpha=0.7, linewidth=2)
        plt.text(crossover_n * 0.7, plt.ylim()[1] * 0.5,
                f'Theoretical\\nCrossover\\n~{crossover_n:,.0f} nodes',
                fontsize=11, color='purple', ha='center',
                bbox=dict(boxstyle="round,pad=0.3", facecolor='lavender', alpha=0.8))

    plt.xlabel('Number of Nodes (log scale)', fontsize=14)
    plt.ylabel('Execution Time (ms, log scale)', fontsize=14)
    plt.title('Duan Algorithm vs Dijkstra: The Reality of Algorithmic Breakthroughs',
              fontsize=16, fontweight='bold')
    plt.legend(fontsize=12)
    plt.grid(True, alpha=0.3)

    # Add summary statistics
    avg_ratio = (df['ModernTimeMs'] / df['DijkstraTimeMs']).mean()
    dijkstra_wins = sum(df['ModernTimeMs'] > df['DijkstraTimeMs'])
    total_tests = len(df)

    summary_text = f'Results Summary:\\n• Dijkstra wins {dijkstra_wins}/{total_tests} tests ({dijkstra_wins/total_tests*100:.0f}%)\\n• Average performance: {avg_ratio:.1f}x slower for Duan\\n• Shell-based complexity creates overhead'
    plt.text(0.02, 0.98, summary_text, transform=plt.gca().transAxes,
             fontsize=12, verticalalignment='top',
             bbox=dict(boxstyle="round,pad=0.5", facecolor='lightyellow', alpha=0.9))

    plt.savefig('visualizations/duan_vs_dijkstra_final_analysis.png', dpi=300, bbox_inches='tight')
    plt.show()
    print("Generated: visualizations/duan_vs_dijkstra_final_analysis.png")

if __name__ == "__main__":
    print("Creating Duan Algorithm Analysis Visualizations...")
    print("=" * 60)

    create_duan_algorithm_analysis()
    create_focused_performance_chart()

    print("=" * 60)
    print("Visualizations complete!")
    print("\\nFiles created:")
    print("  - visualizations/duan_algorithm_reality_check.png")
    print("  - visualizations/duan_vs_dijkstra_final_analysis.png")
