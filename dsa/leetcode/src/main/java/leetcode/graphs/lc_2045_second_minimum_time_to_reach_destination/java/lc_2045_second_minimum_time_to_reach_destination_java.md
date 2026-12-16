<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2045 — Second Minimum Time to Reach Destination

### *Graphs & Shortest Path · Breadth-First Search, Graph Theory, Shortest Path, Dijkstra's Algorithm, K Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2045** | 🔴 Hard | Breadth-First Search, Graph Theory, Shortest Path, Dijkstra's Algorithm, K Shortest Path | [`Solution2045_SecondMinimumTimeToReachDestination_Approach1.java`](./Solution2045_SecondMinimumTimeToReachDestination_Approach1.java) · [`Solution2045_SecondMinimumTimeToReachDestination_Approach2.java`](./Solution2045_SecondMinimumTimeToReachDestination_Approach2.java) | [Open Problem](https://leetcode.com/problems/second-minimum-time-to-reach-destination/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A city is represented as a **bi-directional connected** graph with `n` vertices where each vertex is labeled from `1` to `n` (**inclusive**). The edges in the graph are represented as a 2D integer array `edges`, where each `edges[i] = [u_i, v_i]` denotes a bi-directional edge between vertex `u_i` and vertex `v_i`. Every vertex pair is connected by **at most one** edge, and no vertex has an edge to itself. The time taken to traverse any edge is `time` minutes.

Each vertex has a traffic signal which changes its color from **green** to **red** and vice versa every `change` minutes. All signals change **at the same time**. You can enter a vertex at **any time** , but can leave a vertex **only when the signal is green**. You **cannot wait** at a vertex if the signal is **green**.

The **second minimum value** is defined as the smallest value**strictly larger** than the minimum value.

  * For example the second minimum value of `[2, 3, 4]` is `3`, and the second minimum value of `[2, 2, 4]` is `4`.



Given `n`, `edges`, `time`, and `change`, return _the**second minimum time** it will take to go from vertex _`1` _to vertex_`n`.

**Notes:**

  * You can go through any vertex **any** number of times, **including** `1` and `n`.
  * You can assume that when the journey **starts** , all signals have just turned **green**.



**Example 1:**

![](./images/lc_2045_second_minimum_time_to_reach_destination_img1.png) ![](./images/lc_2045_second_minimum_time_to_reach_destination_img2.png)
    
    
    **Input:** n = 5, edges = [[1,2],[1,3],[1,4],[3,4],[4,5]], time = 3, change = 5
    **Output:** 13
    **Explanation:**
    The figure on the left shows the given graph.
    The blue path in the figure on the right is the minimum time path.
    The time taken is:
    - Start at 1, time elapsed=0
    - 1 -> 4: 3 minutes, time elapsed=3
    - 4 -> 5: 3 minutes, time elapsed=6
    Hence the minimum time needed is 6 minutes.
    
    The red path shows the path to get the second minimum time.
    - Start at 1, time elapsed=0
    - 1 -> 3: 3 minutes, time elapsed=3
    - 3 -> 4: 3 minutes, time elapsed=6
    - Wait at 4 for 4 minutes, time elapsed=10
    - 4 -> 5: 3 minutes, time elapsed=13
    Hence the second minimum time is 13 minutes.      
    

**Example 2:**

![](./images/lc_2045_second_minimum_time_to_reach_destination_img3.png)
    
    
    **Input:** n = 2, edges = [[1,2]], time = 3, change = 2
    **Output:** 11
    **Explanation:**
    The minimum time path is 1 -> 2 with time = 3 minutes.
    The second minimum time path is 1 -> 2 -> 1 -> 2 with time = 11 minutes.

**Constraints:**

  * `2 <= n <= 10^4`
  * `n - 1 <= edges.length <= min(2 * 10^4, n * (n - 1) / 2)`
  * `edges[i].length == 2`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`
  * There are no duplicate edges.
  * Each vertex can be reached directly or indirectly from every other vertex.
  * `1 <= time, change <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2045_SecondMinimumTimeToReachDestination_Approach1.java`](./Solution2045_SecondMinimumTimeToReachDestination_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Since the transition time is the same, and all nodes change the light at the same time, we can talk in terms of the number of steps.

> `change` and `time` does not affect the algorithm, so we calculate time it in the end (`stepsTime`).

> Update: since the time is the same for the same number of steps, we do not need Dijkstra. I updated the solution below; I posted the original Dijkstra-based solution in the comments for your referece.

If the minimum number of steps is `n`, then the second minimum time is either `n + 1` (we take a detour) or `n + 2` (we go back-and-forth once).

We can run BFS, but if we go back-and-forth, the number of paths will get too large (TLE). So, we will only allow going through the node again if the number of steps is the same or one step more than the first time (`minSteps`).

If we find the second best time, we have `n + 1` situation. If not, we add two more steps to the best time (`n + 2`).

Few optimizations:
- Our heap can have duplicates, so we remove them first.
- If the current step is larger than `minSteps[n] + 1`, we should not continue - it\'s `n + 2` case.

**C++**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/second-minimum-time-to-reach-destination/solutions/1525154/)_

```java
import java.util.*;

public class Solution2045_SecondMinimumTimeToReachDestination_Approach1 {

    public int secondMinimum(int n, int[][] edges, int time, int change) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int[] edge : edges) {
            int a = edge[0], b = edge[1];
            adj.computeIfAbsent(a, value -> new ArrayList<Integer>()).add(b);
            adj.computeIfAbsent(b, value -> new ArrayList<Integer>()).add(a);
        }
        int[] dist1 = new int[n + 1], dist2 = new int[n + 1], freq = new int[n +
        1];
        // dist1[i] stores the minimum time taken to reach node i from node 1. dist2[i]
        // stores the second minimum time taken to reach node from node 1. freq[i] stores
        // the number of times a node is popped out of the heap.
        for (int i = 1; i <= n; i++) {
            dist1[i] = dist2[i] = Integer.MAX_VALUE;
            freq[i] = 0;
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> (a[1] - b[1]));
        pq.offer(new int[] { 1, 0 });
        dist1[1] = 0;

        while (!pq.isEmpty()) {
            int[] temp = pq.poll();
            int node = temp[0];
            int time_taken = temp[1];

            freq[node]++;

            // If the node is being visited for the second time and is 'n', return the
            // answer.
            if (freq[node] == 2 && node == n) return time_taken;
            // If the current light is red, wait till the path turns green.
            if ((time_taken / change) % 2 == 1) time_taken = change *
                (time_taken / change + 1) +
            time;
            else time_taken = time_taken + time;

            if (!adj.containsKey(node)) continue;
            for (int neighbor : adj.get(node)) {
                // Ignore nodes that have already popped out twice, we are not interested in
                // visiting them again.
                if (freq[neighbor] == 2) continue;

                // Update dist1 if it's more than the current time_taken and store its value in
                // dist2 since that becomes the second minimum value now.
                if (dist1[neighbor] > time_taken) {
                    dist2[neighbor] = dist1[neighbor];
                    dist1[neighbor] = time_taken;
                    pq.offer(new int[] { neighbor, time_taken });
                } else if (
                    dist2[neighbor] > time_taken &&
                    dist1[neighbor] != time_taken
                ) {
                    dist2[neighbor] = time_taken;
                    pq.offer(new int[] { neighbor, time_taken });
                }
            }
        }
        return 0;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2045_SecondMinimumTimeToReachDestination_Approach2.java`](./Solution2045_SecondMinimumTimeToReachDestination_Approach2.java)

```java
import java.util.*;

public class Solution2045_SecondMinimumTimeToReachDestination_Approach2 {

    public int secondMinimum(int n, int[][] edges, int time, int change) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int[] edge : edges) {
            int a = edge[0], b = edge[1];
            adj.computeIfAbsent(a, value -> new ArrayList<Integer>()).add(b);
            adj.computeIfAbsent(b, value -> new ArrayList<Integer>()).add(a);
        }
        int[] dist1 = new int[n + 1], dist2 = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dist1[i] = dist2[i] = -1;
        }
        Queue<int[]> queue = new LinkedList<>();
        // Start with node 1, with its minimum distance.
        queue.offer(new int[] { 1, 1 });
        dist1[1] = 0;

        while (!queue.isEmpty()) {
            int[] temp = queue.poll();
            int node = temp[0];
            int freq = temp[1];

            int timeTaken = freq == 1 ? dist1[node] : dist2[node];
            // If the time_taken falls under the red bracket, wait till the path turns
            // green.
            if ((timeTaken / change) % 2 == 1) {
                timeTaken = change * (timeTaken / change + 1) + time;
            } else {
                timeTaken = timeTaken + time;
            }

            for (int neighbor : adj.get(node)) {
                if (dist1[neighbor] == -1) {
                    dist1[neighbor] = timeTaken;
                    queue.offer(new int[] { neighbor, 1 });
                } else if (
                    dist2[neighbor] == -1 && dist1[neighbor] != timeTaken
                ) {
                    if (neighbor == n) return timeTaken;
                    dist2[neighbor] = timeTaken;
                    queue.offer(new int[] { neighbor, 2 });
                }
            }
        }
        return 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2045_SecondMinimumTimeToReachDestination_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2045_second_minimum_time_to_reach_destination/java/Solution2045_SecondMinimumTimeToReachDestination_Approach1Test.java)
- [`Solution2045_SecondMinimumTimeToReachDestination_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2045_second_minimum_time_to_reach_destination/java/Solution2045_SecondMinimumTimeToReachDestination_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
