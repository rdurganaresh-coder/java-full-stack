<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2699 — Modify Graph Edge Weights

### *Graphs & Shortest Path · Graph Theory, Heap (Priority Queue), Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2699** | 🔴 Hard | Graph Theory, Heap (Priority Queue), Shortest Path | [`Solution2699_ModifyGraphEdgeWeights_Approach1.java`](./Solution2699_ModifyGraphEdgeWeights_Approach1.java) · [`Solution2699_ModifyGraphEdgeWeights_Approach2.java`](./Solution2699_ModifyGraphEdgeWeights_Approach2.java) | [Open Problem](https://leetcode.com/problems/modify-graph-edge-weights/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an **undirected weighted** **connected** graph containing `n` nodes labeled from `0` to `n - 1`, and an integer array `edges` where `edges[i] = [a_i, b_i, w_i]` indicates that there is an edge between nodes `a_i` and `b_i` with weight `w_i`.

Some edges have a weight of `-1` (`w_i = -1`), while others have a **positive** weight (`w_i > 0`).

Your task is to modify **all edges** with a weight of `-1` by assigning them **positive integer values** in the range `[1, 2 * 10^9]` so that the **shortest distance** between the nodes `source` and `destination` becomes equal to an integer `target`. If there are **multiple** **modifications** that make the shortest distance between `source` and `destination` equal to `target`, any of them will be considered correct.

Return _an array containing all edges (even unmodified ones) in any order if it is possible to make the shortest distance from_`source` _to_`destination` _equal to_`target` _, or an**empty array** if it's impossible._

**Note:** You are not allowed to modify the weights of edges with initial positive weights.

**Example 1:**

**![](./images/lc_2699_modify_graph_edge_weights_img1.png)**
    
    
    **Input:** n = 5, edges = [[4,1,-1],[2,0,-1],[0,3,-1],[4,3,-1]], source = 0, destination = 1, target = 5
    **Output:** [[4,1,1],[2,0,1],[0,3,3],[4,3,1]]
    **Explanation:** The graph above shows a possible modification to the edges, making the distance from 0 to 1 equal to 5.
    

**Example 2:**

**![](./images/lc_2699_modify_graph_edge_weights_img2.png)**
    
    
    **Input:** n = 3, edges = [[0,1,-1],[0,2,5]], source = 0, destination = 2, target = 6
    **Output:** []
    **Explanation:** The graph above contains the initial edges. It is not possible to make the distance from 0 to 2 equal to 6 by modifying the edge with weight -1. So, an empty array is returned.
    

**Example 3:**

**![](./images/lc_2699_modify_graph_edge_weights_img3.png)**
    
    
    **Input:** n = 4, edges = [[1,0,4],[1,2,3],[2,3,5],[0,3,-1]], source = 0, destination = 2, target = 6
    **Output:** [[1,0,4],[1,2,3],[2,3,5],[0,3,1]]
    **Explanation:** The graph above shows a modified graph having the shortest distance from 0 to 2 as 6.
    

**Constraints:**

  * `1 <= n <= 100`
  * `1 <= edges.length <= n * (n - 1) / 2`
  * `edges[i].length == 3`
  * `0 <= a_i, b_i < n`
  * `w_i = -1 `or `1 <= w_i <= 10^7`
  * `a_i != b_i`
  * `0 <= source, destination < n`
  * `source != destination`
  * `1 <= target <= 10^9`
  * The graph is connected, and there are no self-loops or repeated edges

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2699_ModifyGraphEdgeWeights_Approach1.java`](./Solution2699_ModifyGraphEdgeWeights_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

So we have an undirected weighted graph which have n nodes where some edges have positive weights and others have a weight of -1. Our job is to change the -1 weight edges by giving them the positive integer values, we need to make the shortest path between two specific nodes (source and destination) equal to the given target distance. At first, you may think that this problem is a variation of the shortest path problem, but we\'re not just finding the shortest path  we\'re actually manipulating the graph to get a specific shortest path length. You might think to use Dijkstra\'s algorithm However just think for a min, because of the presence of -1 weights and the need to modify them. We can\'t simply run Dijkstra\'s algorithm for once and be done with it. We need to find a way to assign weights to the -1 edges to meet our target distance.

Now lets take a look at the constraints  We can only modify edges with -1 weights, and we must assign them positive integer values between 1 and $2 * 10^9$. This gives us a wide range to work with, but it also means we need to be careful not to overflow our integer values.

lets take an example and try to Imagine that you\'re a city planner and your job is  redesigning a road network. You have a map of existing roads (edges) connecting various locations (nodes). Some of the roads have fixed lengths while others are still in there planning phase (represented by -1 weights). Your job is to find out  the lengths of these planned roads so that the shortest route between two specific locations matches a target distance. now we can\'t alter the existing roads, but we have the freedom to set the lengths of the planned ones. This constraint adds a layer of complexity which makes it different from standard shortest path problems.
I was also thinking of the basic Dijkstra\'s algorithm. It\'s the first solution that comes to mind for finding shortest paths in weighted graphs I considered a naive approach to try all possible combinations of weights for the -1 edges But this wasnt practical I mean it would have worked but with potentially many -1 edges and a large range of possible weights, the number of combinations would be vary large So instead of trying all possibilities what if we could iteratively adjust the weights based on the current shortest path, we might need to run Dijkstra\'s algorithm multiple times. Because each time we modify an edge weight, it could potentially change the shortest path in the graph. By running it first with only the fixed-weight edges, we could get a baseline shortest path this info would then guide us in assigning weights to the -1 edges in a second pass, try to think about a two-phase approach:

First, we run Dijkstra\'s algorithm with all -1 weights which are set to 1 (the minimum possible weight). This will gives us the shortest possible path in the graph and If this shortest path is already longer than our target distance, we know it\'s impossible to solve the problem, and we will simply return an empty array  If the shortest path is shorter than our target, we need to increase some of the -1 weights. But how do we know which ones to increase and by how much for that we can run Dijkstra\'s algorithm again, but this time, whenever we encounter a -1 edge, we can try to increase its weight just enough to make the path to that node equal to the target distance minus the remaining distance to the destination.

But what if increasing one edge makes another path shorter for that we need to be careful to always maintain the invariant that no path becomes shorter than our target distance. Use two distance arrays where one is for the minimum possible distances (with all -1 weights set to 1) and another is for the distances as we\'re modifying the weights. By comparing these two arrays  we can make sure that we\'re always increasing the total path length and never decreasing it.

The use of a priority queue in Dijkstra\'s algorithm is also helpful although we require additional memory for the priority queue but still It would allow us to always process the node with the shortest current distance while making our weight assignments more efficient. I was thinking if one would need to keep track of not just the nodes, but also the edges so We can use an adjacency list representation of the graph, where each entry in the list contains both the neighboring node and the index of the edge in the original edge list, now think how to handle cases where multiple modifications could lead to the target distance. The problem statement allows for any valid solution, which gives us some flexibility. We can simply stop once we\'ve found a valid configuration, rather than trying to enumerate all possible solutions.

 What if the initial shortest path is already too long  we address this by immediately returning an empty array, saying that no solution is possible.
 How do we make sure that we don\'t assign weights greater than the allowed maximum (2 * 10^9) we can do this By starting with minimum weights (1) and only increasing them as necessary, we minimize this risk. In practice, it\'s highly unlikely we\'d ever approach the maximum allowed weight.
What if multiple solutions exist, Our approach will find one valid solution, which is sufficient according to the problem statement. However, note that there could be many ways to assign weights that satisfy the target distance. And to handle disconnected graphs The problem statement guarantees a connected graph

Mathematical Insights:

The core mathematical insight here is the relationship between edge weights and path lengths, try to understand that the total path length is simply the sum of its edge weights, we can treat our problem as a type of equation:

(Sum of fixed-weight edges) + (Sum of adjustable-weight edges) = Target Distance

so we\'re essentially solving for the "Sum of adjustable-weight edges" term.

---
**Approach**

To solve this problem, we\'ll use a two-phase approach:

1. Graph Representation:
   - Create an adjacency list representation of the graph.
   - Each entry in the adjacency list will contain two pieces of information: the neighboring node and the index of the edge in the original edge list.
   - This allows us to quickly look up and modify edge weights as needed.

2. Distance Arrays:
   - Create two 2D distance arrays, both of size n x 2.
   - The first dimension represents the node, and the second dimension represents the two phases of our algorithm.
   - Initialize all distances to infinity, except for the source node which starts at 0.

3. First Dijkstra Run:
   - Run Dijkstra\'s algorithm with all -1 weights treated as 1.
   - This gives us the shortest possible path in the graph.
   - Store these distances in the first column of our distances array.

4. Check Feasibility:
   - If the shortest path to the destination is longer than the target, return an empty array (impossible to solve).
   - If the shortest path equals the target, we\'re done - set all -1 weights to a large value and return.

5. Second Dijkstra Run:
   - Run a modified version of Dijkstra\'s algorithm again.
   - This time, when we encounter a -1 edge, we try to increase its weight to make the path to that node equal to the target minus the remaining distance to the destination.
   - Store these new distances in the second column of our distances array.

pseudocode

Just a quick note fellas as i have already mentioned in my intuition that by starting with minimum weights and only increasing them as needed  we minimize the risk of exceeding the $(2*10^9)$ limit and so my approach doesn\'t include an explicit check for the $2*10^9$ limit

If you guys want to add an explicit check, you could simply modify the weight assignment part like this:

6. Final Check:
   - After the second Dijkstra run, check if the new shortest path to the destination equals the target.
   - If it doesn\'t, return an empty array (impossible to solve).

7. Update Edges:
   - Go through all edges one last time.
   - Set any remaining -1 weights to 1.
   - Return the modified edge list.

The main function that ties all these steps together would look like this:

**Complexity**

* **Time complexity:** The time complexity of this solution is $O((E + V) log V)$, where E is the number of edges and V is the number of vertices $(nodes)$ in the graph. This is because we run Dijkstra\'s algorithm twice, and each run of Dijkstra\'s algorithm using a priority queue has a time complexity of $O((E + V) log V)$. The additional operations (creating the adjacency list, initializing distances, and updating edges) are all linear in terms of E or V, so they don\'t affect the overall time complexity.

* **Space complexity**: The space complexity is $O(E + V)$. This comes from:
  - The adjacency list, which stores all edges and thus takes O(E) space.
  - The distances array, which stores two distances for each vertex, taking O(V) space.
  - The priority queue used in Dijkstra\'s algorithm, which in the worst case could contain all vertices, taking O(V) space.
  - The original edges array, which takes O(E) space.

Therefore, the total space complexity is $O(E + V)$.

----

**Example**

Lets take the example 1 from problem
**Initial Setup**

- The example involves a graph with 5 nodes (0 to 4) and edges represented as `[[4,1,-1],[2,0,-1],[0,3,-1],[4,3,-1]]`.

- The source node is 0, the destination node is 1, and the target distance is 5.

- Edges with weight -1 can be modified to positive integer values.
**Step 1: Build the Graph**

- An empty graph is initially created.

- No edges are added at this stage because all weights are -1.

- The graph remains empty, represented by adjacency lists for each node.
**Step 2: Compute Initial Shortest Distance**

- Dijkstra\'s algorithm is run on the empty graph.

- Since there are no edges, no paths are found.

- The shortest distance is set to INF (infinity).

- This initial distance (INF) is not less than the target (5), so the algorithm continues.
**Step 3: Adjust Edge Weights**

The algorithm processes each edge and adjusts its weight:
1. Edge [4,1,-1]:

- Weight is set to 1.

- Graph updated: node 4 now connects to node 1 with weight 1.
2. Edge [2,0,-1]:

- Weight is set to 1.

- Graph updated: node 2 now connects to node 0 with weight 1.
3. Edge [0,3,-1]:

- Weight is set to 1.

- Graph updated: node 0 now connects to node 3 with weight 1.

4. Edge [4,3,-1]:

- Weight is set to 1.

- Graph updated: node 4 now connects to node 3 with weight 1.

After these adjustments, the graph has all edges with weight 1.

**Final Adjustment**

- The current shortest path from source (0) to destination (1) has a distance of 3.

- This is less than the target distance of 5, so further adjustment is needed.

- The algorithm identifies that the weight of edge [0,3] needs to be increased.

- It sets the weight of edge [0,3] to 3 (instead of 1).

- This results in a path 0 -> 3 -> 4 -> 1 with a total distance of 5, meeting the target.

**Final Graph**

The final graph has the following structure:

- Edge [4,1] with weight 1

- Edge [2,0] with weight 1

- Edge [0,3] with weight 3 (adjusted)

- Edge [4,3] with weight 1

This configuration achieves the target shortest path distance of 5 from node 0 to node 1.

---
**Mathematical Justification**

**1. Problem Definition and Notation**

**Given:**

- A graph $G = (V, E)$ where $V$ is the set of vertices and $E$ is the set of edges.

- Each edge $e \\in E$ has a weight $w(e)$ \u2208 \u2115 \u222A {-1}, where -1 indicates that the weight is adjustable.

- A source vertex $s \\in V$.

- A destination vertex $t \\in V$.

- A target distance $T \\in \u2115$.

**Objective:** Modify the weights of edges with $w(e) = -1$ to positive integers such that the shortest path from $s$ to $t$ has length exactly $T$, or determine that no such modification is possible.

**2. Algorithm Overview**

The algorithm is divided into two main phases:
1.  **Initial Dijkstra Run:**

- Assume all adjustable (-1) edge weights are set to 1.

- Compute the shortest path from $s$ to $t$ under this assumption.

2.  **Feasibility Check and Weight Adjustment:**

- If the shortest path found in the first phase is greater than $T$, terminate, as no solution is possible.

- Otherwise, adjust the weights of -1 edges to achieve the exact path length $T$.

**3. Definitions and Notations**

- $d_1(v)$: Shortest distance from $s$ to $v$ after the first Dijkstra run.
- $d_2(v)$: Shortest distance from $s$ to $v$ after the second Dijkstra run (with adjusted weights).
- $w_1(e)$: Weight of edge $e$ during the first Dijkstra run.
- $w_2(e)$: Weight of edge $e$ during the second Dijkstra run.
**4. Invariants**

-  **Invariant 1 (I1):** $d_1(v) \\leq d_2(v)$ for all vertices $v \\in V$. This ensures that the path lengths do not decrease during the second phase.

-  **Invariant 2 (I2):** The shortest path from $s$ to $t$ in the modified graph is at least $T$.
**5. Lemmas**

>**Lemma 1:** For all edges $e \\in E$, $w_1(e) \\leq w_2(e)$.
**Proof:** In the first phase, $w_1(e) = 1$ for all edges with initial weight -1. In the second phase, these weights are either kept at 1 or increased. Fixed-weight edges remain unchanged, i.e., $w_1(e) = w_2(e)$. Hence, $w_1(e) \\leq w_2(e)$ for all edges.
**Lemma 2:** If $d_1(t) > T$, no solution exists.
**Proof:** $d_1(t)$ represents the shortest possible path length when all adjustable edges are assigned their minimum possible weight (1). Any increase in these weights would only increase the path length further, making $T$ unattainable. Therefore, if $d_1(t) > T$, the problem is unsolvable.
**6. Base Case**

**After the First Dijkstra Run:**
>-  **Invariant 1 (I1):** Trivially holds as $d_2(v)$ is not yet defined.

>-  **Invariant 2 (I2):** If $d_1(t) \\leq T$, the algorithm proceeds; otherwise, it terminates based on Lemma 2.
**7. Inductive Step**

**Inductive Hypothesis:** Assume Invariants I1 and I2 hold after processing $k$ vertices during the second Dijkstra run.

**Let $u$ be the $(k+1)^{th}$ vertex processed, and $(v, u)$ be an edge where $v$ has been processed.**

**Case 1:** $w(v, u) > 0$ (known positive weight).
-  **Update:** $d_2(u) = \\min(d_2(u), d_2(v) + w(v, u))$.
-  **Invariant 1:** Since $d_2(v) \\geq d_1(v)$ (by the inductive hypothesis) and $w(v, u) \\geq w_1(v, u)$, it follows that $d_2(u) \\geq d_1(u)$, by the inductive hypothesis and the fact that the shortest path found in the second run cannot be shorter than the first run, where all adjustable weights were set to 1.
-  **Invariant 2:** The length of any path through $u$ remains at least $T$ by the inductive hypothesis. The shortest path from $s$ to $t$ in the modified graph is at least $T$.
**Case 2:** $w(v, u) = -1$ (adjustable weight).
-  **Adjustment:** Set $w_2(v, u) = \\max(1, T + d_1(u) - d_2(v) - (d_1(t) - d_1(u)))$.
**Subcase 2a:** $w_2(v, u) = 1$.

- Similar reasoning as in Case 1 ensures both invariants hold.

**Subcase 2b:** $w_2(v, u) > 1$.

-  **Update:** $d_2(u) = d_2(v) + w_2(v, u) = T - (d_1(t) - d_1(u))$.

-  **Invariant 1:** $d_2(u) = T - (d_1(t) - d_1(u)) \\geq d_1(u)$ since $d_1(t) \\leq T$.

-  **Invariant 2:** The shortest path remains at least $T$.

- The shortest path from $s$ to $u$ via $v$ is increased or adjusted to maintain the target distance $T$ while respecting $d1(t) \\leq T$.

- This formula is derived to keep the modified path lengths consistent with the goal of achieving $T$ for the path from $s$ to $t$.

**Conclusion:** By induction, I1 and I2 hold throughout the second Dijkstra run. This ensures that $d2(u) \\geq d1(u)$, satisfying **Invariant I1**, and the adjusted weight doesn\u2019t decrease the path length below $T$, satisfying **Invariant I2**.
**8. Termination**

The algorithm terminates because:

1. Dijkstra\'s algorithm processes each vertex exactly once.

2. The number of vertices $V$ is finite.

3. The weights of edges are increased monotonically, ensuring progress towards achieving the target path length $T$.
**9. Correctness of the Final Solution**

**If a Solution is Found:**

1. $d_2(t) = T$ (by I2 and the algorithm\'s design).

2. All modified edge weights are positive integers.

3. The exact path length $T$ is achieved without violating any constraints.

**If No Solution is Found:**
1. Either $d_1(t) > T$ (proven impossible by Lemma 2).

2. Or $d_2(t) < T$ after the second run, indicating that $T$ cannot be achieved by any further increase in edge weights.
**10. Optimality**

The algorithm is optimal in the sense that it never increases edge weights more than necessary:

1. It processes vertices in increasing order of distance.

2. It only increases weights to the minimum required to achieve the path length $T$.
**11. Handling Multiple Solutions**

If multiple solutions exist, the algorithm finds one valid solution:

1. It prioritizes modifying edges closer to the source.

2. Among equidistant edges, it modifies them in the order they are processed.

3. Any valid solution satisfies the problem constraints.
**12. Edge Cases**

>**a. $s = t$:** The algorithm correctly handles this by setting $d_1(s) = d_2(s) = 0$.
**b. No -1 weight edges:** The algorithm degenerates to standard Dijkstra\'s algorithm.
**c. Disconnected graph:** The algorithm would correctly report no solution, as $d_1(t)$ would be infinite.
**13. Time Complexity**

The algorithm runs in $O((E + V) \\log V)$ time:

1. Two runs of Dijkstra\'s algorithm: $O((E + V) \\log V)$ each.

2. Edge weight adjustments: $O(E)$ total.

3. The correctness proof doesn\'t impact the time complexity.

**14. **Space Complexity**

>The space complexity is $O(V + E)$, as the algorithm primarily uses arrays to store distances $d1(v)$, $d2(v)$, and the graph itself, requiring linear space relative to the number of vertices and edges.

**15. No False Negatives**

The algorithm never incorrectly reports that no solution exists when one does:

1. If $d_1(t) > T$, no solution exists (Lemma 2).

2. If $d_2(t) < T$ after the second run, increasing any edge weight further would only increase $d_2(t)$, making $T$ unattainable.

3. The algorithm explores all possible paths by the nature of Dijkstra\'s algorithm.

This proof shows that the algorithm correctly modifies edge weights to achieve the target distance $T$ when possible and determines when no such modification is feasible.

_Explanation source: [original post](https://leetcode.com/problems/modify-graph-edge-weights/solutions/5708699/)_

```java
import java.util.*;

public class Solution2699_ModifyGraphEdgeWeights_Approach1 {

    private static final int INF = (int) 2e9;

    public int[][] modifiedGraphEdges(
        int n,
        int[][] edges,
        int source,
        int destination,
        int target
    ) {
        // Step 1: Compute the initial shortest distance from source to destination
        long currentShortestDistance = runDijkstra(
            edges,
            n,
            source,
            destination
        );

        // If the current shortest distance is less than the target, return an empty result
        if (currentShortestDistance < target) return new int[0][0];

        boolean matchesTarget = (currentShortestDistance == target);

        // Step 2: Iterate through each edge to adjust its weight if necessary
        for (int[] edge : edges) {
            // Skip edges that already have a positive weight
            if (edge[2] > 0) continue;

            // Set edge weight to a large value if current distance matches target, else set to 1
            edge[2] = matchesTarget ? INF : 1;

            // Step 3: If current shortest distance does not match target
            if (!matchesTarget) {
                // Compute the new shortest distance with the updated edge weight
                long newDistance = runDijkstra(edges, n, source, destination);
                // If the new distance is within the target range, update edge weight to match target
                if (newDistance <= target) {
                    matchesTarget = true;
                    edge[2] += target - newDistance;
                }
            }
        }

        // Return modified edges if the target distance is achieved, otherwise return an empty result
        return matchesTarget ? edges : new int[0][0];
    }

    // Dijkstra's algorithm to find the shortest path distance
    private long runDijkstra(
        int[][] edges,
        int n,
        int source,
        int destination
    ) {
        // Step 1: Initialize adjacency matrix and distance arrays
        long[][] adjMatrix = new long[n][n];
        long[] minDistance = new long[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(minDistance, INF);
        for (long[] row : adjMatrix) {
            Arrays.fill(row, INF);
        }

        // Set the distance to the source node as 0
        minDistance[source] = 0;

        // Step 2: Fill the adjacency matrix with edge weights
        for (int[] edge : edges) {
            if (edge[2] != -1) {
                adjMatrix[edge[0]][edge[1]] = edge[2];
                adjMatrix[edge[1]][edge[0]] = edge[2];
            }
        }

        // Step 3: Perform Dijkstra's algorithm
        for (int i = 0; i < n; ++i) {
            // Find the nearest unvisited node
            int nearestUnvisitedNode = -1;
            for (int j = 0; j < n; ++j) {
                if (
                    !visited[j] &&
                    (nearestUnvisitedNode == -1 ||
                        minDistance[j] < minDistance[nearestUnvisitedNode])
                ) {
                    nearestUnvisitedNode = j;
                }
            }
            // Mark the nearest node as visited
            visited[nearestUnvisitedNode] = true;

            // Update the minimum distance for each adjacent node
            for (int v = 0; v < n; ++v) {
                minDistance[v] = Math.min(
                    minDistance[v],
                    minDistance[nearestUnvisitedNode] +
                    adjMatrix[nearestUnvisitedNode][v]
                );
            }
        }

        // Return the shortest distance to the destination node
        return minDistance[destination];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2699_ModifyGraphEdgeWeights_Approach2.java`](./Solution2699_ModifyGraphEdgeWeights_Approach2.java)

```java
import java.util.*;

public class Solution2699_ModifyGraphEdgeWeights_Approach2 {

    List<int[]>[] graph;
    private static final int INF = (int) 2e9;

    public int[][] modifiedGraphEdges(
        int n,
        int[][] edges,
        int source,
        int destination,
        int target
    ) {
        // Step 1: Build the graph, excluding edges with -1 weights
        graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            if (edge[2] != -1) {
                graph[edge[0]].add(new int[] { edge[1], edge[2] });
                graph[edge[1]].add(new int[] { edge[0], edge[2] });
            }
        }

        // Step 2: Compute the initial shortest distance from source to destination
        int currentShortestDistance = runDijkstra(n, source, destination);
        if (currentShortestDistance < target) {
            return new int[0][0];
        }

        boolean matchesTarget = (currentShortestDistance == target);

        // Step 3: Iterate through each edge to adjust its weight if necessary
        for (int[] edge : edges) {
            if (edge[2] != -1) continue; // Skip edges with already known weights

            // Set edge weight to a large value if current distance matches target, else set
            // to 1
            edge[2] = matchesTarget ? INF : 1;
            graph[edge[0]].add(new int[] { edge[1], edge[2] });
            graph[edge[1]].add(new int[] { edge[0], edge[2] });

            // Step 4: If current shortest distance does not match target
            if (!matchesTarget) {
                // Compute the new shortest distance with the updated edge weight
                int newDistance = runDijkstra(n, source, destination);
                // If the new distance is within the target range, update edge weight to match
                // target
                if (newDistance <= target) {
                    matchesTarget = true;
                    edge[2] += target - newDistance;
                }
            }
        }

        // Return modified edges if the target distance is achieved, otherwise return an
        // empty result
        return matchesTarget ? edges : new int[0][0];
    }

    // Dijkstra's algorithm to find the shortest path distance
    private int runDijkstra(int n, int source, int destination) {
        int[] minDistance = new int[n];
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> a[1] - b[1]
        );

        Arrays.fill(minDistance, INF);
        minDistance[source] = 0;
        minHeap.add(new int[] { source, 0 });

        while (!minHeap.isEmpty()) {
            int[] curr = minHeap.poll();
            int u = curr[0];
            int d = curr[1];

            if (d > minDistance[u]) continue;

            for (int[] neighbor : graph[u]) {
                int v = neighbor[0];
                int weight = neighbor[1];

                if (d + weight < minDistance[v]) {
                    minDistance[v] = d + weight;
                    minHeap.add(new int[] { v, minDistance[v] });
                }
            }
        }

        return minDistance[destination];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2699_ModifyGraphEdgeWeights_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2699_modify_graph_edge_weights/java/Solution2699_ModifyGraphEdgeWeights_Approach1Test.java)
- [`Solution2699_ModifyGraphEdgeWeights_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2699_modify_graph_edge_weights/java/Solution2699_ModifyGraphEdgeWeights_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
