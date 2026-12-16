<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1514 — Path with Maximum Probability

### *Graphs & Shortest Path · Array, Graph Theory, Heap (Priority Queue), Shortest Path, Dijkstra's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1514** | 🟡 Medium | Array, Graph Theory, Heap (Priority Queue), Shortest Path, Dijkstra's Algorithm | [`Solution1514_PathWithMaximumProbability_Approach1.java`](./Solution1514_PathWithMaximumProbability_Approach1.java) · [`Solution1514_PathWithMaximumProbability_Approach2.java`](./Solution1514_PathWithMaximumProbability_Approach2.java) · [`Solution1514_PathWithMaximumProbability_Approach3.java`](./Solution1514_PathWithMaximumProbability_Approach3.java) | [Open Problem](https://leetcode.com/problems/path-with-maximum-probability/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an undirected weighted graph of `n` nodes (0-indexed), represented by an edge list where `edges[i] = [a, b]` is an undirected edge connecting the nodes `a` and `b` with a probability of success of traversing that edge `succProb[i]`.

Given two nodes `start` and `end`, find the path with the maximum probability of success to go from `start` to `end` and return its success probability.

If there is no path from `start` to `end`, **return 0**. Your answer will be accepted if it differs from the correct answer by at most **1e-5**.

**Example 1:**

**![](./images/lc_1514_path_with_maximum_probability_img1.png)**
    
    
    **Input:** n = 3, edges = [[0,1],[1,2],[0,2]], succProb = [0.5,0.5,0.2], start = 0, end = 2
    **Output:** 0.25000
    **Explanation:** There are two paths from start to end, one having a probability of success = 0.2 and the other has 0.5 * 0.5 = 0.25.
    

**Example 2:**

**![](./images/lc_1514_path_with_maximum_probability_img2.png)**
    
    
    **Input:** n = 3, edges = [[0,1],[1,2],[0,2]], succProb = [0.5,0.5,0.3], start = 0, end = 2
    **Output:** 0.30000
    

**Example 3:**

**![](./images/lc_1514_path_with_maximum_probability_img3.png)**
    
    
    **Input:** n = 3, edges = [[0,1]], succProb = [0.5], start = 0, end = 2
    **Output:** 0.00000
    **Explanation:** There is no path between 0 and 2.
    

**Constraints:**

  * `2 <= n <= 10^4`
  * `0 <= start, end < n`
  * `start != end`
  * `0 <= a, b < n`
  * `a != b`
  * `0 <= succProb.length == edges.length <= 2*10^4`
  * `0 <= succProb[i] <= 1`
  * There is at most one edge between every two nodes.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1514_PathWithMaximumProbability_Approach1.java`](./Solution1514_PathWithMaximumProbability_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Update:**

**Q & A**
`Q1`: Why negative weights can be used in Dijkstra\'s algorithm here in Python 3 code? I thought it\'s not allowed.
`A1`: Excellent question, negative weight is used ONLY in `heapq` to order its priority by reversed weight order. In fact, when calculating Prob., we still use positive value `-prob`.

----

`Q2`: Why Belman Ford actually works when vertices and edges can be as large as `10000` and `20000`, respectively? If algo is `O(n * E)` it would be at least `200 000 000` operations, which is too much.
`A2`:  - credit to **@Binga45**: `O(n * E)` is a very loose upper bound, and the code actually prunes enough branches to make itself run fast; Specifically, the bellman ford code won\'t add already visited vertices in most of the scenarios as we are enforcing below condition before adding to the queue.

So, let\'s imagine an edge v-t and the probability connecting them to be 1. We have visited `v `and based on probability p[v], we updated p[t] also to the same value as p[v] as the edge connecting them has a prob of 1. Now, when we add `t` to the queue, we won\'t revisit the already visited neighbor v as p[t] * 1 is not > p[v].

The only exception to the above scenario is when we have another vertex `u` in the same level(depth) as `v` with a p[u] > p[v] and probability of edge u-t is 1. Then, we will revisit `v` from `t`, because in this scenario, p[t] * 1 > p[v] as p[t] is updated by `u` vertex. -- credit to **@Binga45**

----

`Q3`: Isn\'t this problem similar to Finding longest path in undirected graph which is a NP hard problem - [Longest Path Problem](https://en.m.wikipedia.org/wiki/Longest_path_problem) ?

`A3`: The problem says: "...Given two nodes `start` and `end`, ...". Therefore, it is similar to [Shortest Path Problem](https://en.m.wikipedia.org/wiki/Shortest_path_problem). In contrast, in [Longest Path Problem](https://en.m.wikipedia.org/wiki/Longest_path_problem) neither `start` nor `end` is specified. Hence it is very different from this problem.

**@stslxg** provids the following perspicacious insight:

You can transform this problem into a shortest path problem by taking - log of each edge.
That is, if the prob on edge (u, v) is x in (0,1), we change it into - log x, which is in (0, +infinity).
Then the problem of finding the max prob path is becoming the problem of finding the shortest path in a graph with non-negative weights.

----

*Q4:* Why did you choose to use `Map.computeIfAbsent(key, mappingFunction)` in Java codes?
*A4:* Just for simplicity. In fact, we could use the following two line codes

to replace

for more details of `Map.computeIfAbsent(key, mappingFunction)`, plesase refer to
https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/Map.html#computeIfAbsent(K,java.util.function.Function)

**End of Q & A.**

----

In case you are NOT familiar with Bellman Ford and Dijkstra\'s algorithm, the following links are excellent materials for you to learn:

**Bellman Ford algorithm:**
https://algs4.cs.princeton.edu/44sp/
https://algs4.cs.princeton.edu/44sp/BellmanFordSP.java.html
https://web.stanford.edu/class/archive/cs/cs161/cs161.1168/lecture14.pdf
https://en.wikipedia.org/wiki/Bellman%E2%80%93Ford_algorithm
https://www.geeks for geeks.org/bellman-ford-algorithm-dp-23/(remove the 2 spaces among the links to make it valid)

**Dijkstra\'s algorithm:**
https://algs4.cs.princeton.edu/44sp/
https://algs4.cs.princeton.edu/44sp/DijkstraSP.java.html
https://en.wikipedia.org/wiki/Dijkstra%27s_algorithm
https://www.geeks for geeks.org/dijkstras-shortest-path-algorithm-greedy-algo-7/ (remove the 2 spaces among the links to make it valid)

Similar problems:

[407. Trapping Rain Water II](https://leetcode.com/problems/trapping-rain-water-ii)
[499. The Maze III](https://leetcode.com/problems/the-maze-iii)
[505. The Maze II](https://leetcode.com/problems/the-maze-ii)
[743. Network Delay Time](https://leetcode.com/problems/network-delay-time/)
[778. Swim in Rising Water](https://leetcode.com/problems/swim-in-rising-water/description/)
[787. Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/)
[1102. Path With Maximum Minimum Value](https://leetcode.com/problems/path-with-maximum-minimum-value) **Premium**
[1514. Path with Maximum Probability](https://leetcode.com/problems/path-with-maximum-probability/discuss/731767/JavaPython-3-2-codes%3A-Bellman-Ford-and-Dijkstra\'s-algorithm-w-brief-explanation-and-analysis.)
[1631. Path With Minimum Effort](https://leetcode.com/problems/path-with-minimum-effort/discuss/909002/JavaPython-3-3-codes%3A-Binary-Search-Bellman-Ford-and-Dijkstra-w-brief-explanation-and-analysis.)
[2290. Minimum Obstacle Removal to Reach Corner](https://leetcode.com/problems/minimum-obstacle-removal-to-reach-corner/discuss/2085640/JavaPython-3-Shortest-Path-w-brief-explanation-and-analysis.)

----

**Note:** It is necessary to build a graph in order to quickly locate relevant edges for a specific vertex; otherwise, it would cost too much time, say O(E), to search the input `edges` all way for even one vertex.

----
**Bellman Ford:**
1. Initialize all vertices probabilities as `0`, except `start`, which is `1`;
2. Use BFS to traverse all reachable vertices from `start`, update the corresponding probilities whenever we can have a higher probability; otherwise, ignore that vertex; *Note: when forwarding one step, multiply the corresponding `succProb` value with the probaboility of current vertex;*
3. Repeat 2 till all probabilities reach their maximum values.
4. Return the probability of `end` as solution.

**Analysis:**
Time: O(n * E), space: O(n + E), where E =  edges.length.

----

**Dijkstra:**
1. Initialize all vertices probabilities as `0`, except `start`, which is `1`;
2. Put all currently reachable vertices into a Priority Queue/heap, priority ordered by the corresponding current probability, REVERSELY;
3. Whenever popped out a vertex with currently highest probability, check if it is the `end` vertex; If yes, we have already found the solution; otherwise, traverse all its neighbors to update neighbors\' probabilities if necessary; *Note: when forwarding one step, multiply the corresponding `succProb` value with the probaboility of current vertex.*
4. Repeat 2 & 3 to find the max probability for `end`; If can NOT, return `0.0d`.

**Analysis:**
Time: O((n + E) * logE), space: O(n + E), where E =  edges.length.

_Explanation source: [original post](https://leetcode.com/problems/path-with-maximum-probability/solutions/731767/)_

```java
import java.util.*;

public class Solution1514_PathWithMaximumProbability_Approach1 {

    public double maxProbability(
        int n,
        int[][] edges,
        double[] succProb,
        int start,
        int end
    ) {
        double[] maxProb = new double[n];
        maxProb[start] = 1.0;

        for (int i = 0; i < n - 1; i++) {
            boolean hasUpdate = false;
            for (int j = 0; j < edges.length; j++) {
                int u = edges[j][0];
                int v = edges[j][1];
                double pathProb = succProb[j];
                if (maxProb[u] * pathProb > maxProb[v]) {
                    maxProb[v] = maxProb[u] * pathProb;
                    hasUpdate = true;
                }
                if (maxProb[v] * pathProb > maxProb[u]) {
                    maxProb[u] = maxProb[v] * pathProb;
                    hasUpdate = true;
                }
            }
            if (!hasUpdate) {
                break;
            }
        }

        return maxProb[end];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1514_PathWithMaximumProbability_Approach2.java`](./Solution1514_PathWithMaximumProbability_Approach2.java)

```java
import java.util.*;

public class Solution1514_PathWithMaximumProbability_Approach2 {

    public double maxProbability(
        int n,
        int[][] edges,
        double[] succProb,
        int start,
        int end
    ) {
        Map<Integer, List<Pair<Integer, Double>>> graph = new HashMap<>();
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0], v = edges[i][1];
            double pathProb = succProb[i];
            graph
                .computeIfAbsent(u, k -> new ArrayList<>())
                .add(new Pair<>(v, pathProb));
            graph
                .computeIfAbsent(v, k -> new ArrayList<>())
                .add(new Pair<>(u, pathProb));
        }

        double[] maxProb = new double[n];
        maxProb[start] = 1d;

        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        while (!queue.isEmpty()) {
            int curNode = queue.poll();
            for (Pair<Integer, Double> neighbor : graph.getOrDefault(
                curNode,
                new ArrayList<>()
            )) {
                int nxtNode = neighbor.getKey();
                double pathProb = neighbor.getValue();

                // Only update maxProb[nxtNode] if the current path increases
                // the probability of reach nxtNode.
                if (maxProb[curNode] * pathProb > maxProb[nxtNode]) {
                    maxProb[nxtNode] = maxProb[curNode] * pathProb;
                    queue.offer(nxtNode);
                }
            }
        }

        return maxProb[end];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1514_PathWithMaximumProbability_Approach3.java`](./Solution1514_PathWithMaximumProbability_Approach3.java)

```java
import java.util.*;

public class Solution1514_PathWithMaximumProbability_Approach3 {

    public double maxProbability(
        int n,
        int[][] edges,
        double[] succProb,
        int start,
        int end
    ) {
        Map<Integer, List<Pair<Integer, Double>>> graph = new HashMap<>();
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0], v = edges[i][1];
            double pathProb = succProb[i];
            graph
                .computeIfAbsent(u, k -> new ArrayList<>())
                .add(new Pair<>(v, pathProb));
            graph
                .computeIfAbsent(v, k -> new ArrayList<>())
                .add(new Pair<>(u, pathProb));
        }

        double[] maxProb = new double[n];
        maxProb[start] = 1d;

        PriorityQueue<Pair<Double, Integer>> pq = new PriorityQueue<>((a, b) ->
            -Double.compare(a.getKey(), b.getKey())
        );
        pq.add(new Pair<>(1.0, start));
        while (!pq.isEmpty()) {
            Pair<Double, Integer> cur = pq.poll();
            double curProb = cur.getKey();
            int curNode = cur.getValue();
            if (curNode == end) {
                return curProb;
            }
            if (graph.containsKey(curNode)) { // Check if the node has been processed
                for (Pair<Integer, Double> nxt : graph.getOrDefault(
                    curNode,
                    new ArrayList<>()
                )) {
                    int nxtNode = nxt.getKey();
                    double pathProb = nxt.getValue();
                    if (curProb * pathProb > maxProb[nxtNode]) {
                        maxProb[nxtNode] = curProb * pathProb;
                        pq.add(new Pair<>(maxProb[nxtNode], nxtNode));
                    }
                }
                graph.remove(curNode); // Clear the adjacency list by removing the entry
            }
        }

        return 0d;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1514_PathWithMaximumProbability_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1514_path_with_maximum_probability/java/Solution1514_PathWithMaximumProbability_Approach1Test.java)
- [`Solution1514_PathWithMaximumProbability_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1514_path_with_maximum_probability/java/Solution1514_PathWithMaximumProbability_Approach2Test.java)
- [`Solution1514_PathWithMaximumProbability_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_1514_path_with_maximum_probability/java/Solution1514_PathWithMaximumProbability_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
