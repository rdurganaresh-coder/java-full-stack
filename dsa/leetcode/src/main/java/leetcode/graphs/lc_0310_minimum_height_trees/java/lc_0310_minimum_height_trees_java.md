<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #310 — Minimum Height Trees

### *Graphs & Shortest Path · Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#310** | 🟡 Medium | Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort | [`Solution0310_MinimumHeightTrees_Approach1.java`](./Solution0310_MinimumHeightTrees_Approach1.java) · [`Solution0310_MinimumHeightTrees_Approach2.java`](./Solution0310_MinimumHeightTrees_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-height-trees/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A tree is an undirected graph in which any two vertices are connected by  _exactly_ one path. In other words, any connected graph without simple cycles is a tree.

Given a tree of `n` nodes labelled from `0` to `n - 1`, and an array of `n - 1` `edges` where `edges[i] = [a_i, b_i]` indicates that there is an undirected edge between the two nodes `a_i` and `b_i` in the tree, you can choose any node of the tree as the root. When you select a node `x` as the root, the result tree has height `h`. Among all possible rooted trees, those with minimum height (i.e. `min(h)`) are called **minimum height trees** (MHTs).

Return _a list of all**MHTs'** root labels_. You can return the answer in **any order**.

The **height** of a rooted tree is the number of edges on the longest downward path between the root and a leaf.

**Example 1:**

![](./images/lc_0310_minimum_height_trees_img1.jpg)
    
    
    **Input:** n = 4, edges = [[1,0],[1,2],[1,3]]
    **Output:** [1]
    **Explanation:** As shown, the height of the tree is 1 when the root is the node with label 1 which is the only MHT.
    

**Example 2:**

![](./images/lc_0310_minimum_height_trees_img2.jpg)
    
    
    **Input:** n = 6, edges = [[3,0],[3,1],[3,2],[3,4],[5,4]]
    **Output:** [3,4]
    

**Constraints:**

  * `1 <= n <= 2 * 10^4`
  * `edges.length == n - 1`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * All the pairs `(a_i, b_i)` are distinct.
  * The given input is **guaranteed** to be a tree and there will be **no repeated** edges.

---

## ☕ Java Solutions

### 💡 Approach 1: 💡[ Full Explanation ] BFS - Remove Leaf Nodes — [`Solution0310_MinimumHeightTrees_Approach1.java`](./Solution0310_MinimumHeightTrees_Approach1.java)

#### 📝 Explanation

**Approach**

**Code Explanation**

**Optimised Code ( by Chat GPT )**

_Explanation source: [original post](https://leetcode.com/problems/minimum-height-trees/solutions/5060930/)_

```java
import java.util.*;

public class Solution0310_MinimumHeightTrees_Approach1 {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if(n == 1) return Collections.singletonList(0);
        
        int ind[] = new int[n];
        Map<Integer, List<Integer>> map = new HashMap();
        for(int[] edge: edges) {
            ind[edge[0]]++;
            ind[edge[1]]++;
            map.putIfAbsent(edge[0], new ArrayList());
            map.putIfAbsent(edge[1], new ArrayList());
            map.get(edge[0]).add(edge[1]);
            map.get(edge[1]).add(edge[0]);
        }

        Queue<Integer> queue = new LinkedList();
        for(int i=0;i<ind.length;i++) {
            if(ind[i] == 1) {
                queue.add(i);
            }
        }

        int processed = 0;
        while(n - processed > 2) {
            int size = queue.size();
            processed += size;
            for(int i=0;i<size;i++) {
                int poll = queue.poll();
                for(int adj: map.get(poll)) {
                    if(--ind[adj] == 1) {
                        queue.add(adj);
                    }
                }
            }
        }

        List<Integer> list = new ArrayList();
        list.addAll(queue);
        return list;
    }
}
```

### 💡 Approach 2: ✅Detailed intuitive solution | Best Explanation | Dry Run | Hinglish solution | BFS | Topo Sort — [`Solution0310_MinimumHeightTrees_Approach2.java`](./Solution0310_MinimumHeightTrees_Approach2.java)

#### 📝 Explanation

**Intuition**

**Observation 1:** Number of root nodes maximum 2 hi ho sakti hai usse zyada possible nahi hai

BUT WHY?
Think it like a mid point, Minimum Height Tree (MHT) ka matalb ek tarike se graph/tree ke mid points find karna hai, because mid point se hi graph/ tree ki height minimum milegi

Eg 1:

Eg 2:

**Observation 2:** Find root nodes by removing leaf nodes iteratively

BUT WHY?
Kyuki hume mid points find karne hai graph/tree ke isliye hum end points/leaf nodes se start karenge and iteratively unko remove karte rahenge to reach the root nodes/mid points.

**Observation 3:** Topological Sort

BUT WHY?
Indegree: number of incoming edges in a node of graph/tree

Iss problem me hum indegree ka concept use karenge, leaf nodes ki indegree hamesha 1 hogi, isko use karke hum harr iteration par leaf nodes ko identify kar skte hai and leaf nodes ke corresponding nodes ki indegree ko update kar denge kyuki leaf nodes remove ho jayegi

**Approach**

Step 1: Create adjacency list and initialize the indegree of each node

Step 2: Push all the leaf nodes in the queue

Step 3: Iteratively update the nodes by removing the leaf nodes until atmost 2 nodes are left

**Complexity**

- Time complexity: O(N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-height-trees/solutions/7484571/)_

```java
import java.util.*;

public class Solution0310_MinimumHeightTrees_Approach2 {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {

        // Edge case: single node
        if (n == 1) {
            return Arrays.asList(0);
        }

        // Adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Degree (indegree in this context)
        int[] degree = new int[n];

        // Build graph
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
            degree[u]++;
            degree[v]++;
        }

        // Queue for leaf nodes
        Queue<Integer> queue = new LinkedList<>();

        // Push all initial leaf nodes
        for (int i = 0; i < n; i++) {
            if (degree[i] == 1) {
                queue.offer(i);
            }
        }

        int nodes = n;

        // Trim leaves level by level
        while (nodes > 2) {
            int size = queue.size();
            nodes -= size;

            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                for (int neighbor : adj.get(curr)) {
                    degree[neighbor]--;

                    // If it becomes a leaf
                    if (degree[neighbor] == 1) {
                        queue.offer(neighbor);
                    }
                }
            }
        }

        // Remaining nodes are roots of MHTs
        List<Integer> ans = new ArrayList<>();
        while (!queue.isEmpty()) {
            ans.add(queue.poll());
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0310_MinimumHeightTrees_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_0310_minimum_height_trees/java/Solution0310_MinimumHeightTrees_Approach1Test.java)
- [`Solution0310_MinimumHeightTrees_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_0310_minimum_height_trees/java/Solution0310_MinimumHeightTrees_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
