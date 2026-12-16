<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1719 — Number Of Ways To Reconstruct A Tree

### *Trees & Tries · Array, Hash Table, Tree, Graph Theory, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1719** | 🔴 Hard | Array, Hash Table, Tree, Graph Theory, Simulation | [`Solution1719_NumberOfWaysToReconstructATree_Approach1.java`](./Solution1719_NumberOfWaysToReconstructATree_Approach1.java) · [`Solution1719_NumberOfWaysToReconstructATree_Approach2.java`](./Solution1719_NumberOfWaysToReconstructATree_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-reconstruct-a-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `pairs`, where `pairs[i] = [x_i, y_i]`, and:

  * There are no duplicates.
  * `x_i < y_i`



Let `ways` be the number of rooted trees that satisfy the following conditions:

  * The tree consists of nodes whose values appeared in `pairs`.
  * A pair `[x_i, y_i]` exists in `pairs` **if and only if** `x_i` is an ancestor of `y_i` or `y_i` is an ancestor of `x_i`.
  * **Note:** the tree does not have to be a binary tree.



Two ways are considered to be different if there is at least one node that has different parents in both ways.

Return:

  * `0` if `ways == 0`
  * `1` if `ways == 1`
  * `2` if `ways > 1`



A **rooted tree** is a tree that has a single root node, and all edges are oriented to be outgoing from the root.

An **ancestor** of a node is any node on the path from the root to that node (excluding the node itself). The root has no ancestors.

**Example 1:**

![](./images/lc_1719_number_of_ways_to_reconstruct_a_tree_img1.png)
    
    
    **Input:** pairs = [[1,2],[2,3]]
    **Output:** 1
    **Explanation:** There is exactly one valid rooted tree, which is shown in the above figure.
    

**Example 2:**

![](./images/lc_1719_number_of_ways_to_reconstruct_a_tree_img2.png)
    
    
    **Input:** pairs = [[1,2],[2,3],[1,3]]
    **Output:** 2
    **Explanation:** There are multiple valid rooted trees. Three of them are shown in the above figures.
    

**Example 3:**
    
    
    **Input:** pairs = [[1,2],[2,3],[2,4],[1,5]]
    **Output:** 0
    **Explanation:** There are no valid rooted trees.

**Constraints:**

  * `1 <= pairs.length <= 10^5`
  * `1 <= x_i < y_i <= 500`
  * The elements in `pairs` are unique.

---

## ☕ Java Solutions

### 💡 Approach 1: Iterative Degree calculation solution. Intuitive. Easy to understand — [`Solution1719_NumberOfWaysToReconstructATree_Approach1.java`](./Solution1719_NumberOfWaysToReconstructATree_Approach1.java)

#### 📝 Explanation

**Intuition**

Each pair [x, y] means that x is an ancestor of y, or y is an ancestor of x. From this, we don’t know the exact parent-child direction, but we do know:

If a node is the root, it must be an ancestor of every other node → therefore, it must appear in pairs with all other nodes.

For any other node, its parent must be the nearest ancestor above it → i.e., a node with more or equal connections (degree) than itself.

If two nodes have exactly the same degree and connections, they can be swapped as parent or child → more than one valid tree → answer = 2.

**Approach**

1. Finding the root

The root has no parent but is connected to all other nodes (because it’s ancestor of everyone).

So, find node with degree = totalNodes - 1.

If no such node exists → impossible to form a tree → return 0.

2. Assigning parents

For every remaining node:

Its parent must:

Be one of its neighbors (must be connected).

Have degree ≥ its degree (parent has more ancestors/children).

Among all such neighbors, choose the one with the smallest degree (closest ancestor).

3. Validate ancestor relationship

For a node to be a child of its parent, all of its neighbors must also be neighbors of the parent.

If not → this violates ancestor rules → return 0.

4. Count number of ways

If at any point:

degree(parent) == degree(node) → this node could also be the parent → this creates ambiguity → multiple valid trees → return 2.

**Complexity**

- Time complexity:
O(N + M) where N = number of unique nodes and M = pairs.length

- Space complexity:
O(N + M) where N = number of unique nodes and M = pairs.length

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-reconstruct-a-tree/solutions/7327344/)_

```java
import java.util.*;

public class Solution1719_NumberOfWaysToReconstructATree_Approach1 {
    public int checkWays(int[][] pairs) {
        Map<Integer, Set<Integer>> graph = new HashMap<>();
        
        for (int[] pair : pairs) {
            graph.putIfAbsent(pair[0], new HashSet<>());
            graph.putIfAbsent(pair[1], new HashSet<>());
            graph.get(pair[0]).add(pair[1]);
            graph.get(pair[1]).add(pair[0]);
        }

        int root = -1;
        int n = graph.size();
        for (int node : graph.keySet()) {
            if (graph.get(node).size() == n - 1) {
                root = node;
                break;
            }
        }

        if (root == -1) return 0;

        int result = 1;

        for (int node : graph.keySet()) {
            if (node == root) continue;

            int parent = -1;
            int parentDegree = Integer.MAX_VALUE;

            for (int neighbor : graph.get(node)) {
                if (graph.get(neighbor).size() >= graph.get(node).size() && graph.get(neighbor).size() < parentDegree) {
                    parent = neighbor;
                    parentDegree = graph.get(neighbor).size();
                }
            }

            if (parent == -1) return 0;

            for (int neighbor : graph.get(node)) {
                if (neighbor == parent) continue;
                if (!graph.get(parent).contains(neighbor)) return 0;
            }

            if (graph.get(parent).size() == graph.get(node).size()) {
                result = 2;
            }
        }

        return result;
    }
}
```

### 💡 Approach 2: Easy Approach and Easy to Understand (Beginner Friendly)😊😊 — [`Solution1719_NumberOfWaysToReconstructATree_Approach2.java`](./Solution1719_NumberOfWaysToReconstructATree_Approach2.java)

#### 📝 Explanation

**Intuition**

For every pair [x, y], one of them must be the ancestor of the other.

If we think of all pairs as an undirected graph:

* An edge means two nodes must lie on the same ancestor path.
* The root is special because it is an ancestor of every other node.
* Therefore, the root must have degree n - 1.

Example:

        1
       / \
      2   3
     /
    4

Ancestor relationships:

[1,2], [1,3], [1,4], [2,4]

Degrees:

1 -> 3 connections
2 -> 2 connections
3 -> 1 connection
4 -> 2 connections

Root has maximum connections.

So the idea is:

1. Pick the remaining node with the maximum number of relationships.
2. Treat it as the next highest node in the tree.
3. Remove it and assign it as the parent of its remaining neighbours.
**Approach**

Step 1: Build relationship graph
Create an undirected graph from pairs.

For every pair:

store:

Also initialize every node as its own parent.

---

Step 2: Find root
During the first selection:

* Choose the node having maximum degree.
* This node should be connected with every other node.

Why?

Because root is ancestor of all nodes.

So:

If this condition fails, no valid tree exists.

---
Step 3: Construct the tree greedily

Repeatedly pick the remaining node with the largest degree.

Example:

Before removing root:

Pick 1.

Remove it:

All neighbours of 1 get parent 1.

Now pick next highest degree node.

This naturally builds parent-child relationships from top to bottom.

---
Step 4: Validate reconstructed tree

After creating the tree, calculate how many ancestor relationships exist in our generated tree.

A node at depth d has exactly d ancestors.

Example:

        1
       /
      2
     /
    4

Depth:

Total pairs:

Your DFS does exactly this:

If:

then the generated tree does not represent all given pairs.

Return:

Step 5: Check for multiple answers

Multiple trees are possible when two nodes can swap their positions.

That happens when a parent has only one child in your constructed tree:

Example:

Tree 1:

Tree 2:

Both satisfy the same ancestor relationships.

So:

means there are multiple valid reconstructions.

---
Complexity

Let:

Building graph:

Selecting maximum degree node each time:

DFS validation:

Overall:

**Short Summary**

* Convert pairs into an undirected relationship graph.
* Root must have maximum degree n-1.
* Process nodes from highest degree to lowest degree to reconstruct the hierarchy.
* Validate ancestor count using DFS.
* Detect interchangeable nodes to decide whether answer is unique or multiple.

This is basically a topological reconstruction of the tree from ancestor relationships using node degree ordering.

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-reconstruct-a-tree/solutions/8333282/)_

```java
import java.util.*;

public class Solution1719_NumberOfWaysToReconstructATree_Approach2 {
    public int checkWays(int[][] pairs) {
        System.out.println(pairs.length);
        HashMap<Integer, Set<Integer>> map = new HashMap<>();
        HashMap<Integer, Integer> prt = new HashMap<>();
        sum = 0;
        
        for(int[] pair:pairs){
            if(!map.containsKey(pair[0])){
                map.put(pair[0], new HashSet<>());
                prt.put(pair[0], pair[0]);
            }
            if(!map.containsKey(pair[1])){
                map.put(pair[1], new HashSet<>());
                prt.put(pair[1], pair[1]);
            }
            map.get(pair[0]).add(pair[1]);
            map.get(pair[1]).add(pair[0]);
        }

        HashMap<Integer, ArrayList<Integer>> adj = new HashMap<>();
        int root = -1;
        while(!map.isEmpty()){
            int ele = -1;
            int sz = -1;
            for(int ky: map.keySet()){
                if(sz < map.get(ky).size()){
                    sz = map.get(ky).size();
                    ele = ky;
                }
            }
            if(root == -1) {
                root = ele;
                if(sz != prt.size()-1) return 0;
            }
            
            if(!adj.containsKey(ele)) adj.put(ele, new ArrayList<>());
            if(ele != prt.get(ele)){
                adj.get(prt.get(ele)).add(ele);
            }

            for(int num: map.get(ele)){
                prt.replace(num, ele);
                map.get(num).remove(ele);
            }

            map.remove(ele);
        }

        validity(adj, root, 0);
        if(sum != pairs.length) return 0;
        
        for(ArrayList<Integer> ele: adj.values()){
            if(ele.size() == 1) return 2;
        }
        
        return 1;
    }
    
    int sum;
    public void validity(HashMap<Integer, ArrayList<Integer>> map, int node, int cnt){
        for(int nxt: map.get(node)){
            validity(map, nxt, cnt+1);
        }
        
        sum += cnt;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1719_NumberOfWaysToReconstructATree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_1719_number_of_ways_to_reconstruct_a_tree/java/Solution1719_NumberOfWaysToReconstructATree_Approach1Test.java)
- [`Solution1719_NumberOfWaysToReconstructATree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_1719_number_of_ways_to_reconstruct_a_tree/java/Solution1719_NumberOfWaysToReconstructATree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
