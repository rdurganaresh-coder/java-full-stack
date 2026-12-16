<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2359 — Find Closest Node to Given Two Nodes

### *Arrays, Hashing & Greedy · Depth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2359** | 🟡 Medium | Depth-First Search, Graph Theory | [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach1.java`](./Solution2359_FindClosestNodeToGivenTwoNodes_Approach1.java) · [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach2.java`](./Solution2359_FindClosestNodeToGivenTwoNodes_Approach2.java) · [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach3.java`](./Solution2359_FindClosestNodeToGivenTwoNodes_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-closest-node-to-given-two-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **directed** graph of `n` nodes numbered from `0` to `n - 1`, where each node has **at most one** outgoing edge.

The graph is represented with a given **0-indexed** array `edges` of size `n`, indicating that there is a directed edge from node `i` to node `edges[i]`. If there is no outgoing edge from `i`, then `edges[i] == -1`.

You are also given two integers `node1` and `node2`.

Return _the**index** of the node that can be reached from both _`node1` _and_`node2` _, such that the**maximum** between the distance from _`node1` _to that node, and from_`node2` _to that node is**minimized**_. If there are multiple answers, return the node with the **smallest** index, and if no possible answer exists, return `-1`.

Note that `edges` may contain cycles.

**Example 1:**

![](./images/lc_2359_find_closest_node_to_given_two_nodes_img1.png)
    
    
    **Input:** edges = [2,2,3,-1], node1 = 0, node2 = 1
    **Output:** 2
    **Explanation:** The distance from node 0 to node 2 is 1, and the distance from node 1 to node 2 is 1.
    The maximum of those two distances is 1. It can be proven that we cannot get a node with a smaller maximum distance than 1, so we return node 2.
    

**Example 2:**

![](./images/lc_2359_find_closest_node_to_given_two_nodes_img2.png)
    
    
    **Input:** edges = [1,2,-1], node1 = 0, node2 = 2
    **Output:** 2
    **Explanation:** The distance from node 0 to node 2 is 2, and the distance from node 2 to itself is 0.
    The maximum of those two distances is 2. It can be proven that we cannot get a node with a smaller maximum distance than 2, so we return node 2.
    

**Constraints:**

  * `n == edges.length`
  * `2 <= n <= 10^5`
  * `-1 <= edges[i] < n`
  * `edges[i] != i`
  * `0 <= node1, node2 < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach1.java`](./Solution2359_FindClosestNodeToGivenTwoNodes_Approach1.java)

```java
import java.util.*;

public class Solution2359_FindClosestNodeToGivenTwoNodes_Approach1 {
    public void bfs(int startNode, int[] edges, int[] dist) {
        int n = edges.length;
        Queue<Integer> q = new LinkedList<>();
        q.offer(startNode);

        Boolean[] visit = new Boolean[n];
        Arrays.fill(visit, Boolean.FALSE);
        dist[startNode] = 0;

        while (!q.isEmpty()) {
            int node = q.poll();

            if (visit[node]) {
                continue;
            }

            visit[node] = true;
            int neighbor = edges[node];
            if (neighbor != -1 && !visit[neighbor]) {
                dist[neighbor] = 1 + dist[node];
                q.offer(neighbor);
            }

        }
    }

    public int closestMeetingNode(int[] edges, int node1, int node2) {
        int n = edges.length;
        int[] dist1 = new int[n], dist2 = new int[n];
        Arrays.fill(dist1, Integer.MAX_VALUE);
        Arrays.fill(dist2, Integer.MAX_VALUE);

        bfs(node1, edges, dist1);
        bfs(node2, edges, dist2);

        int minDistNode = -1, minDistTillNow = Integer.MAX_VALUE;
        for (int currNode = 0; currNode < n; currNode++) {
            if (minDistTillNow > Math.max(dist1[currNode], dist2[currNode])) {
                minDistNode = currNode;
                minDistTillNow = Math.max(dist1[currNode], dist2[currNode]);
            }
        }

        return minDistNode;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach2.java`](./Solution2359_FindClosestNodeToGivenTwoNodes_Approach2.java)

```java
import java.util.*;

public class Solution2359_FindClosestNodeToGivenTwoNodes_Approach2 {
    public void dfs(int node, int[] edges, int[] dist, Boolean[] visit) {
        visit[node] = true;
        int neighbor = edges[node];
        if (neighbor != -1 && !visit[neighbor]) {
            dist[neighbor] = 1 + dist[node];
            dfs(neighbor, edges, dist, visit);
        }
    }

    public int closestMeetingNode(int[] edges, int node1, int node2) {
        int n = edges.length;
        int[] dist1 = new int[n], dist2 = new int[n];
        Arrays.fill(dist1, Integer.MAX_VALUE);
        Arrays.fill(dist2, Integer.MAX_VALUE);
        dist1[node1] = 0;
        dist2[node2] = 0;

        Boolean[] visit1 = new Boolean[n], visit2 = new Boolean[n];
        Arrays.fill(visit1, Boolean.FALSE);
        Arrays.fill(visit2, Boolean.FALSE);

        dfs(node1, edges, dist1, visit1);
        dfs(node2, edges, dist2, visit2);

        int minDistNode = -1, minDistTillNow = Integer.MAX_VALUE;
        for (int currNode = 0; currNode < n; currNode++) {
            if (minDistTillNow > Math.max(dist1[currNode], dist2[currNode])) {
                minDistNode = currNode;
                minDistTillNow = Math.max(dist1[currNode], dist2[currNode]);
            }
        }

        return minDistNode;
    }
}
```

### 💡 Approach 3: Double DFS |✅Step-wise Explanation [C++/Python/Java] — [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach3.java`](./Solution2359_FindClosestNodeToGivenTwoNodes_Approach3.java)

#### 📝 Explanation

**🚀 Double DFS**

- The basic approach here is that we run **two dfs's** from each node to calculate the distance to every reachable node from it.
- So for every node `i` we we look at the **maximum of these two distances** (from the dfs's) and we pick the node where that **maximum is minimized**.
- Here is a simple **4 Step Approach** for this :
**1️⃣ Step 1 → Initializing Distance Arrays**

- We initialize the two **distance arrays** to store the distances from every node `i`.

---
**2️⃣ Step 2 → DFS**

- We start walking along the edges and setting `dist[cur] = steps++` till we hit `-1` or a node that we've **already visited**.

---
**3️⃣ Step 3 → Run DFS from both nodes**

- We now run the above dfs from both nodes 1 and 2.

---
**4️⃣ Step 4 → Choosing the Best Node**

- From each index `i` for each node,
    - If both of the distances `dist1[i] >= 0` and `dist2 >= 0` then we let `maxDist` as the **best** of these 2.
    - If we find a **smaller** `maxDist` then we update our `Min_of_Max` as it tracks the **minimum out of the maximum distances**.
-

---
**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/find-closest-node-to-given-two-nodes/solutions/6794121/)_

```java
import java.util.*;

public class Solution2359_FindClosestNodeToGivenTwoNodes_Approach3 {
    private void dfs(int current, int distance, int[] edges, int[] distances) {
        while (current != -1 && distances[current] == -1) {
            distances[current] = distance++;
            current = edges[current];
        }
    }

    public int closestMeetingNode(int[] edges, int start1, int start2) {
        int res = -1, Min_Of_Max = Integer.MAX_VALUE, n = edges.length;
        int[] dist1 = new int[n], dist2 = new int[n];
        Arrays.fill(dist1, -1);
        Arrays.fill(dist2, -1);
        dfs(start1, 0, edges, dist1);
        dfs(start2, 0, edges, dist2);
        for (int i = 0; i < n; i++) {
            if (dist1[i] >= 0 && dist2[i] >= 0) {
                int maxDist = Math.max(dist1[i], dist2[i]);
                if (maxDist < Min_Of_Max) {
                    Min_Of_Max = maxDist;
                    res = i;
                }
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2359_find_closest_node_to_given_two_nodes/java/Solution2359_FindClosestNodeToGivenTwoNodes_Approach1Test.java)
- [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2359_find_closest_node_to_given_two_nodes/java/Solution2359_FindClosestNodeToGivenTwoNodes_Approach2Test.java)
- [`Solution2359_FindClosestNodeToGivenTwoNodes_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2359_find_closest_node_to_given_two_nodes/java/Solution2359_FindClosestNodeToGivenTwoNodes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
