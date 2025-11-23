import matplotlib.pyplot as plt
import numpy as np
from matplotlib.patches import Circle
import matplotlib.patches as patches

# Create figure with subplots
fig, (ax1, ax2) = plt.subplots(1, 2, figsize=(15, 7))

# Example 1: No collision case
ax1.set_title('Case 1: No Self-Collision', fontsize=14, fontweight='bold')
ax1.set_xlim(0, 10)
ax1.set_ylim(0, 10)
ax1.grid(True, alpha=0.3)

# Define pivot points for no collision case
points1 = [(2, 2), (8, 2), (8, 8), (2, 8)]
n1 = len(points1)

# Draw segments and points
for i in range(n1):
    p1 = points1[i]
    p2 = points1[(i + 1) % n1]
    
    # Draw segment
    ax1.plot([p1[0], p2[0]], [p1[1], p2[1]], 'b-', linewidth=3, alpha=0.7)
    
    # Draw pivot points
    ax1.plot(p1[0], p1[1], 'ro', markersize=8)
    ax1.annotate(f'P{i+1}', (p1[0], p1[1]), xytext=(5, 5), 
                textcoords='offset points', fontsize=12, fontweight='bold')

# Add arrows to show direction
for i in range(n1):
    p1 = points1[i]
    p2 = points1[(i + 1) % n1]
    mid_x, mid_y = (p1[0] + p2[0])/2, (p1[1] + p2[1])/2
    dx, dy = p2[0] - p1[0], p2[1] - p1[1]
    length = np.sqrt(dx**2 + dy**2)
    dx, dy = dx/length * 0.3, dy/length * 0.3
    ax1.arrow(mid_x - dx/2, mid_y - dy/2, dx, dy, 
              head_width=0.2, head_length=0.15, fc='green', ec='green')

ax1.text(5, 0.5, 'All segments are non-adjacent\nNo intersections detected', 
         ha='center', fontsize=10, bbox=dict(boxstyle="round,pad=0.3", facecolor="lightgreen"))

# Example 2: Collision case
ax2.set_title('Case 2: Self-Collision Detected', fontsize=14, fontweight='bold')
ax2.set_xlim(0, 10)
ax2.set_ylim(0, 10)
ax2.grid(True, alpha=0.3)

# Define pivot points for collision case (figure-8 like path)
points2 = [(2, 2), (8, 8), (2, 8), (8, 2)]
n2 = len(points2)

# Draw segments and points
collision_segments = []
for i in range(n2):
    p1 = points2[i]
    p2 = points2[(i + 1) % n2]
    
    # Draw segment
    color = 'red' if i in [0, 2] else 'blue'  # Highlight colliding segments
    ax2.plot([p1[0], p2[0]], [p1[1], p2[1]], color=color, linewidth=3, alpha=0.7)
    
    # Draw pivot points
    ax2.plot(p1[0], p1[1], 'ro', markersize=8)
    ax2.annotate(f'P{i+1}', (p1[0], p1[1]), xytext=(5, 5), 
                textcoords='offset points', fontsize=12, fontweight='bold')

# Mark intersection point
intersection_x, intersection_y = 5, 5
ax2.plot(intersection_x, intersection_y, 'X', color='red', markersize=15, markeredgewidth=3)
ax2.annotate('Collision Point', (intersection_x, intersection_y), 
            xytext=(20, 20), textcoords='offset points', 
            fontsize=10, fontweight='bold', color='red',
            arrowprops=dict(arrowstyle='->', color='red'))

ax2.text(5, 0.5, 'Segments P1→P2 and P3→P4 intersect\n(Non-adjacent segments)', 
         ha='center', fontsize=10, bbox=dict(boxstyle="round,pad=0.3", facecolor="lightcoral"))

plt.tight_layout()
plt.show()

# Algorithm Pseudocode
print("="*80)
print("COLLISION DETECTION ALGORITHM")
print("="*80)

algorithm_text = """
ALGORITHM: Detect Self-Collision in Robotic Arm Path

INPUT: Array of n pivot points P = [P1, P2, ..., Pn]
OUTPUT: Boolean indicating collision + collision details

PSEUDOCODE:

function detectCollision(points[]):
    n = length(points)
    
    // Check all pairs of non-adjacent segments
    for i = 0 to n-1:
        for j = i+2 to n-1:
            // Skip if segments are adjacent
            if (j == i+1) or (i == 0 and j == n-1):
                continue
            
            // Get segment endpoints
            seg1_start = points[i]
            seg1_end = points[(i+1) % n]
            seg2_start = points[j]
            seg2_end = points[(j+1) % n]
            
            // Check if segments intersect
            if lineSegmentsIntersect(seg1_start, seg1_end, seg2_start, seg2_end):
                return TRUE, (i, j)  // Collision found
    
    return FALSE, null  // No collision

function lineSegmentsIntersect(p1, q1, p2, q2):
    // Use orientation method or parametric line intersection
    // Returns true if line segments intersect
    
    d1 = orientation(p2, q2, p1)
    d2 = orientation(p2, q2, q1)
    d3 = orientation(p1, q1, p2)
    d4 = orientation(p1, q1, q2)
    
    // General case
    if ((d1 > 0 and d2 < 0) or (d1 < 0 and d2 > 0)) and 
       ((d3 > 0 and d4 < 0) or (d3 < 0 and d4 > 0)):
        return TRUE
    
    // Special cases for collinear points (omitted for brevity)
    return FALSE

function orientation(p, q, r):
    // Returns orientation of ordered triplet (p, q, r)
    // 0 -> Collinear, 1 -> Clockwise, 2 -> Counterclockwise
    val = (q.y - p.y) * (r.x - q.x) - (q.x - p.x) * (r.y - q.y)
    if val == 0: return 0
    return 1 if val > 0 else 2
"""

print(algorithm_text)
print("\n" + "="*80)
print("TIME COMPLEXITY ANALYSIS")
print("="*80)

complexity_analysis = """
TIME COMPLEXITY: O(n²)

ANALYSIS:
- Outer loop runs n times (for each segment)
- Inner loop runs up to (n-3) times on average
- Each intersection test takes O(1) time
- Total: n × (n-3) × O(1) = O(n²)

SPACE COMPLEXITY: O(1)
- Only using constant extra space for variables
- Input array is given, no additional data structures needed

OPTIMIZATION POSSIBILITIES:
1. Sweep Line Algorithm: O(n log n) for simple polygons
2. Spatial Partitioning: Average case improvement for sparse collisions  
3. Early Termination: Stop at first collision if only detection needed

PRACTICAL CONSIDERATIONS:
- For small n (< 100): O(n²) is acceptable
- For large n: Consider sweep line or spatial data structures
- Real-time systems: May need approximation algorithms
"""

print(complexity_analysis)