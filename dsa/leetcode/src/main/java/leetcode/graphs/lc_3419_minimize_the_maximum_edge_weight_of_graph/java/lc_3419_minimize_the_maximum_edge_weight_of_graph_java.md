<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #3419 — Minimize the Maximum Edge Weight of Graph

### *Graphs & Shortest Path · Binary Search, Depth-First Search, Breadth-First Search, Graph Theory, Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3419** | 🟡 Medium | Binary Search, Depth-First Search, Breadth-First Search, Graph Theory, Shortest Path | [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1.java`](./Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1.java) · [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2.java`](./Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2.java) · [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3.java`](./Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimize-the-maximum-edge-weight-of-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers, `n` and `threshold`, as well as a **directed** weighted graph of `n` nodes numbered from 0 to `n - 1`. The graph is represented by a **2D** integer array `edges`, where `edges[i] = [A_i, B_i, W_i]` indicates that there is an edge going from node `A_i` to node `B_i` with weight `W_i`.

You have to remove some edges from this graph (possibly **none**), so that it satisfies the following conditions:

  * Node 0 must be reachable from all other nodes.
  * The **maximum** edge weight in the resulting graph is **minimized**.
  * Each node has **at most** `threshold` outgoing edges.



Return the **minimum** possible value of the **maximum** edge weight after removing the necessary edges. If it is impossible for all conditions to be satisfied, return -1.

**Example 1:**

**Input:** n = 5, edges = [[1,0,1],[2,0,2],[3,0,1],[4,3,1],[2,1,1]], threshold = 2

**Output:** 1

**Explanation:**

![](./images/lc_3419_minimize_the_maximum_edge_weight_of_graph_img1.png)

Remove the edge `2 -> 0`. The maximum weight among the remaining edges is 1.

**Example 2:**

**Input:** n = 5, edges = [[0,1,1],[0,2,2],[0,3,1],[0,4,1],[1,2,1],[1,4,1]], threshold = 1

**Output:** -1

**Explanation:**

It is impossible to reach node 0 from node 2.

**Example 3:**

**Input:** n = 5, edges = [[1,2,1],[1,3,3],[1,4,5],[2,3,2],[3,4,2],[4,0,1]], threshold = 1

**Output:** 2

**Explanation:**

![](./images/lc_3419_minimize_the_maximum_edge_weight_of_graph_img2.png)

Remove the edges `1 -> 3` and `1 -> 4`. The maximum weight among the remaining edges is 2.

**Example 4:**

**Input:** n = 5, edges = [[1,2,1],[1,3,3],[1,4,5],[2,3,2],[4,0,1]], threshold = 1

**Output:** -1

**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= threshold <= n - 1`
  * `1 <= edges.length <= min(10^5, n * (n - 1) / 2).`
  * `edges[i].length == 3`
  * `0 <= A_i, B_i < n`
  * `A_i != B_i`
  * `1 <= W_i <= 10^6`
  * There **may be** multiple edges between a pair of nodes, but they must have unique weights.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅BFS + Binary Search (Very intuitive) | JAVA | Easy Explanation 💎 — [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1.java`](./Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1.java)

#### 📝 Explanation

Hi , Everyone this was intresting question (Out of the box) in weekly
I hope you understand the explanation!
**Points to think on**

- given constraints :
1 <= threshold <=n-1
this means that we can remove all the edges from the node
and can keep the only one edge that connects that node to the node 0
right!!
- Rather than DFS from all the nodes to reach to the node 0 we can simply do a BFS from the node 0 and try to reach all the nodes, For this we will be needing to reverse the graph
- We will go super Greedy and try to check whether the least weight edge will satisfy our conditions
- If not then we will increase the weight and again check with it

SO The intuition is that
- We will be storing the min and max weight from the edges given
- Try binary search to get the least weighted edge that will satisfy the conditions
- return the less weighted edge

Now comes how do we check whether the chosen weight satisfies the condtions

so we will set a bar 'threshold'
above this all the edges are not counted in the graph or say not included in the graph
the graph we are making will be a reverse graph

Implementing BFS from node '0' and checking whther it is possible to reach to all the nodes by checking the count

if it comes out to be true that is we are able to reach to all the nodes
then we will try to minimize the weight for more greedy solution
thus using binary search for that

Thanks!

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-maximum-edge-weight-of-graph/solutions/6279405/)_

```java
import java.util.*;

public class Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1 {
    public boolean isPossible(int n, int[][] edges, int threshold)
}
```

### 💡 Approach 2: Dijkstra - Reverse Everything  — [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2.java`](./Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Instead of ensuring all nodes in the directed graph can reach node 0, reverse the direction of the edges. This transforms the problem into checking whether node 0 can reach all other nodes.
**Approach**

<!-- Describe your approach to solving the problem. -->
maintain a variable ans to keep the track of max answer so far that you have encountered and for condition of outgoing edges on reversing it becomes incoming edges we can maintain a cnt array to keep track of it and that's it we should we good to go

**Complexity**

- Time complexity:
 O(ElogE+(E+V)logV)

- Space complexity:
O(E+V)

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-maximum-edge-weight-of-graph/solutions/6267393/)_

```java
import java.util.*;

public class Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2 {
    public int minMaxWeight(int n, int[][] e, int th) {
        List<int[]> g[] = new ArrayList[n];
        for(int i=0;i<n;i++)
            g[i]=new ArrayList<>();
        int[] cnt = new int[n];
        int[] vis = new int[n];
        for(int[] ed : e)
        {
            g[ed[1]].add(new int[]{ed[0],ed[2]});
        }
        for(int i=0;i<n;i++)
        {
            g[i].sort(Comparator.comparingInt(a -> a[1]));
        }
        int ans = 0;
        PriorityQueue<int[]> q = new PriorityQueue<>((q1,q2)->(q1[1]-q2[1]));
        q.add(new int[]{0,0});
        while(q.size() > 0)
        {
            int[] rem = q.poll();
            int node = rem[0];
            int wt = rem[1];
            if(vis[node] == 1 || cnt[node] >= th)
                continue;
            ++cnt[node];
            vis[node] = 1;
            ans = Math.max(ans,wt);
            for(int i=0;i<g[node].size();i++)
            {
                int[] nbr =  g[node].get(i);
                q.add(nbr);
            }
        }
        for(int i=0;i<n;i++)
            if(vis[i] == 0)
                return -1;
        return ans;
    }
}
```

### 💡 Approach 3: Easy understanding JAVA solution 100% beats solution  — [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3.java`](./Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity:  $$O(nlog(n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimize-the-maximum-edge-weight-of-graph/solutions/6269698/)_

```java
import java.util.*;

public class Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3 {
    public boolean possible(int w, int[][] edges, int n){
        List<List<Integer>> adj = new ArrayList<>();
        int[] visited = new int[n];
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        
        for(int[] x:edges){
            if(x[2] <= w){
                adj.get(x[1]).add(x[0]);
            }
        }

        visited[0] = 1;
        int count = 1;
        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
        while(!q.isEmpty()){
            int cur = q.poll();
            for(int x:adj.get(cur)){
                if(visited[x] == 0){
                    visited[x] = 1;
                    q.offer(x);
                    count+=1;
                }
            }
        }
        return count == n;
    }
    public int minMaxWeight(int n, int[][] edges, int threshold) {
        int min = Integer.MAX_VALUE;
        int max = 0;
        for(int[] x:edges){
            min = Math.min(min,x[2]);
            max = Math.max(max,x[2]);
        }
        int ans = -1;

        while(min <= max){
            int mid = (min+max)/2;
            if(possible(mid,edges,n)){
                ans = mid;
                max = mid-1;
            }else{
                min = mid+1;
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_3419_minimize_the_maximum_edge_weight_of_graph/java/Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach1Test.java)
- [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_3419_minimize_the_maximum_edge_weight_of_graph/java/Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach2Test.java)
- [`Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_3419_minimize_the_maximum_edge_weight_of_graph/java/Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
