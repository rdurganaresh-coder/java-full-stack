<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #3112 — Minimum Time to Visit Disappearing Nodes

### *Graphs & Shortest Path · Array, Graph Theory, Heap (Priority Queue), Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3112** | 🟡 Medium | Array, Graph Theory, Heap (Priority Queue), Shortest Path | [`Solution3112_MinimumTimeToVisitDisappearingNodes_Approach1.java`](./Solution3112_MinimumTimeToVisitDisappearingNodes_Approach1.java) · [`Solution3112_MinimumTimeToVisitDisappearingNodes_Approach2.java`](./Solution3112_MinimumTimeToVisitDisappearingNodes_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-visit-disappearing-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected graph of `n` nodes. You are given a 2D array `edges`, where `edges[i] = [u_i, v_i, length_i]` describes an edge between node `u_i` and node `v_i` with a traversal time of `length_i` units.

Additionally, you are given an array `disappear`, where `disappear[i]` denotes the time when the node `i` disappears from the graph and you won't be able to visit it.

**Note** that the graph might be _disconnected_ and might contain _multiple edges_.

Return the array `answer`, with `answer[i]` denoting the **minimum** units of time required to reach node `i` from node 0. If node `i` is **unreachable** from node 0 then `answer[i]` is `-1`.

**Example 1:**

**Input:** n = 3, edges = [[0,1,2],[1,2,1],[0,2,4]], disappear = [1,1,5]

**Output:** [0,-1,4]

**Explanation:**

![](./images/lc_3112_minimum_time_to_visit_disappearing_nodes_img1.png)

We are starting our journey from node 0, and our goal is to find the minimum time required to reach each node before it disappears.

  * For node 0, we don't need any time as it is our starting point.
  * For node 1, we need at least 2 units of time to traverse `edges[0]`. Unfortunately, it disappears at that moment, so we won't be able to visit it.
  * For node 2, we need at least 4 units of time to traverse `edges[2]`.



**Example 2:**

**Input:** n = 3, edges = [[0,1,2],[1,2,1],[0,2,4]], disappear = [1,3,5]

**Output:** [0,2,3]

**Explanation:**

![](./images/lc_3112_minimum_time_to_visit_disappearing_nodes_img2.png)

We are starting our journey from node 0, and our goal is to find the minimum time required to reach each node before it disappears.

  * For node 0, we don't need any time as it is the starting point.
  * For node 1, we need at least 2 units of time to traverse `edges[0]`.
  * For node 2, we need at least 3 units of time to traverse `edges[0]` and `edges[1]`.



**Example 3:**

**Input:** n = 2, edges = [[0,1,1]], disappear = [1,1]

**Output:** [0,-1]

**Explanation:**

Exactly when we reach node 1, it disappears.

**Constraints:**

  * `1 <= n <= 5 * 10^4`
  * `0 <= edges.length <= 10^5`
  * `edges[i] == [u_i, v_i, length_i]`
  * `0 <= u_i, v_i <= n - 1`
  * `1 <= length_i <= 10^5`
  * `disappear.length == n`
  * `1 <= disappear[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Minimum Time to Visit Disappearing Nodes: Easy Solution — [`Solution3112_MinimumTimeToVisitDisappearingNodes_Approach1.java`](./Solution3112_MinimumTimeToVisitDisappearingNodes_Approach1.java)

#### 📝 Explanation

**Minimum Time to Visit Disappearing Nodes**

**A Testcase You Can Consider For Dry Run And Creating Logic**

**If You are here After TLE**

**Intuition**

The problem is essentially a shortest path problem with an additional constraint:
each node has a "disappearance time," meaning you can only reach it before that time.
We need to compute the minimum time to reach each node starting from node `0`  or return `-1` if it's impossible.

This is similar to **Dijkstra’s algorithm**, but with an extra condition that ensures we only consider paths that arrive before the node disappears.

---

**Approach**

1. **Graph Representation**
   - Use an adjacency list to store the graph.
   - Each edge is bidirectional with a weight (travel time).

2. **Initialization**
   - Create an array `ans` to store the minimum time to reach each node.
   - Initialize all values to `Integer.MAX_VALUE`, except `ans[0] = 0` (starting node).
   - Use a priority queue (min-heap) to process nodes in order of increasing travel time.

3. **Modified Dijkstra’s Algorithm**
   - While the priority queue is not empty:
     - Pop the node with the smallest current time.
     - Skip if already visited.
     - For each neighbor:
       - Compute the new distance = current time + edge weight.
       - Check if this distance is **less than the disappearance time** of the neighbor.
       - If valid and better than the current best time, update `ans[neighbor]` and push it into the priority queue.

4. **Final Adjustment**
   - After processing, any node that still has `Integer.MAX_VALUE` means it’s unreachable.
   - Replace those with `-1`.

---

**Complexity**

- **Time Complexity:**
  - Building adjacency list: O(E)
  - Dijkstra’s algorithm: O((V + E)/log V)
  - Overall: **O((V + E)/log V)**

- **Space Complexity:** **O(V + E)**

---

**Key Insight**

The main twist compared to standard Dijkstra is the **disappearance constraint**.
We only relax edges if the arrival time is strictly less than the disappearance time of the target node.

**UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-visit-disappearing-nodes/solutions/7501918/)_

```java
import java.util.*;

public class Solution3112_MinimumTimeToVisitDisappearingNodes_Approach1 {
    public int[] minimumTime(int n, int[][] edges, int[] disappear) {
        List<List<int[]>> adj = new ArrayList<>();
        for(int i=0 ; i<n ; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] edge : edges){
            adj.get(edge[0]).add(new int[]{edge[1],edge[2]});
            adj.get(edge[1]).add(new int[]{edge[0],edge[2]});
        }
        int[] ans = new int[n];
        Arrays.fill(ans,Integer.MAX_VALUE);
        ans[0]=0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[1]-b[1]);
        pq.add(new int[]{0,0});
        boolean[] vis = new boolean[n];
        while(!pq.isEmpty()){
            int[] x = pq.poll();

            if(vis[x[0]]) continue;
            vis[x[0]] = true;
            
            for(int[] nbr : adj.get(x[0])){
                int distance = x[1]+nbr[1];
                if(distance<disappear[nbr[0]] && distance<=ans[nbr[0]]){
                    ans[nbr[0]] = distance;
                    pq.add(new int[]{nbr[0],distance});
                }
            }
        }

        for(int i=0 ; i<n ; i++){
            if(ans[i]==Integer.MAX_VALUE){
                ans[i] = -1;
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Solution avoiding TLE at 531 case || Dijkstra's || Java — [`Solution3112_MinimumTimeToVisitDisappearingNodes_Approach2.java`](./Solution3112_MinimumTimeToVisitDisappearingNodes_Approach2.java)

#### 📝 Explanation

**Intuition**

- Dijkstra's Algo
- To avoid un necessary computations,
  - If the current distance is greater than the best-known distance, skip it
  - add the nodes which does not disappeared so if ` disappear[adjnode]>adjdist+dis ` only add to priority queue.

<!-- Describe your first thoughts on how to solve this problem. -->

**Complexity**

- Time complexity:$$O((V+E) logV)$$
  - Building Graph - $$O(E)$$
  - PriorityQueue Operations - $$O((V+E) logV)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(V+E)$$
   - For adjacency List - $$O(E)$$
   - For Distance array - $$O(V)$$
   - For Priority Queue - $$O(V)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-visit-disappearing-nodes/solutions/6418665/)_

```java
import java.util.*;

class Pair{
    int node;
    int distance;
    public Pair(int node, int distance){
        this.node = node;
        this.distance = distance;
    }
}
public class Solution3112_MinimumTimeToVisitDisappearingNodes_Approach2 {
    public int[] minimumTime(int n, int[][] edges, int[] disappear) {
        //create a graph
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int [] edge : edges){
            int u = edge[0];
            int v = edge[1];
            int len = edge[2];
            adj.get(u).add(new Pair(v,len));
            adj.get(v).add(new Pair(u,len));
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b)->a.distance-b.distance);
        int [] dist = new int[n];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[0]=0;
        pq.add(new Pair(0,0));
        while(!pq.isEmpty()){
            Pair p = pq.poll();
            int dis = p.distance;
            int node = p.node;
            if(dis>dist[node])continue;
            for(Pair neighbor : adj.get(node)){
                int adjnode = neighbor.node;
                int adjdist = neighbor.distance;
                if(disappear[adjnode]>adjdist+dis&&adjdist+dis<dist[adjnode]){
                    dist[adjnode]= adjdist+dis;
                    pq.add(new Pair(adjnode,dist[adjnode]));
                }
            }
        }
        for(int i=0;i<n;i++){
            if(dist[i]>disappear[i]||dist[i]==Integer.MAX_VALUE){
                dist[i]=-1;
            }
        }
        return dist;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3112_MinimumTimeToVisitDisappearingNodes_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_3112_minimum_time_to_visit_disappearing_nodes/java/Solution3112_MinimumTimeToVisitDisappearingNodes_Approach1Test.java)
- [`Solution3112_MinimumTimeToVisitDisappearingNodes_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_3112_minimum_time_to_visit_disappearing_nodes/java/Solution3112_MinimumTimeToVisitDisappearingNodes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
