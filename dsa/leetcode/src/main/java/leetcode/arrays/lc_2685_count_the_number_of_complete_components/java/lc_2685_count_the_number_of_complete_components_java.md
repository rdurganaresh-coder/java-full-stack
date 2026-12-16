<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2685 — Count the Number of Complete Components

### *Arrays, Hashing & Greedy · Depth-First Search, Breadth-First Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2685** | 🟡 Medium | Depth-First Search, Breadth-First Search, Union-Find, Graph Theory | [`Solution2685_CountTheNumberOfCompleteComponents_Approach1.java`](./Solution2685_CountTheNumberOfCompleteComponents_Approach1.java) · [`Solution2685_CountTheNumberOfCompleteComponents_Approach2.java`](./Solution2685_CountTheNumberOfCompleteComponents_Approach2.java) · [`Solution2685_CountTheNumberOfCompleteComponents_Approach3.java`](./Solution2685_CountTheNumberOfCompleteComponents_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-complete-components/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`. There is an **undirected** graph with `n` vertices, numbered from `0` to `n - 1`. You are given a 2D integer array `edges` where `edges[i] = [a_i, b_i]` denotes that there exists an **undirected** edge connecting vertices `a_i` and `b_i`.

Return _the number of**complete connected components** of the graph_.

A **connected component** is a subgraph of a graph in which there exists a path between any two vertices, and no vertex of the subgraph shares an edge with a vertex outside of the subgraph.

A connected component is said to be **complete** if there exists an edge between every pair of its vertices.

**Example 1:**

**![](./images/lc_2685_count_the_number_of_complete_components_img1.png)**
    
    
    **Input:** n = 6, edges = [[0,1],[0,2],[1,2],[3,4]]
    **Output:** 3
    **Explanation:** From the picture above, one can see that all of the components of this graph are complete.
    

**Example 2:**

**![](./images/lc_2685_count_the_number_of_complete_components_img2.png)**
    
    
    **Input:** n = 6, edges = [[0,1],[0,2],[1,2],[3,4],[3,5]]
    **Output:** 1
    **Explanation:** The component containing vertices 0, 1, and 2 is complete since there is an edge between every pair of two vertices. On the other hand, the component containing vertices 3, 4, and 5 is not complete since there is no edge between vertices 4 and 5. Thus, the number of complete components in this graph is 1.
    

**Constraints:**

  * `1 <= n <= 50`
  * `0 <= edges.length <= n * (n - 1) / 2`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`
  * There are no repeated edges.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2685_CountTheNumberOfCompleteComponents_Approach1.java`](./Solution2685_CountTheNumberOfCompleteComponents_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Depth-First Search**

A connected component is $complete$ if every $vertex$ is connected to every other $vertex$.

<div align=center>

</div>

$Depth-First~Search$  checks all vertices belonging to the $same$ connected component, making it easy to inspect one component at a time.

---
**Complete Component Check**

A complete $graph$ contains an edge $(E)$ between every $pair$ of vertices $(V)$.

The $total~number$ of distinct pairs that can be formed from $V$ vertices is:

$$
\begin{aligned}
E
    &=\binom{V}{2}
    =\frac{V\times(V-1)}{2}.
\end{aligned}
$$

---

During the $DFS$, we collect the $degree$ (the number of neighbors) of every $visited$ vertex.

> The adjacency array $A[x]$ stores all neighbors of vertex $x$, so its size is simply the $degree$ of the current vertex.

<div align=center>

</div>

---

Since every $edge$ is counted as a $neighbor$ for both connected vertices, the $accumulated$ degree count is:

$$
\begin{aligned}
D
    &=2\times E\\
    &=2\times\binom{V}{2}\\
    &=V\times(V-1).
\end{aligned}
$$

Thus, the $\text{DFS}$ only needs to accumulate:

- The count of $vertices$, $V$.
- The sum of the $degrees$ of all vertices, $D$.

<div align=center>

</div>

---

After the search, the $connected~component$ containing the current $vertex$ has been fully explored.

<div align=center>

</div>

We can determine if this is a $complete~connected~component$ if:

$$
\begin{aligned}
D=V\times(V-1).
\end{aligned}
$$

If this is $true$, then we increase the $result$.

---

**Time Complexity:** $O(n+m)$
**Space Complexity:** $O(n + m)$

---

**Disjoint Set Union (DSU)**

Instead of traversing the graph, we can use $DSU$ to group vertices that belong to the $same$ connected component.

- After $merging$ all connected $vertices$, we count the number of vertices and $edges$ belonging to each component.

Similar reasoning to: <a href="https://leetcode.com/problems/minimum-score-of-a-path-between-two-cities/solutions/8374288/solution-by-la_castille-90ks">Minimum Score of a Path Between Two Cities</a>

---
A complete component with $V$ $vertices$ must contain exactly:
$$
\begin{aligned}
edges=\frac{V(V-1)}{2}
\end{aligned}
$$

<div align=center>

</div>

---

 So we compare the collected $edge$ count against this value.
 - If they $match$, the component is $complete$.

> In all approach, we $return$ accumulated number of Complete Components.

---
**Time Complexity:** $O(n+m)$
**Space Complexity:** $O(n)$

---

<div align=center>

</div>

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-complete-components/solutions/8388977/)_

```java
import java.util.*;

public class Solution2685_CountTheNumberOfCompleteComponents_Approach1 {

    public int countCompleteComponents(int n, int[][] edges) {
        // Adjacency lists for each vertex
        List<Integer>[] graph = new ArrayList[n];
        // Map to store frequency of each unique adjacency list
        Map<List<Integer>, Integer> componentFreq = new HashMap<>();

        // Initialize adjacency lists with self-loops
        for (int vertex = 0; vertex < n; vertex++) {
            graph[vertex] = new ArrayList<>();
            graph[vertex].add(vertex);
        }

        // Build adjacency lists from edges
        for (int[] edge : edges) {
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }

        // Count frequency of each unique adjacency pattern
        for (int vertex = 0; vertex < n; vertex++) {
            List<Integer> neighbors = graph[vertex];
            Collections.sort(neighbors);
            componentFreq.put(
                neighbors,
                componentFreq.getOrDefault(neighbors, 0) + 1
            );
        }

        // Count complete components where size equals frequency
        int completeCount = 0;
        for (Map.Entry<
            List<Integer>,
            Integer
        > entry : componentFreq.entrySet()) {
            if (entry.getKey().size() == entry.getValue()) {
                completeCount++;
            }
        }

        return completeCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2685_CountTheNumberOfCompleteComponents_Approach2.java`](./Solution2685_CountTheNumberOfCompleteComponents_Approach2.java)

```java
import java.util.*;

public class Solution2685_CountTheNumberOfCompleteComponents_Approach2 {

    public int countCompleteComponents(int n, int[][] edges) {
        // Adjacency lists for each vertex
        List<Integer>[] graph = new ArrayList[n];

        // Initialize empty adjacency lists
        for (int vertex = 0; vertex < n; vertex++) {
            graph[vertex] = new ArrayList<>();
        }

        // Build adjacency lists from edges
        for (int[] edge : edges) {
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }

        int completeCount = 0;
        Set<Integer> visited = new HashSet<>();

        // Process each unvisited vertex
        for (int vertex = 0; vertex < n; vertex++) {
            if (visited.contains(vertex)) continue;

            // arr[0] = vertices count, arr[1] = total edges count
            int[] componentInfo = new int[2];
            dfs(vertex, graph, visited, componentInfo);

            // Check if component is complete - edges should be vertices * (vertices-1)
            if (componentInfo[0] * (componentInfo[0] - 1) == componentInfo[1]) {
                completeCount++;
            }
        }
        return completeCount;
    }

    private void dfs(
        int curr,
        List<Integer>[] graph,
        Set<Integer> visited,
        int[] componentInfo
    ) {
        visited.add(curr);
        componentInfo[0]++; // Increment vertex count
        componentInfo[1] += graph[curr].size(); // Add edges from current vertex

        // Explore unvisited neighbors
        for (int next : graph[curr]) {
            if (!visited.contains(next)) {
                dfs(next, graph, visited, componentInfo);
            }
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2685_CountTheNumberOfCompleteComponents_Approach3.java`](./Solution2685_CountTheNumberOfCompleteComponents_Approach3.java)

```java
import java.util.*;

public class Solution2685_CountTheNumberOfCompleteComponents_Approach3 {

    public int countCompleteComponents(int n, int[][] edges) {
        // Create adjacency list representation of the graph
        List<Integer>[] graph = new ArrayList[n];
        for (int vertex = 0; vertex < n; vertex++) {
            graph[vertex] = new ArrayList<>();
        }

        // Build graph from edges
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] visited = new boolean[n];
        int completeComponents = 0;

        // Process each unvisited vertex
        for (int vertex = 0; vertex < n; vertex++) {
            if (!visited[vertex]) {
                // BFS to find all vertices in the current component
                List<Integer> component = new ArrayList<>();
                Queue<Integer> queue = new LinkedList<>();
                queue.add(vertex);
                visited[vertex] = true;

                while (!queue.isEmpty()) {
                    int current = queue.poll();
                    component.add(current);

                    // Process neighbors
                    for (int neighbor : graph[current]) {
                        if (!visited[neighbor]) {
                            queue.add(neighbor);
                            visited[neighbor] = true;
                        }
                    }
                }

                // Check if component is complete (all vertices have the right number of edges)
                boolean isComplete = true;
                for (int node : component) {
                    if (graph[node].size() != component.size() - 1) {
                        isComplete = false;
                        break;
                    }
                }

                if (isComplete) {
                    completeComponents++;
                }
            }
        }

        return completeComponents;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2685_CountTheNumberOfCompleteComponents_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2685_count_the_number_of_complete_components/java/Solution2685_CountTheNumberOfCompleteComponents_Approach1Test.java)
- [`Solution2685_CountTheNumberOfCompleteComponents_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2685_count_the_number_of_complete_components/java/Solution2685_CountTheNumberOfCompleteComponents_Approach2Test.java)
- [`Solution2685_CountTheNumberOfCompleteComponents_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2685_count_the_number_of_complete_components/java/Solution2685_CountTheNumberOfCompleteComponents_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
