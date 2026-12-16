<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #743 — Network Delay Time

### *Graphs & Shortest Path · Depth-First Search, Breadth-First Search, Graph Theory, Heap (Priority Queue), Shortest Path, Dijkstra's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#743** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory, Heap (Priority Queue), Shortest Path, Dijkstra's Algorithm | [`Solution0743_NetworkDelayTime_Approach1.java`](./Solution0743_NetworkDelayTime_Approach1.java) · [`Solution0743_NetworkDelayTime_Approach2.java`](./Solution0743_NetworkDelayTime_Approach2.java) · [`Solution0743_NetworkDelayTime_Approach3.java`](./Solution0743_NetworkDelayTime_Approach3.java) | [Open Problem](https://leetcode.com/problems/network-delay-time/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a network of `n` nodes, labeled from `1` to `n`. You are also given `times`, a list of travel times as directed edges `times[i] = (u_i, v_i, w_i)`, where `u_i` is the source node, `v_i` is the target node, and `w_i` is the time it takes for a signal to travel from source to target.

We will send a signal from a given node `k`. Return _the**minimum** time it takes for all the_ `n` _nodes to receive the signal_. If it is impossible for all the `n` nodes to receive the signal, return `-1`.

**Example 1:**

![](./images/lc_0743_network_delay_time_img1.png)
    
    
    **Input:** times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** times = [[1,2,1]], n = 2, k = 1
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** times = [[1,2,1]], n = 2, k = 2
    **Output:** -1
    

**Constraints:**

  * `1 <= k <= n <= 100`
  * `1 <= times.length <= 6000`
  * `times[i].length == 3`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`
  * `0 <= w_i <= 100`
  * All the pairs `(u_i, v_i)` are **unique**. (i.e., no multiple edges.)

---

## ☕ Java Solutions

### 💡 Approach 1: [Super Easy🔥] | Bellman-Ford Optimization Summary🚀 | Java, C++, Python, JavaScript — [`Solution0743_NetworkDelayTime_Approach1.java`](./Solution0743_NetworkDelayTime_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

The **Bellman-Ford algorithm** is a powerful tool for finding shortest paths from a single source. It is particularly robust because it can handle graphs with negative edge weights (unlike Dijkstra). The core concept is **Relaxation**: by checking all edges  times, we propagate the shortest distance information across the entire network. Think of it like a **water ripples** expanding from the source; each iteration allows the "water" to travel one edge further to reach all possible nodes.

---

**🚀 Approach**

1. **Distance Initialization:** We set up a `dist` array of size . We set the source  to 0 and all other potential destinations to Infinity.
2. **Iterative Relaxation:** We run a loop  times. In each pass, we look at every single edge  in our list.
* If we have already found a path to  (`dist[u] != Infinity`) and adding the weight  gives us a better path to  than what we currently have, we update `dist[v]`.

3. **Maximum Delay Calculation:** After the loops finish, the time it takes for the *last* node to receive the signal is simply the largest value in our `dist` array.
4. **Connectivity Check:** If any node still has a distance of Infinity, it means that node is isolated from the source , so we return -1.

**💻 Dry Run Illustration**

Imagine a simple line: `1 -> 2 (weight 5) -> 3 (weight 10)`.

* **Iteration 1:** We find the path to node 2: `dist[2] = 5`. If we process edge `2->3` after `1->2` in the same pass, `dist[3]` might also update to 15.
* **Iteration 2:** Ensures that even if edges were processed in the "wrong" order in pass 1, the shortest path information reaches node 3.

---

**📈 Complexity**

* **Time complexity:** *`O(N * E)`* — We perform  iterations, and in each iteration, we check all  edges.
* **Space complexity:** *`O(N)`* — We only store a single distance array of size .

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/network-delay-time/solutions/7507039/)_

```java
import java.util.*;

import java.util.Arrays;

public class Solution0743_NetworkDelayTime_Approach1 {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        // Relax edges N-1 times
        for (int i = 1; i < n; i++) {
            for (int[] edge : times) {
                int u = edge[0], v = edge[1], w = edge[2];
                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }

        int result = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            result = Math.max(result, dist[i]);
        }
        return result;
    }
}
```

### 💡 Approach 2: Clean Dijkstra Solution | C++ | Java | Python — [`Solution0743_NetworkDelayTime_Approach2.java`](./Solution0743_NetworkDelayTime_Approach2.java)

#### 📝 Explanation

**Intuition**

We need the shortest time for a signal to reach every node from the source. Since all edge weights are non-negative, Dijkstra's Algorithm efficiently computes the shortest distance to every node. The answer is the maximum of these distances, as the last node to receive the signal determines the total delay.

**Approach**

- Build an adjacency list from the given edges.
- Apply Dijkstra's Algorithm using a min-heap.
- Compute the shortest distance from the source to every node.
- If any node is unreachable, return `-1`.
- Otherwise, return the maximum distance among all nodes.

**Complexity**

- Time complexity: `O((V + E) log V)`
- Space complexity: `O(V + E)`
**Java**

**Python**

   ______
  /|_||_\`.__
 (   _    _ _\
 =`-(_)--(_)-'

_Explanation source: [original post](https://leetcode.com/problems/network-delay-time/solutions/8330361/)_

```java
import java.util.*;

public class Solution0743_NetworkDelayTime_Approach2 {
    public int networkDelayTime(int[][] times, int n, int k) {

        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj.get(u).add(new int[]{v, w});
        }

        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> a[0] - b[0]);

        int[] dist = new int[n + 1];
        Arrays.fill(dist, (int)1e9);

        dist[k] = 0;
        pq.offer(new int[]{0, k});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();
            int dis = curr[0];
            int node = curr[1];

            if (dis > dist[node]) continue;

            for (int[] it : adj.get(node)) {

                int adjNode = it[0];
                int wt = it[1];

                if (dis + wt < dist[adjNode]) {

                    dist[adjNode] = dis + wt;
                    pq.offer(new int[]{dist[adjNode], adjNode});
                }
            }
        }

        int ans = 0;

        for (int i = 1; i <= n; i++) {
            if (dist[i] == (int)1e9) return -1;
            ans = Math.max(ans, dist[i]);
        }

        return ans;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0743_NetworkDelayTime_Approach3.java`](./Solution0743_NetworkDelayTime_Approach3.java)

```java
import java.util.*;

// Bellman Ford ALgorithm
// Time Complexty (n * t) | Space Complexity O(n) where t is the length of times
public class Solution0743_NetworkDelayTime_Approach3 {

    public int networkDelayTime(int[][] times, int n, int k) {
        // initialize an array with max value of size n
        int[] paths = new int[n];
        Arrays.fill(paths, Integer.MAX_VALUE);

        paths[k - 1] = 0;

        for (int i = 0; i < n; i++) {
            // make a copy of paths
            int[] temp = new int[n];
            temp = Arrays.copyOf(paths, paths.length);

            // loop through times
            for (int j = 0; j < times.length; j++) {
                int src = times[j][0]; // source
                int tgt = times[j][1]; // target
                int time = times[j][2]; // time

                if (
                    temp[src - 1] != Integer.MAX_VALUE &&
                    temp[src - 1] + time < temp[tgt - 1]
                ) {
                    temp[tgt - 1] = temp[src - 1] + time;
                }
            }

            // set paths to temp
            paths = temp;
        }

        int result = Integer.MIN_VALUE;

        // calculate max value
        for (int i = 0; i < n; i++) {
            if (paths[i] == Integer.MAX_VALUE) {
                return -1;
            }
            result = Math.max(result, paths[i]);
        }

        // return result
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0743_NetworkDelayTime_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_0743_network_delay_time/java/Solution0743_NetworkDelayTime_Approach1Test.java)
- [`Solution0743_NetworkDelayTime_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_0743_network_delay_time/java/Solution0743_NetworkDelayTime_Approach2Test.java)
- [`Solution0743_NetworkDelayTime_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_0743_network_delay_time/java/Solution0743_NetworkDelayTime_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
