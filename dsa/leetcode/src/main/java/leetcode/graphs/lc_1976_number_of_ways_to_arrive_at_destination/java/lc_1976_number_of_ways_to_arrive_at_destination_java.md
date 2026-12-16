<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1976 — Number of Ways to Arrive at Destination

### *Graphs & Shortest Path · Dynamic Programming, Graph Theory, Topological Sort, Shortest Path, Dijkstra's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1976** | 🟡 Medium | Dynamic Programming, Graph Theory, Topological Sort, Shortest Path, Dijkstra's Algorithm | [`Solution1976_NumberOfWaysToArriveAtDestination_Approach1.java`](./Solution1976_NumberOfWaysToArriveAtDestination_Approach1.java) · [`Solution1976_NumberOfWaysToArriveAtDestination_Approach2.java`](./Solution1976_NumberOfWaysToArriveAtDestination_Approach2.java) · [`Solution1976_NumberOfWaysToArriveAtDestination_Approach3.java`](./Solution1976_NumberOfWaysToArriveAtDestination_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are in a city that consists of `n` intersections numbered from `0` to `n - 1` with **bi-directional** roads between some intersections. The inputs are generated such that you can reach any intersection from any other intersection and that there is at most one road between any two intersections.

You are given an integer `n` and a 2D integer array `roads` where `roads[i] = [u_i, v_i, time_i]` means that there is a road between intersections `u_i` and `v_i` that takes `time_i` minutes to travel. You want to know in how many ways you can travel from intersection `0` to intersection `n - 1` in the **shortest amount of time**.

Return _the**number of ways** you can arrive at your destination in the **shortest amount of time**_. Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](./images/lc_1976_number_of_ways_to_arrive_at_destination_img1.png)
    
    
    **Input:** n = 7, roads = [[0,6,7],[0,1,2],[1,2,3],[1,3,3],[6,3,3],[3,5,1],[6,5,1],[2,5,1],[0,4,5],[4,6,2]]
    **Output:** 4
    **Explanation:** The shortest amount of time it takes to go from intersection 0 to intersection 6 is 7 minutes.
    The four ways to get there in 7 minutes are:
    - 0 ➝ 6
    - 0 ➝ 4 ➝ 6
    - 0 ➝ 1 ➝ 2 ➝ 5 ➝ 6
    - 0 ➝ 1 ➝ 3 ➝ 5 ➝ 6
    

**Example 2:**
    
    
    **Input:** n = 2, roads = [[1,0,10]]
    **Output:** 1
    **Explanation:** There is only one way to go from intersection 0 to intersection 1, and it takes 10 minutes.
    

**Constraints:**

  * `1 <= n <= 200`
  * `n - 1 <= roads.length <= n * (n - 1) / 2`
  * `roads[i].length == 3`
  * `0 <= u_i, v_i <= n - 1`
  * `1 <= time_i <= 10^9`
  * `u_i != v_i`
  * There is at most one road connecting any two intersections.
  * You can reach any intersection from any other intersection.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1976_NumberOfWaysToArriveAtDestination_Approach1.java`](./Solution1976_NumberOfWaysToArriveAtDestination_Approach1.java)

```java
import java.util.*;

public class Solution1976_NumberOfWaysToArriveAtDestination_Approach1 {

    public int countPaths(int n, int[][] roads) {
        final int MOD = 1_000_000_007;

        // Build adjacency list
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] road : roads) {
            int startNode = road[0], endNode = road[1], travelTime = road[2];
            graph.get(startNode).add(new int[] { endNode, travelTime });
            graph.get(endNode).add(new int[] { startNode, travelTime });
        }

        // Min-Heap (priority queue) for Dijkstra
        PriorityQueue<long[]> minHeap = new PriorityQueue<>(
            Comparator.comparingLong(a -> a[0])
        );

        // Store shortest time to each node
        long[] shortestTime = new long[n];
        Arrays.fill(shortestTime, Long.MAX_VALUE);
        // Number of ways to reach each node in shortest time
        int[] pathCount = new int[n];

        shortestTime[0] = 0; // Distance to source is 0
        pathCount[0] = 1; // 1 way to reach node 0

        minHeap.offer(new long[] { 0, 0 }); // {time, node}

        while (!minHeap.isEmpty()) {
            long[] top = minHeap.poll();
            long currTime = top[0]; // Current shortest time
            int currNode = (int) top[1];

            // Skip outdated distances
            if (currTime > shortestTime[currNode]) {
                continue;
            }

            for (int[] neighbor : graph.get(currNode)) {
                int neighborNode = neighbor[0], roadTime = neighbor[1];

                // Found a new shortest path → Update shortest time and reset path count
                if (currTime + roadTime < shortestTime[neighborNode]) {
                    shortestTime[neighborNode] = currTime + roadTime;
                    pathCount[neighborNode] = pathCount[currNode];
                    minHeap.offer(
                        new long[] { shortestTime[neighborNode], neighborNode }
                    );
                }
                // Found another way with the same shortest time → Add to path count
                else if (currTime + roadTime == shortestTime[neighborNode]) {
                    pathCount[neighborNode] =
                        (pathCount[neighborNode] + pathCount[currNode]) % MOD;
                }
            }
        }

        return pathCount[n - 1];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1976_NumberOfWaysToArriveAtDestination_Approach2.java`](./Solution1976_NumberOfWaysToArriveAtDestination_Approach2.java)

```java
import java.util.*;

public class Solution1976_NumberOfWaysToArriveAtDestination_Approach2 {

    private static final int MOD = 1_000_000_007;

    public int countPaths(int n, int[][] roads) {
        long[][][] dp = new long[n][n][2];

        // dp[src][dest][0] stores the minimum time between src and dest
        // dp[src][dest][1] stores the number of ways to reach dest from src
        // with the minimum time

        // Initialize the dp table
        for (int src = 0; src < n; src++) {
            for (int dest = 0; dest < n; dest++) {
                if (src != dest) {
                    // Set a large initial time
                    dp[src][dest][0] = (long) 1e12;
                    // No paths yet
                    dp[src][dest][1] = 0;
                } else {
                    // Distance from a node to itself is 0
                    dp[src][dest][0] = 0;
                    // Only one trivial way (staying at the node)
                    dp[src][dest][1] = 1;
                }
            }
        }

        // Initialize direct roads from the input
        for (int[] road : roads) {
            int startNode = road[0], endNode = road[1], travelTime = road[2];
            dp[startNode][endNode][0] = travelTime;
            dp[endNode][startNode][0] = travelTime;
            // There is one direct path
            dp[startNode][endNode][1] = 1;
            // Since the roads are bidirectional
            dp[endNode][startNode][1] = 1;
        }

        // Apply the Floyd-Warshall algorithm to compute shortest paths
        // Intermediate node
        for (int mid = 0; mid < n; mid++) {
            // Starting node
            for (int src = 0; src < n; src++) {
                // Destination node
                for (int dest = 0; dest < n; dest++) {
                    // Avoid self-loops
                    if (src != mid && dest != mid) {
                        long newTime = dp[src][mid][0] + dp[mid][dest][0];

                        if (newTime < dp[src][dest][0]) {
                            // Found a shorter path
                            dp[src][dest][0] = newTime;
                            dp[src][dest][1] =
                                (dp[src][mid][1] * dp[mid][dest][1]) % MOD;
                        } else if (newTime == dp[src][dest][0]) {
                            // Another way to achieve the same shortest time
                            dp[src][dest][1] =
                                (dp[src][dest][1] +
                                    dp[src][mid][1] * dp[mid][dest][1]) %
                                MOD;
                        }
                    }
                }
            }
        }

        // Return the number of shortest paths from node (n-1) to node 0
        return (int) dp[n - 1][0][1];
    }
}
```

### 💡 Approach 3: ✔️ DP + Dijkstra | Python | C++ | Java | JS | C# | Go | Rust | Kotlin — [`Solution1976_NumberOfWaysToArriveAtDestination_Approach3.java`](./Solution1976_NumberOfWaysToArriveAtDestination_Approach3.java)

#### 📝 Explanation

**SUPPORT BY UPVOTING THE POST ⬆️**

**Intuition**

This problem combines the shortest path algorithm with counting the number of ways to reach a destination using the shortest path. We use **Dijkstra's algorithm** to find the shortest paths and simultaneously count how many different ways we can reach each node with the current shortest distance.

**Approach**

1. **Build the Graph:** Create an adjacency list representation of the graph where for each node, we store its neighbors and the time to reach them.
2. **Initialize:**
    - Create a `dist` array to store the shortest distance to each node (initially infinity, except dist[0] = 0)
    - Create a `ways` array to count the number of ways to reach each node via the shortest path (initially ways[0] = 1, others = 0)
3. **Dijkstra's Algorithm with DP:**
    - Use a priority queue to explore nodes in order of increasing distance
    - For each node, look at all its neighbors
    - If we find a shorter path to a neighbor, update its distance and reset its count of ways
    - If we find a path of equal length, add the current node's count to the neighbor's count
4. **Result:** After the algorithm completes, `ways[n-1]` contains the number of shortest paths from node 0 to node n-1.

The **dynamic programming** aspect comes from how we update the `ways` array. For each node, the number of ways to reach it is the sum of the ways to reach all its predecessors in the shortest path.

**Complexity**

- Time Complexity: `O(E log V)`, where `E` is the number of edges (roads) and `V` is the number of vertices (intersections).

- Space complexity: `O(V + E)`.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/solutions/6568355/)_

```java
import java.util.*;

public class Solution1976_NumberOfWaysToArriveAtDestination_Approach3 {
    public int countPaths(int n, int[][] roads) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        
        for (int[] road : roads) {
            int u = road[0], v = road[1], time = road[2];
            graph.get(u).add(new int[]{v, time});
            graph.get(v).add(new int[]{u, time});
        }

        long[] dist = new long[n];
        int[] ways = new int[n];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[0] = 0;
        ways[0] = 1;

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.offer(new long[]{0, 0});

        int MOD = 1_000_000_007;

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            long d = curr[0];
            int node = (int) curr[1];

            if (d > dist[node]) continue;

            for (int[] neighbor : graph.get(node)) {
                int nextNode = neighbor[0];
                int time = neighbor[1];

                if (dist[node] + time < dist[nextNode]) {
                    dist[nextNode] = dist[node] + time;
                    ways[nextNode] = ways[node];
                    pq.offer(new long[]{dist[nextNode], nextNode});
                } else if (dist[node] + time == dist[nextNode]) {
                    ways[nextNode] = (ways[nextNode] + ways[node]) % MOD;
                }
            }
        }

        return ways[n - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1976_NumberOfWaysToArriveAtDestination_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1976_number_of_ways_to_arrive_at_destination/java/Solution1976_NumberOfWaysToArriveAtDestination_Approach1Test.java)
- [`Solution1976_NumberOfWaysToArriveAtDestination_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1976_number_of_ways_to_arrive_at_destination/java/Solution1976_NumberOfWaysToArriveAtDestination_Approach2Test.java)
- [`Solution1976_NumberOfWaysToArriveAtDestination_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_1976_number_of_ways_to_arrive_at_destination/java/Solution1976_NumberOfWaysToArriveAtDestination_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
