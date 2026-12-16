<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1584 — Min Cost to Connect All Points

### *Graphs & Shortest Path · Array, Union-Find, Graph Theory, Minimum Spanning Tree, Prim's Algorithm, Kruskal's Algorithm, Borůvka's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1584** | 🟡 Medium | Array, Union-Find, Graph Theory, Minimum Spanning Tree, Prim's Algorithm, Kruskal's Algorithm, Borůvka's Algorithm | [`Solution1584_MinCostToConnectAllPoints_Approach1.java`](./Solution1584_MinCostToConnectAllPoints_Approach1.java) · [`Solution1584_MinCostToConnectAllPoints_Approach2.java`](./Solution1584_MinCostToConnectAllPoints_Approach2.java) | [Open Problem](https://leetcode.com/problems/min-cost-to-connect-all-points/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `points` representing integer coordinates of some points on a 2D-plane, where `points[i] = [x_i, y_i]`.

The cost of connecting two points `[x_i, y_i]` and `[x_j, y_j]` is the **manhattan distance** between them: `|x_i - x_j| + |y_i - y_j|`, where `|val|` denotes the absolute value of `val`.

Return _the minimum cost to make all points connected._ All points are connected if there is **exactly one** simple path between any two points.

**Example 1:**

![](./images/lc_1584_min_cost_to_connect_all_points_img1.png)
    
    
    **Input:** points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
    **Output:** 20
    **Explanation:** 
    ![](./images/lc_1584_min_cost_to_connect_all_points_img2.png)
    We can connect the points as shown above to get the minimum cost of 20.
    Notice that there is a unique path between every pair of points.
    

**Example 2:**
    
    
    **Input:** points = [[3,12],[-2,5],[-4,1]]
    **Output:** 18
    

**Constraints:**

  * `1 <= points.length <= 1000`
  * `-10^6 <= x_i, y_i <= 10^6`
  * All pairs `(x_i, y_i)` are distinct.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Improved Prim's algorithm solution - Python, JavaScript, Java and C++ — [`Solution1584_MinCostToConnectAllPoints_Approach1.java`](./Solution1584_MinCostToConnectAllPoints_Approach1.java)

#### 📝 Explanation

**Intuition**

The main idea of this algorithm is to find the minimum cost to connect all points in a set using a greedy approach based on Prim's algorithm. It starts by selecting an arbitrary point as the initial vertex and maintains a priority queue to keep track of the minimum-cost edges to connect the vertices. The algorithm iteratively selects the edge with the smallest cost from the priority queue, adds its cost to the total minimum cost, and marks the corresponding vertex as visited. It then updates the minimum distances to the remaining unvisited vertices and adds new edges to the priority queue if they result in smaller distances. This process continues until all vertices are visited. The algorithm efficiently explores and connects vertices while minimizing the total cost of connections.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

**Prim's algorithm:**

Prim's algorithm is an algorithm for solving the optimization problem of finding the minimum spanning tree in a weighted connected graph within graph theory. A minimum spanning tree is a subset of the edges of the graph that forms a tree containing all vertices while minimizing the total weight of those edges.

**Overview of the Algorithm:**

1. Calculate the distances between each pair of points and use Prim's algorithm to form the minimum spanning tree.
2. Start from an initial point, mark it as visited, and select the point with the smallest distance among the unvisited points.
3. Calculate the distances from the selected point to the unvisited points and store them in a cache.
4. Add the minimum cost edge to the priority queue using the distances from the cache.
5. Repeat the above steps until all points are visited, and calculate the minimum cost.

**Specific Steps:**

Initial State:
- `n`: Number of points
- `min_cost`: Minimum cost (initially 0) and return value
- `visited`: A list to indicate if each point is visited (initially all False)
- `pq`: Priority queue (initially `(0, 0)` indicating starting from point 0 with cost 0)
- `cache`: Dictionary for caching distances (initially empty)

**Each Step:**

1. Pop cost and point from `pq` (start from the initial point).
2. If the point is already visited, skip this point.
3. Otherwise, mark this point as visited and add the current cost to the minimum cost.
4. Calculate distances from this point to all unvisited points and store them in the cache. Update the cache if the new distance is smaller.
5. Add the point with the smallest distance among the unvisited points to the priority queue using distances from the cache.
6. Repeat steps 3 to 5 until all points are visited.
7. Return the final minimum cost.

---

**Complexity**

**Time Complexity:**
- The code uses a priority queue (heap) to efficiently select the minimum-cost edge, and it may iterate over all points.
- The main loop runs as long as there are elements in the priority queue, which can have up to `n` elements (in the worst case).
- In each iteration of the main loop, the code performs a constant amount of work for each edge.
- Therefore, the overall time complexity of the code is O(n^2 * log(n)) due to the priority queue operations.

**Space Complexity:**
- `visited` is an array of size `n`, which requires O(n) space.
- `pq` can have up to `n` elements, which also requires O(n) space.
- `cache` is a dictionary that can store up to `n` key-value pairs, which requires O(n) space.
- Overall, the space complexity of the code is O(n).

---

**Bonus**

The above code is an improved version of the Prim's algorithm. A typical Prim's algorithm works as follows:

I believe this code is slower than the above. Because we put all distances into heap regardless of long/short distances, so we execute `while` many times.

**Python**

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/min-cost-to-connect-all-points/solutions/6280134/)_

```java
import java.util.*;

public class Solution1584_MinCostToConnectAllPoints_Approach1 {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int min_cost = 0;
        boolean[] visited = new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]); // [cost, vertex]
        Map<Integer, Integer> cache = new HashMap<>();
        pq.offer(new int[]{0, 0});

        while (!pq.isEmpty()) {
            int[] edge = pq.poll();
            int cost = edge[0];
            int u = edge[1];

            if (visited[u]) {
                continue;
            }

            visited[u] = true;
            min_cost += cost;

            for (int v = 0; v < n; v++) {
                if (!visited[v]) {
                    int dist = Math.abs(points[u][0] - points[v][0]) + Math.abs(points[u][1] - points[v][1]);
                    if (dist < cache.getOrDefault(v, Integer.MAX_VALUE)) {
                        cache.put(v, dist);
                        pq.offer(new int[]{dist, v});
                    }
                }
            }
        }

        return min_cost;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1584_MinCostToConnectAllPoints_Approach2.java`](./Solution1584_MinCostToConnectAllPoints_Approach2.java)

```java
import java.util.*;

public class Solution1584_MinCostToConnectAllPoints_Approach2 {

    // Time Complexity: O(N^2 log(N)) where N is the length of points. N^2 comes from the fact we need to find the distance between a currNode and every other node to pick the shortest distance. log(N) comes from Priority Queue
    // Space Complexity: O(N^2)
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]); // edge weight, the index of next node
        pq.offer(new int[] { 0, 0 });
        int len = points.length;
        Set<Integer> visited = new HashSet<>();
        int cost = 0;

        // When visited.size() == points.len meaning that all the nodes has been connected.
        while (visited.size() < len) {
            int[] arr = pq.poll();

            int weight = arr[0];
            int currNode = arr[1];

            if (visited.contains(currNode)) continue;

            visited.add(currNode);
            cost += weight;

            for (int nextNode = 0; nextNode < len; nextNode++) {
                if (!visited.contains(nextNode)) {
                    int nextWeight =
                        Math.abs(points[nextNode][0] - points[currNode][0]) +
                        Math.abs(points[nextNode][1] - points[currNode][1]);
                    pq.offer(new int[] { nextWeight, nextNode });
                }
            }
        }

        return cost;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1584_MinCostToConnectAllPoints_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1584_min_cost_to_connect_all_points/java/Solution1584_MinCostToConnectAllPoints_Approach1Test.java)
- [`Solution1584_MinCostToConnectAllPoints_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1584_min_cost_to_connect_all_points/java/Solution1584_MinCostToConnectAllPoints_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
