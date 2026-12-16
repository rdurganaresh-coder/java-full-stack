<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2603 — Collect Coins in a Tree

### *Trees & Tries · Array, Tree, Graph Theory, Topological Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2603** | 🔴 Hard | Array, Tree, Graph Theory, Topological Sort | [`Solution2603_CollectCoinsInATree.java`](./Solution2603_CollectCoinsInATree.java) | [Open Problem](https://leetcode.com/problems/collect-coins-in-a-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exists an undirected and unrooted tree with `n` nodes indexed from `0` to `n - 1`. You are given an integer `n` and a 2D integer array edges of length `n - 1`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree. You are also given an array `coins` of size `n` where `coins[i]` can be either `0` or `1`, where `1` indicates the presence of a coin in the vertex `i`.

Initially, you choose to start at any vertex in the tree. Then, you can perform the following operations any number of times: 

  * Collect all the coins that are at a distance of at most `2` from the current vertex, or
  * Move to any adjacent vertex in the tree.



Find _the minimum number of edges you need to go through to collect all the coins and go back to the initial vertex_.

Note that if you pass an edge several times, you need to count it into the answer several times.

**Example 1:**

![](./images/lc_2603_collect_coins_in_a_tree_img1.png)
    
    
    **Input:** coins = [1,0,0,0,0,1], edges = [[0,1],[1,2],[2,3],[3,4],[4,5]]
    **Output:** 2
    **Explanation:** Start at vertex 2, collect the coin at vertex 0, move to vertex 3, collect the coin at vertex 5 then move back to vertex 2.
    

**Example 2:**

![](./images/lc_2603_collect_coins_in_a_tree_img2.png)
    
    
    **Input:** coins = [0,0,0,1,1,0,0,1], edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[5,6],[5,7]]
    **Output:** 2
    **Explanation:** Start at vertex 0, collect the coins at vertices 4 and 3, move to vertex 2,  collect the coin at vertex 7, then move back to vertex 0.
    

**Constraints:**

  * `n == coins.length`
  * `1 <= n <= 3 * 10^4`
  * `0 <= coins[i] <= 1`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple | BFS | Trim Leaves | Next Trim 2 Length Far Leaves | O(n) — [`Solution2603_CollectCoinsInATree.java`](./Solution2603_CollectCoinsInATree.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1. We only need to keep the minimal subtree that cointains all the coins
- Any leaf with no coin is useless and can be removed
2. Even in that minimal substree, because we can collect coins within distance less than equal 2, we don't need to traverse into the last two layers of leaves
3. So the problem boils down to:
- Prune away zero-coin branches
- Remove two outer layers of leaves
- Traverse all remaining edges twice (go + return)

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Build the tree with adjacency list and degree array
2. Phase 1 (Prune useless leaves)
- Use a queue to remove leaves with no coins
- After removing a leaf, if its parent becomes a leaf with no coins, remove it too (add to queue)
- Repeat until stable
3. Phase 2 (Trim two leaf levels)
- Twice, collect all current leaves (degree == 1, not removed)
- Remove them in that pass (without enqueing new leaves)
- This strips away exactly two layers
4. Count remaning nodes
- Let rem_nodes = nodes not removed
- Reamining edges = rem_nodes-1
- Answer = 2*(rem_nodes-1)

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/collect-coins-in-a-tree/solutions/7221481/)_

```java
import java.util.*;

// https://www.youtube.com/watch?v=QSHWy5rDjjo

public class Solution2603_CollectCoinsInATree {
    public int collectTheCoins(int[] coins, int[][] edges) {
        int n = coins.length;
        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        int degree[] = new int[n];

        for(int i = 0; i<n; i++)
            adjList.add(new ArrayList<Integer>());            

        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];

            adjList.get(u).add(v);
            adjList.get(v).add(u);
            degree[u]++;
            degree[v]++;
        }    

        // Phase 1: Removing the zero coin leaf nodes (cascading)
        Queue<Integer> q = new LinkedList<>();

        // If leaf node, we need to remove them
        for(int i=0; i<n; i++){
            if(degree[i] == 1 && coins[i] == 0)
                q.add(i);
        }

        // Removed nodes
        boolean removed[] = new boolean[n];

        // Remove all the leaf nodes, recursively if node becomes leaf without any coins
        while(!q.isEmpty()){
            int node = q.poll();
            removed[node] = true;

            // reduce neighbour degree, and if neighbour becomes leaf, remove them
            for(int neighbour: adjList.get(node)){
                degree[neighbour]--;

                if(degree[neighbour] == 1 && coins[neighbour] == 0)
                    q.add(neighbour);
            }
        }

        // Phase 2: Trim two layers of leaves of the remaining subtree
        // First time loop, remove leaf nodes, 2nd time loop, remove neighbours of leaf, if it has degree 1 now (only 1 node connected to it)
        for(int step = 0; step<2; step++){
            Queue<Integer> q2 = new LinkedList<>();;

            // Push all the leaf nodes with coins
            for(int i=0; i<n; i++){
                if(!removed[i] && degree[i] == 1){ // leaf nodes with coin
                    q2.add(i);
                }
            }

            while(!q2.isEmpty()){
                int node = q2.poll();
                removed[node] = true;

                for(int neighbour: adjList.get(node)){
                    if(!removed[neighbour])
                        degree[neighbour]--;   // if neighbour is not removed, reduce its degree. Check neighbour next time, if degree is 1, then remove it as well
                }
            }
        }

        int rem_nodes = 0;
        for(int i=0; i<n; i++)
            if(!removed[i])
                rem_nodes++;
            
        return Math.max(0, (rem_nodes-1)*2);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2603_CollectCoinsInATreeTest.java`](../../../../../../test/java/leetcode/trees/lc_2603_collect_coins_in_a_tree/java/Solution2603_CollectCoinsInATreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
