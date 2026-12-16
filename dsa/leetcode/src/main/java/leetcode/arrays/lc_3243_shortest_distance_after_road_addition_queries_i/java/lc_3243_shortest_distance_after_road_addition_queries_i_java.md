<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #3243 — Shortest Distance After Road Addition Queries I

### *Arrays, Hashing & Greedy · Array, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3243** | 🟡 Medium | Array, Breadth-First Search, Graph Theory | [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1.java`](./Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1.java) · [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2.java`](./Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2.java) · [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3.java`](./Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3.java) | [Open Problem](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and a 2D integer array `queries`.

There are `n` cities numbered from `0` to `n - 1`. Initially, there is a **unidirectional** road from city `i` to city `i + 1` for all `0 <= i < n - 1`.

`queries[i] = [u_i, v_i]` represents the addition of a new **unidirectional** road from city `u_i` to city `v_i`. After each query, you need to find the **length** of the **shortest path** from city `0` to city `n - 1`.

Return an array `answer` where for each `i` in the range `[0, queries.length - 1]`, `answer[i]` is the _length of the shortest path_ from city `0` to city `n - 1` after processing the **first**`i + 1` queries.

**Example 1:**

**Input:** n = 5, queries = [[2,4],[0,2],[0,4]]

**Output:** [3,2,1]

**Explanation:**

![](./images/lc_3243_shortest_distance_after_road_addition_queries_i_img1.jpg)

After the addition of the road from 2 to 4, the length of the shortest path from 0 to 4 is 3.

![](./images/lc_3243_shortest_distance_after_road_addition_queries_i_img2.jpg)

After the addition of the road from 0 to 2, the length of the shortest path from 0 to 4 is 2.

![](./images/lc_3243_shortest_distance_after_road_addition_queries_i_img3.jpg)

After the addition of the road from 0 to 4, the length of the shortest path from 0 to 4 is 1.

**Example 2:**

**Input:** n = 4, queries = [[0,3],[0,2]]

**Output:** [1,1]

**Explanation:**

![](./images/lc_3243_shortest_distance_after_road_addition_queries_i_img4.jpg)

After the addition of the road from 0 to 3, the length of the shortest path from 0 to 3 is 1.

![](./images/lc_3243_shortest_distance_after_road_addition_queries_i_img5.jpg)

After the addition of the road from 0 to 2, the length of the shortest path remains 1.

**Constraints:**

  * `3 <= n <= 500`
  * `1 <= queries.length <= 500`
  * `queries[i].length == 2`
  * `0 <= queries[i][0] < queries[i][1] < n`
  * `1 < queries[i][1] - queries[i][0]`
  * There are no repeated roads among the queries.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1.java`](./Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**1 DFS - Depth-First Search (Beats 100% [[1]](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/submissions/1463779811)[[2]](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/submissions/1463783397)[[3]](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/submissions/1463780488)[[4]](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/submissions/1463782683)[[5]](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/submissions/1463785385)[[6]](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/submissions/1463790092)[[7]](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/submissions/1463785385)[[8]](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/submissions/1463787896)[[9]](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/submissions/1463788904)[[10]](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/submissions/1463789745))**

- Complexity: Time O(n^2)  & Space O(n)

(less = better)

---

**2 BFS - Breadth-First Search (from video)**

- Complexity: Time O(n^2) & Space O(n)

**alternative : Dijkstra\'s algorithm**

**Explanation**

---

**Intuition**

**Task is to calculate these shortest paths after each new road is added and store them in an array.**

- **If** n = 4, initially you need 3 steps to go from city 0 to city 3 **(0\u21921\u21922\u21923)**
- **If** a new road is built from city 0 to city 2, you might now need only 2 steps **(0\u21922\u21923)**
- **If** another road is built from city 1 to city 3, it doesn\'t help because you **still need 2 steps**

**1 Approach (DFS)**

**1. `updateDistances` Update distances after adding a new edge**

1. Takes a graph, current node, and distances array as parameters
2. For each neighbor of current node, if we can improve its distance (make it smaller), we update it and recursively proces that neighbor
3. The new distance is always current node\'s distance **+ 1**

**2. `shortestDistanceAfterQueries`: Processes queries**

1. Initializes distances array where each node i starts with distance **n-1** to node **0**
2. Creates initial directed graph where each node **i+1** connects to node **i**
3. For each query (source, target):
    - Adds new edge from target to source
    - Updates source\'s distance if needed based on target\'s distance
    - Recursively updates distances of nodes reachable from source
    - Records distance to node **0** in the answer

Done.

---

**Graph Theory**

- (IMO) the best explaining Video on graph from Google engineer.

**[Interview Questions and Answers Repository](https://github.com/RooTinfinite/Interview-questions-and-answers)**

_Explanation source: [original post](https://leetcode.com/problems/shortest-distance-after-road-addition-queries-i/solutions/6087071/)_

```java
import java.util.*;

public class Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1 {

    // Helper function to perform BFS and find the number of edges in the shortest path from node 0 to node n-1
    private int bfs(int n, List<List<Integer>> adjList) {
        boolean[] visited = new boolean[n];
        Queue<Integer> nodeQueue = new LinkedList<>();

        // Start BFS from node 0
        nodeQueue.add(0);
        visited[0] = true;

        // Track the number of nodes in the current layer and the next layer
        int currentLayerNodeCount = 1;
        int nextLayerNodeCount = 0;
        // Initialize layers explored count
        int layersExplored = 0;

        // Perform BFS until the queue is empty
        while (!nodeQueue.isEmpty()) {
            // Process nodes in the current layer
            for (int i = 0; i < currentLayerNodeCount; i++) {
                int currentNode = nodeQueue.poll();

                // Check if we reached the destination node
                if (currentNode == n - 1) {
                    return layersExplored; // Return the number of edges in the shortest path
                }

                // Explore all adjacent nodes
                for (int neighbor : adjList.get(currentNode)) {
                    if (visited[neighbor]) continue;
                    nodeQueue.add(neighbor); // Add neighbor to the queue for exploration
                    nextLayerNodeCount++; // Increment the count of nodes in the next layer
                    visited[neighbor] = true;
                }
            }

            // Move to the next layer
            currentLayerNodeCount = nextLayerNodeCount;
            nextLayerNodeCount = 0; // Reset next layer count
            layersExplored++; // Increment the layer count after processing the current layer
        }

        return -1; // Algorithm will never reach this point
    }

    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
        List<Integer> answer = new ArrayList<>();
        List<List<Integer>> adjList = new ArrayList<>(n);

        // Initialize the adjacency list for the graph
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        // Initialize the graph with edges between consecutive nodes
        for (int i = 0; i < n - 1; i++) {
            adjList.get(i).add(i + 1);
        }

        // Process each query to add new roads
        for (int[] road : queries) {
            int u = road[0];
            int v = road[1];
            adjList.get(u).add(v); // Add road from u to v
            // Perform BFS to find the shortest path after adding the new road
            answer.add(bfs(n, adjList));
        }

        // Convert List<Integer> to int[]
        return answer.stream().mapToInt(i -> i).toArray();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2.java`](./Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2.java)

```java
import java.util.*;

public class Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2 {

    // Recursive function to find the minimum distance from the current node to
    // the destination node (n-1)
    private int findMinDistance(
        List<List<Integer>> adjList,
        int n,
        int currentNode,
        int[] dp
    ) {
        // We've reached the destination node
        if (currentNode == n - 1) return 0;

        // If this node has already been computed, return the stored value
        if (dp[currentNode] != -1) return dp[currentNode];

        int minDistance = n;

        for (int neighbor : adjList.get(currentNode)) {
            // Recursively find the minimum distance from the neighbor to the destination
            minDistance = Math.min(
                minDistance,
                findMinDistance(adjList, n, neighbor, dp) + 1
            );
        }

        // Store the computed minimum distance in the dp array and return it
        return dp[currentNode] = minDistance;
    }

    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            dp[i] = -1; // DP array to store minimum distances from each node
        }
        List<List<Integer>> adjList = new ArrayList<>(n);

        // Initialize the graph with edges between consecutive nodes
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>()); // Create a new list for each node
        }
        for (int i = 0; i < n - 1; i++) {
            adjList.get(i).add(i + 1);
        }

        List<Integer> answer = new ArrayList<>();

        // Process each query to add new edges
        for (int[] road : queries) {
            int u = road[0];
            int v = road[1];

            // Add the directed edge from u to v
            adjList.get(u).add(v);

            // Find the minimum distance from the starting node (0) to the destination (n-1)
            answer.add(findMinDistance(adjList, n, 0, dp));

            // Clear and reset the dp array
            for (int i = 0; i < n; i++) {
                dp[i] = -1;
            }
        }

        // Convert List<Integer> to int[] before returning
        int[] result = new int[answer.size()];
        for (int i = 0; i < answer.size(); i++) {
            result[i] = answer.get(i);
        }

        return result; // Return the results for each query
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3.java`](./Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3.java)

```java
import java.util.*;

public class Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3 {

    // Function to find the minimum distance from node 0 to node n-1
    public int findMinDistance(List<List<Integer>> adjList, int n) {
        int[] dp = new int[n];
        dp[n - 1] = 0; // Base case: distance to destination (n-1) is 0

        // Iterate from the second last node down to the first node
        for (int currentNode = n - 2; currentNode >= 0; currentNode--) {
            int minDistance = n;
            // Explore neighbors to find the minimum distance
            for (int neighbor : adjList.get(currentNode)) {
                minDistance = Math.min(minDistance, dp[neighbor] + 1);
            }
            dp[currentNode] = minDistance; // Store the calculated distance for the current node
        }
        return dp[0];
    }

    public int[] shortestDistanceAfterQueries(int n, int[][] queries) {
        List<Integer> answer = new ArrayList<>();
        List<List<Integer>> adjList = new ArrayList<>();

        // Initialize adjacency list
        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        // Initialize edges between consecutive nodes
        for (int i = 0; i < n - 1; i++) {
            adjList.get(i).add(i + 1);
        }

        // Process each query to add new edges
        for (int[] road : queries) {
            int u = road[0];
            int v = road[1];
            adjList.get(u).add(v); // Add the directed edge from u to v

            // Calculate the minimum distance after adding the new edge
            answer.add(findMinDistance(adjList, n));
        }

        // Convert List<Integer> to int[] before returning
        int[] result = new int[answer.size()];
        for (int i = 0; i < answer.size(); i++) {
            result[i] = answer.get(i);
        }

        return result; // Return the results for each query
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_3243_shortest_distance_after_road_addition_queries_i/java/Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1Test.java)
- [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_3243_shortest_distance_after_road_addition_queries_i/java/Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2Test.java)
- [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_3243_shortest_distance_after_road_addition_queries_i/java/Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
