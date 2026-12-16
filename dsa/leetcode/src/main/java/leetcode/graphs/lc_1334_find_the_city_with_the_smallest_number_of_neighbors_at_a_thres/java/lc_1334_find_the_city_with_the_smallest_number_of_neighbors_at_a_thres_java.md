<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1334 — Find the City With the Smallest Number of Neighbors at a Threshold Distance

### *Graphs & Shortest Path · Dynamic Programming, Graph Theory, Shortest Path, Dijkstra's Algorithm, Bellman–Ford Algorithm, Floyd–Warshall Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1334** | 🟡 Medium | Dynamic Programming, Graph Theory, Shortest Path, Dijkstra's Algorithm, Bellman–Ford Algorithm, Floyd–Warshall Algorithm | [`Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach1.java`](./Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach1.java) · [`Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2.java`](./Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2.java) · [`Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach3.java`](./Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` cities numbered from `0` to `n-1`. Given the array `edges` where `edges[i] = [from_i, to_i, weight_i]` represents a bidirectional and weighted edge between cities `from_i` and `to_i`, and given the integer `distanceThreshold`.

Return the city with the smallest number of cities that are reachable through some path and whose distance is **at most** `distanceThreshold`, If there are multiple such cities, return the city with the greatest number.

Notice that the distance of a path connecting cities _**i**_ and _**j**_ is equal to the sum of the edges' weights along that path.

**Example 1:**

![](./images/lc_1334_find_the_city_with_the_smallest_number_of_neighbors_at_a_thres_img1.png)
    
    
    **Input:** n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], distanceThreshold = 4
    **Output:** 3
    **Explanation:** The figure above describes the graph. 
    The neighboring cities at a distanceThreshold = 4 for each city are:
    City 0 -> [City 1, City 2] 
    City 1 -> [City 0, City 2, City 3] 
    City 2 -> [City 0, City 1, City 3] 
    City 3 -> [City 1, City 2] 
    Cities 0 and 3 have 2 neighboring cities at a distanceThreshold = 4, but we have to return city 3 since it has the greatest number.
    

**Example 2:**

![](./images/lc_1334_find_the_city_with_the_smallest_number_of_neighbors_at_a_thres_img2.png)
    
    
    **Input:** n = 5, edges = [[0,1,2],[0,4,8],[1,2,3],[1,4,2],[2,3,1],[3,4,1]], distanceThreshold = 2
    **Output:** 0
    **Explanation:** The figure above describes the graph. 
    The neighboring cities at a distanceThreshold = 2 for each city are:
    City 0 -> [City 1] 
    City 1 -> [City 0, City 4] 
    City 2 -> [City 3, City 4] 
    City 3 -> [City 2, City 4]
    City 4 -> [City 1, City 2, City 3] 
    The city 0 has 1 neighboring city at a distanceThreshold = 2.
    

**Constraints:**

  * `2 <= n <= 100`
  * `1 <= edges.length <= n * (n - 1) / 2`
  * `edges[i].length == 3`
  * `0 <= from_i < to_i < n`
  * `1 <= weight_i, distanceThreshold <= 10^4`
  * All pairs `(from_i, to_i)` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach1.java`](./Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                It ain\u2019t about how hard you hit. It\u2019s about how hard you can get hit and keep moving forward.
            </b>
        </p>
        <p>
            --- Sylvester Stallone ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given a graph of `n` nodes numbered from 0 to n - 1 and array `edges` which contains arrays `[node1, node2, distance]` which means you can reach from `node1 from node2` going distance `distance` and wise versa. You\'re also given integer `distanceThreshold`. You want to find and return the node with MAXIMUM value that has MINIMUM number of nodes we can reach from this node not exceeding distance `distanceThreshold`.

**\uD83D\uDCE5\u2935\uFE0F Input**

- Integer `n` representing number of nodes in graph ||| 2 <= n <= 100
- Array of arrays [int, int, int] `edges` representing edges between nodes
- Integer `distanceThreshold` representing maximum distance you can travel from one node to another ||| 1 <= weight, distanceThreshold <= 10^4
Also guys, ALWAYS look at constraints since this is your tip about how efficient your algorithm must be!

**\uD83D\uDCE4\u2934\uFE0F Output**

The number of node which has the biggest value and minimum number of neighbors in reach

---

**1\uFE0F\u20E3\u2728 Approach 1: Pretty Dijkstra**

**\uD83E\uDD14 Intuition**

- The first thought I had after looking at the problem description is "Can we actually do better than brute-force solution?". As it turns out - no, we do need to traverse graph starting from every node and counting number of cities we can reach for each of them
- For traverse we can\'t use standard BFS because there might be the case where we can reach B from A with 1 edge spending distance 100 or with 3 edges spending distance 10 in sum. Do you know some BFS-like algorithm which finds only SHORTEST path from node to node? The first algorithm I thought about - Dijkstra, but we actually don\'t need the minimum distances from node to node, all we need - counting of how many nodes we can reach, that would be enough.
- Why we can use Djikstra here? First of all, as I said, it considers only shortest path between nodes, second, the constraints says that 1 <= weight <= 10^4 which means all edges have positive value (which is requirement for djikstra) and third, look at the constraints, number of nodes is not exceed 100 which gives us only up to 10^8 iterations even if complexity will be O(10^4) which seems pretty hard to exceed
- One of the implementation of dijkstra is using adjacency list represantation and minimum heap

- In general, dijkstra is a greedy graph algorithm to find shortest path distance to every node from source. Why does it works? Well, we always choose next to traverse node to which we have minimum distance now, exactly this node will get us to the shortest path in the next "round", why? Let\'s look at the example (here\'s the heap represented as we "visualize" it, in fact elements might have different order to match heap structure):

Hope this example helped you to understand why djikstra works, if not - feel free to ask any question in comments. Let\'s move on to the code

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Convert the graph to an adjacency list representation:
- Define the `get_number_of_neighbors_in_distance` function to calculate the number of reachable neighbors within the distance threshold from a given source node:
    - Initialize a priority queue with the source node and distance 0.
    - Create a set to keep track of visited nodes.
    - While the queue is not empty, pop the node with the smallest distance.
    - If the current node has not been visited, add it to the visited set.
    - Iterate through the neighbors of the current node, calculating the distance from the source.
    - If the distance is within the threshold, push the neighbor and updated distance onto the queue.
    - Return the number of visited nodes minus one to exclude the source node itself.
- Initialize `minimum_number` to the number of nodes `n` and `res` to `None` to keep track of the result.
- Iterate through each node as the source, calculate the number of reachable neighbors, and update `minimum_number` and `res` if the current node has fewer or equal neighbors (with preference for larger node values in case of ties).
- Return the node with the smallest number of reachable neighbors.

**\uD83D\uDCD2 Complexity Analysis**

- \u23F0 Time complexity: O(n^3 * log n), since you use Djikstra which is O(n^2 * log n) (number of edges proportional to n^2 and n - number of nodes) for every node which is O(n) so overall this is O(n * n^2 * log n) = O(n^3 * log n)
- \uD83E\uDDFA Space complexity: O(n), since we use adjacency list with size up to `n` and `queue` with has maximum sizes proportional to `n` so O(n)

**\uD83D\uDCBB Code**

**2\uFE0F\u20E3\uD83E\uDDE0 Approach 2: Floyd-Warshall**

**\uD83E\uDD14 Intuition**

- Another thing after solving problem with Dijkstra - can we do better? As it turns out we can.
- There\'s Floyd-Warshall algorithm wich finds shortest path between EVERY pair of nodes in graph in O(n^3) time. In most cases this is redundant and pretty slow, but with Djikstra we had O(n^3 * log n) which means that Floyd-Warshall algorithm is ideal for us.
- We can use Floyd-Warshall because this is obvius that this graph will not contain cycles with negative values.
- The whole Floyd-Warshall algorithm is only 1 formula and concept understanding - you have 3 loops: for souce node, for destination node and for middle node. Then, let\'s say for nodes `i`, `j` as source and destination and `k` as middle node you apply formula `distance[i][j] = min(distance[i][j], distance[i][k] + distance[k][j])` where distance is the matrix which contains minimum distance from node `i` to `j` (at the end `distance[i][j]` == `distance[j][i]` because graph is bidirectional and the shortest path from i to j is the shortest path from j to i)

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Initialize a 2D list `distance` with dimensions `n x n`, filled with infinity (`float("inf")`) to represent the initial distances between nodes.
- Set the distance from each node to itself as 0.
- For each edge, set the initial distance between the connected nodes based on the given edge weights.
- Use the Floyd-Warshall algorithm to compute the shortest paths between all pairs of nodes:
    - Iterate over each possible intermediate node `midle`.
    - For each pair of source and destination nodes, update the distance to be the minimum of the current distance and the distance through the intermediate node `midle`.
- Initialize `minimum_number` to the number of nodes `n` and `res` to `None` to keep track of the result.
- Iterate through each node as the source:
    - Count the number of destination nodes within the distance threshold for the current source.
    - If the count is less than or equal to `minimum_number`, update `minimum_number` and `res` to the current source (with preference for larger node values in case of ties).
- Return the node with the smallest number of reachable neighbors.

**\uD83D\uDCD5 Complexity Analysis**

- \u23F0 Time complexity: O(n^3), since we use Floyd-Washall algorithm O(n^3) and also then iterate through whole matrix O(n^2) -> O(n^3)
- \uD83E\uDDFA Space complexity: O(n^2), since we use matrix `distance` with sizes `n x n`

**\uD83D\uDCBB Code**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/find-the-city-with-the-smallest-number-of-neighbors-at-a-threshold-distance/solutions/5537644/)_

```java
import java.util.*;

public class Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach1 {

    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        // Adjacency list to store the graph
        List<int[]>[] adjacencyList = new List[n];
        // Matrix to store shortest path distances from each city
        int[][] shortestPathMatrix = new int[n][n];

        // Initialize adjacency list and shortest path matrix
        for (int i = 0; i < n; i++) {
            Arrays.fill(shortestPathMatrix[i], Integer.MAX_VALUE); // Set all distances to infinity
            shortestPathMatrix[i][i] = 0; // Distance to itself is zero
            adjacencyList[i] = new ArrayList<>();
        }

        // Populate the adjacency list with edges
        for (int[] edge : edges) {
            int start = edge[0];
            int end = edge[1];
            int weight = edge[2];
            adjacencyList[start].add(new int[] { end, weight });
            adjacencyList[end].add(new int[] { start, weight }); // For undirected graph
        }

        // Compute shortest paths from each city using Dijkstra's algorithm
        for (int i = 0; i < n; i++) {
            dijkstra(n, adjacencyList, shortestPathMatrix[i], i);
        }

        // Find the city with the fewest number of reachable cities within the distance threshold
        return getCityWithFewestReachable(
            n,
            shortestPathMatrix,
            distanceThreshold
        );
    }

    // Dijkstra's algorithm to find shortest paths from a source city
    void dijkstra(
        int n,
        List<int[]>[] adjacencyList,
        int[] shortestPathDistances,
        int source
    ) {
        // Priority queue to process nodes with the smallest distance first
        PriorityQueue<int[]> priorityQueue = new PriorityQueue<>((a, b) ->
            (a[1] - b[1])
        );
        priorityQueue.add(new int[] { source, 0 });
        Arrays.fill(shortestPathDistances, Integer.MAX_VALUE); // Set all distances to infinity
        shortestPathDistances[source] = 0; // Distance to source itself is zero

        // Process nodes in priority order
        while (!priorityQueue.isEmpty()) {
            int[] current = priorityQueue.remove();
            int currentCity = current[0];
            int currentDistance = current[1];
            if (currentDistance > shortestPathDistances[currentCity]) {
                continue;
            }

            // Update distances to neighboring cities
            for (int[] neighbor : adjacencyList[currentCity]) {
                int neighborCity = neighbor[0];
                int edgeWeight = neighbor[1];
                if (
                    shortestPathDistances[neighborCity] >
                    currentDistance + edgeWeight
                ) {
                    shortestPathDistances[neighborCity] = currentDistance +
                    edgeWeight;
                    priorityQueue.add(
                        new int[] {
                            neighborCity,
                            shortestPathDistances[neighborCity],
                        }
                    );
                }
            }
        }
    }

    // Determine the city with the fewest number of reachable cities within the distance threshold
    int getCityWithFewestReachable(
        int n,
        int[][] shortestPathMatrix,
        int distanceThreshold
    ) {
        int cityWithFewestReachable = -1;
        int fewestReachableCount = n;

        // Count number of cities reachable within the distance threshold for each city
        for (int i = 0; i < n; i++) {
            int reachableCount = 0;
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    continue;
                } // Skip self
                if (shortestPathMatrix[i][j] <= distanceThreshold) {
                    reachableCount++;
                }
            }
            // Update the city with the fewest reachable cities
            if (reachableCount <= fewestReachableCount) {
                fewestReachableCount = reachableCount;
                cityWithFewestReachable = i;
            }
        }
        return cityWithFewestReachable;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2.java`](./Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2.java)

```java
import java.util.*;

public class Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2 {

    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        // Large value to represent infinity
        int INF = (int) 1e9 + 7;
        // Matrix to store shortest path distances from each city
        int[][] shortestPathMatrix = new int[n][n];

        // Compute shortest paths from each city using Bellman-Ford algorithm
        for (int i = 0; i < n; i++) {
            bellmanFord(n, edges, shortestPathMatrix[i], i);
        }

        // Find the city with the fewest number of reachable cities within the distance threshold
        return getCityWithFewestReachable(
            n,
            shortestPathMatrix,
            distanceThreshold
        );
    }

    // Bellman-Ford algorithm to find shortest paths from a source city
    void bellmanFord(
        int n,
        int[][] edges,
        int[] shortestPathDistances,
        int source
    ) {
        // Initialize distances from the source
        Arrays.fill(shortestPathDistances, Integer.MAX_VALUE);
        shortestPathDistances[source] = 0; // Distance to source itself is zero

        // Relax edges up to n-1 times
        for (int i = 1; i < n; i++) {
            for (int[] edge : edges) {
                int start = edge[0];
                int end = edge[1];
                int weight = edge[2];
                // Update shortest path distances if a shorter path is found
                if (
                    shortestPathDistances[start] != Integer.MAX_VALUE &&
                    shortestPathDistances[start] + weight <
                    shortestPathDistances[end]
                ) {
                    shortestPathDistances[end] = shortestPathDistances[start] +
                    weight;
                }
                if (
                    shortestPathDistances[end] != Integer.MAX_VALUE &&
                    shortestPathDistances[end] + weight <
                    shortestPathDistances[start]
                ) {
                    shortestPathDistances[start] = shortestPathDistances[end] +
                    weight;
                }
            }
        }
    }

    // Determine the city with the fewest number of reachable cities within the distance threshold
    int getCityWithFewestReachable(
        int n,
        int[][] shortestPathMatrix,
        int distanceThreshold
    ) {
        int cityWithFewestReachable = -1;
        int fewestReachableCount = n;

        // Count number of cities reachable within the distance threshold for each city
        for (int i = 0; i < n; i++) {
            int reachableCount = 0;
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    continue;
                } // Skip self
                if (shortestPathMatrix[i][j] <= distanceThreshold) {
                    reachableCount++;
                }
            }
            // Update the city with the fewest reachable cities
            if (reachableCount <= fewestReachableCount) {
                fewestReachableCount = reachableCount;
                cityWithFewestReachable = i;
            }
        }
        return cityWithFewestReachable;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach3.java`](./Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach3.java)

```java
import java.util.*;

public class Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach3 {

    public int findTheCity(int n, int[][] edges, int distanceThreshold) {
        // Adjacency list to store the graph
        List<int[]>[] adjacencyList = new List[n];
        // Matrix to store shortest path distances from each city
        int[][] shortestPathMatrix = new int[n][n];

        // Initialize adjacency list and shortest path matrix
        for (int i = 0; i < n; i++) {
            adjacencyList[i] = new ArrayList<>();
        }

        // Populate the adjacency list with edges
        for (int[] edge : edges) {
            int start = edge[0];
            int end = edge[1];
            int weight = edge[2];
            adjacencyList[start].add(new int[] { end, weight });
            adjacencyList[end].add(new int[] { start, weight }); // For undirected graph
        }

        // Compute shortest paths from each city using SPFA algorithm
        for (int i = 0; i < n; i++) {
            spfa(n, adjacencyList, shortestPathMatrix[i], i);
        }

        // Find the city with the fewest number of reachable cities within the distance threshold
        return getCityWithFewestReachable(
            n,
            shortestPathMatrix,
            distanceThreshold
        );
    }

    // SPFA algorithm to find shortest paths from a source city
    void spfa(
        int n,
        List<int[]>[] adjacencyList,
        int[] shortestPathDistances,
        int source
    ) {
        // Queue to process nodes with updated shortest path distances
        Deque<Integer> queue = new ArrayDeque<>();
        // Array to track the number of updates for each node
        int[] updateCount = new int[n];
        queue.add(source);
        Arrays.fill(shortestPathDistances, Integer.MAX_VALUE); // Set all distances to infinity
        shortestPathDistances[source] = 0; // Distance to source itself is zero

        // Process nodes in queue
        while (!queue.isEmpty()) {
            int currentCity = queue.removeFirst();
            for (int[] neighbor : adjacencyList[currentCity]) {
                int neighborCity = neighbor[0];
                int edgeWeight = neighbor[1];

                // Update shortest path distance if a shorter path is found
                if (
                    shortestPathDistances[neighborCity] >
                    shortestPathDistances[currentCity] + edgeWeight
                ) {
                    shortestPathDistances[neighborCity] =
                        shortestPathDistances[currentCity] + edgeWeight;
                    updateCount[neighborCity]++;
                    queue.add(neighborCity);

                    // Detect negative weight cycles (not expected in this problem)
                    if (updateCount[neighborCity] > n) {
                        System.out.println("Negative weight cycle detected");
                    }
                }
            }
        }
    }

    // Determine the city with the fewest number of reachable cities within the distance threshold
    int getCityWithFewestReachable(
        int n,
        int[][] shortestPathMatrix,
        int distanceThreshold
    ) {
        int cityWithFewestReachable = -1;
        int fewestReachableCount = n;

        // Count number of cities reachable within the distance threshold for each city
        for (int i = 0; i < n; i++) {
            int reachableCount = 0;
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    continue;
                } // Skip self
                if (shortestPathMatrix[i][j] <= distanceThreshold) {
                    reachableCount++;
                }
            }
            // Update the city with the fewest reachable cities
            if (reachableCount <= fewestReachableCount) {
                fewestReachableCount = reachableCount;
                cityWithFewestReachable = i;
            }
        }
        return cityWithFewestReachable;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1334_find_the_city_with_the_smallest_number_of_neighbors_at_a_thres/java/Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach1Test.java)
- [`Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1334_find_the_city_with_the_smallest_number_of_neighbors_at_a_thres/java/Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach2Test.java)
- [`Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_1334_find_the_city_with_the_smallest_number_of_neighbors_at_a_thres/java/Solution1334_FindTheCityWithTheSmallestNumberOfNeighborsAtAThresholdDista_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
