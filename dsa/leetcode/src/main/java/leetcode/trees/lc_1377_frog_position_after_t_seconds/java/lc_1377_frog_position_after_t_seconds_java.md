<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1377 — Frog Position After T Seconds

### *Trees & Tries · Tree, Depth-First Search, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1377** | 🔴 Hard | Tree, Depth-First Search, Breadth-First Search, Graph Theory | [`Solution1377_FrogPositionAfterTSeconds_Approach1.java`](./Solution1377_FrogPositionAfterTSeconds_Approach1.java) · [`Solution1377_FrogPositionAfterTSeconds_Approach2.java`](./Solution1377_FrogPositionAfterTSeconds_Approach2.java) | [Open Problem](https://leetcode.com/problems/frog-position-after-t-seconds/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an undirected tree consisting of `n` vertices numbered from `1` to `n`. A frog starts jumping from **vertex 1**. In one second, the frog jumps from its current vertex to another **unvisited** vertex if they are directly connected. The frog can not jump back to a visited vertex. In case the frog can jump to several vertices, it jumps randomly to one of them with the same probability. Otherwise, when the frog can not jump to any unvisited vertex, it jumps forever on the same vertex.

The edges of the undirected tree are given in the array `edges`, where `edges[i] = [a_i, b_i]` means that exists an edge connecting the vertices `a_i` and `b_i`.

_Return the probability that after`t` seconds the frog is on the vertex `target`. _Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**

![](./images/lc_1377_frog_position_after_t_seconds_img1.jpg)
    
    
    **Input:** n = 7, edges = [[1,2],[1,3],[1,7],[2,4],[2,6],[3,5]], t = 2, target = 4
    **Output:** 0.16666666666666666 
    **Explanation:** The figure above shows the given graph. The frog starts at vertex 1, jumping with 1/3 probability to the vertex 2 after **second 1** and then jumping with 1/2 probability to vertex 4 after **second 2**. Thus the probability for the frog is on the vertex 4 after 2 seconds is 1/3 * 1/2 = 1/6 = 0.16666666666666666. 
    

**Example 2:**

**![](./images/lc_1377_frog_position_after_t_seconds_img2.jpg)**
    
    
    **Input:** n = 7, edges = [[1,2],[1,3],[1,7],[2,4],[2,6],[3,5]], t = 1, target = 7
    **Output:** 0.3333333333333333
    **Explanation:** The figure above shows the given graph. The frog starts at vertex 1, jumping with 1/3 = 0.3333333333333333 probability to the vertex 7 after **second 1**. 
    

**Constraints:**

  * `1 <= n <= 100`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `1 <= a_i, b_i <= n`
  * `1 <= t <= 50`
  * `1 <= target <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Java Efficient Solution | Easy to Understand | Beats 99.21% — [`Solution1377_FrogPositionAfterTSeconds_Approach1.java`](./Solution1377_FrogPositionAfterTSeconds_Approach1.java)

#### 📝 Explanation

**Intuition**

DFS with Parent Tracking: probability of frog that after t seconds frog is on the vertex target
**Approach**

DFS approach leverages the tree structure (no cycles) to:

- Explore all paths from root to leaves
- check if time > t
- visit the curr node
- check the unVisited count
- check if curr node is target
- check if unVisitedCount == 0 i.e no neighbor exists
- if neighbors exisits, explore the unVisited vertices
- Calculate probability as product of branch probabilities
- Combine results from all branches
- Handle leaf nodes specially (frog can stay)

EXAMPLE:
For input: n=7, edges=[[1,2],[1,3],[1,7],[2,4],[2,6],[3,5]], t=2, target=4

1. Start at node 1 with prob = 1.0
2. At t=0: at node 1, has 3 children (2,3,7)
3. Each child gets prob = 1/3
4. At t=1: reach node 4 with prob = 1/3
5. At t=2: node 4 is a leaf (no unvisited neighbors), stays with 1/2 probability
6. Final probability = 1/3 * 1/2 ≈ 0.1666

**Complexity**

- Time complexity: O(n) where n is number of nodes

- Space complexity: O(n) for graph + recursion stack

_Explanation source: [original post](https://leetcode.com/problems/frog-position-after-t-seconds/solutions/7722046/)_

```java
import java.util.*;

public class Solution1377_FrogPositionAfterTSeconds_Approach1 {
    private double result = 0.0;    
    public double frogPosition(int n, int[][] edges, int t, int target) {
        List<Integer>[] graph= new ArrayList[n+1];
        for(int i=0;i<=n;i++){
            graph[i] = new ArrayList<>();
        }
        for(int[] edge: edges){
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }

        boolean[] visited = new boolean[n+1];
        dfs(1, graph, t, 0, target, 1.0, visited);
        return result;
    }

    public void dfs(int node, List<Integer>[] graph, int t, int time, int target, double prob, boolean[] visited){
        //1. if time > t
        if(time > t) return;
        
        //2. visit the curr node
        visited[node] = true;

        //3. check the unVisited count
        int unVisitedCount = 0;
        for(int i: graph[node]){
            if(!visited[i]){
                unVisitedCount++;
            }
        }

        //4. check if curr node is target
        if(node == target){
            if(time == t || unVisitedCount == 0){
                result = prob;
            }
            return;
        }

        //5. check if unVisitedCount == 0 i.e no neighbor exists
        if(unVisitedCount == 0){
            return;
        }

        //6. now, explore the unVisited vertices
        for(int i: graph[node]){
            if(!visited[i]){
                dfs(i, graph, t, time+1, target, prob / unVisitedCount, visited);
            }
        }
    }
}
```

### 💡 Approach 2: Easy Approach and Easy to understand (Beat 80%) 😊😊 — [`Solution1377_FrogPositionAfterTSeconds_Approach2.java`](./Solution1377_FrogPositionAfterTSeconds_Approach2.java)

#### 📝 Explanation

**🐸 Intuition**

The graph given in the problem is a tree, which means there is exactly one unique path from node 1 to any other node (including target).
Since the frog never revisits a vertex, the only possible way for the frog to reach target is by following this unique path.

So instead of simulating all probabilities, we can:

1. Check whether the frog can reach and stay at the target within t seconds
2. Extract the unique path from node 1 to target
3. Compute the probability by multiplying the chances at each step along this path

**🧠 Key Observations**

1. Unique path in a tree
There is only one simple path from 1 → target. If the frog reaches target, it must follow this path.

2. Frog must keep jumping if possible
If the frog reaches target early but still has unvisited neighbors, it will leave.
The frog stays at target only if:
    * time == 0, or
    * target is a leaf node (no unvisited neighbors)

3. Probability depends only on branching choices along the path
    * At node 1, the frog can choose among all neighbors
    * At other nodes, one neighbor is the parent (already visited), so choices = degree − 1

**🚀 Approach**

* Step 1: Build the tree
Create an adjacency list from the given edges.

* Step 2: DFS to validate reachability and collect the path
Use DFS starting from node 1 with remaining time t.
    * Track visited nodes to avoid revisits
    * Maintain the current path
    * If we reach:
        * target at time == 0, OR
        * target early and it is a leaf
            → store the path as a valid one

    If no valid path exists, return 0.

* Step 3: Calculate probability along the path
For each node in the stored path:
    * If node is 1 → probability = 1 / degree
    * Else (non-root) → probability = 1 / (degree − 1)
    * Skip target because the frog does not jump further
Multiply probabilities along the path to get the final answer.

**⏱️ Complexity**

* Time Complexity: O(n)
* Space Complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/frog-position-after-t-seconds/solutions/7415004/)_

```java
import java.util.*;

public class Solution1377_FrogPositionAfterTSeconds_Approach2 {
    ArrayList<Integer>[] adj;
    Set<Integer> path;
    public double frogPosition(int n, int[][] edges, int t, int target) {
        path = new HashSet<>();
        adj = new ArrayList[n+1];
        for(int i = 0;i <= n;i++) adj[i] = new ArrayList<>();
        for(int[] edge: edges){
            adj[edge[0]].add(edge[1]);
            adj[edge[1]].add(edge[0]);
        }

        boolean[] visit = new boolean[n+1];
        frogMoveCal(1, t, target, visit, new HashSet<>());
        if(path.isEmpty()) return 0;
        else{
            double ans = 1;
            for(int ele: path){
                int sz = adj[ele].size();
                if(sz == 0 || ele == target) continue;
                if(ele == 1) ans *= ((double) 1 /sz);
                else ans *= ((double) 1 / (sz-1));
            }
            return ans;
        }
    }
    public void frogMoveCal(int node, int time, int target, boolean[] visit, Set<Integer> curPath){
        if(time == 0){
            if(node == target){
                curPath.add(node);
                path = new HashSet<>(curPath);
                curPath.remove(node);
            }
            return;
        }
        int sz = adj[node].size();
        if(node == target){
            if((sz == 1 && node != 1) || sz == 0){
                curPath.add(node);
                path = new HashSet<>(curPath);
                curPath.remove(node);
            }
            return;
        }
        visit[node] = true;
        curPath.add(node);
        for(int nxt: adj[node]){
            if(!visit[nxt]){
                frogMoveCal(nxt, time-1, target, visit, curPath);
            }
        }
        curPath.remove(node);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1377_FrogPositionAfterTSeconds_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1377_frog_position_after_t_seconds/java/Solution1377_FrogPositionAfterTSeconds_Approach1Test.java)
- [`Solution1377_FrogPositionAfterTSeconds_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1377_frog_position_after_t_seconds/java/Solution1377_FrogPositionAfterTSeconds_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
