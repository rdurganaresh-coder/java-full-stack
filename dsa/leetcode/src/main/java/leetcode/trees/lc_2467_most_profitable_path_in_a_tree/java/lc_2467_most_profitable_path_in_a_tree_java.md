<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2467 — Most Profitable Path in a Tree

### *Trees & Tries · Array, Tree, Depth-First Search, Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2467** | 🟡 Medium | Array, Tree, Depth-First Search, Breadth-First Search, Graph Theory | [`Solution2467_MostProfitablePathInATree_Approach1.java`](./Solution2467_MostProfitablePathInATree_Approach1.java) · [`Solution2467_MostProfitablePathInATree_Approach2.java`](./Solution2467_MostProfitablePathInATree_Approach2.java) · [`Solution2467_MostProfitablePathInATree_Approach3.java`](./Solution2467_MostProfitablePathInATree_Approach3.java) | [Open Problem](https://leetcode.com/problems/most-profitable-path-in-a-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from `0` to `n - 1`, rooted at node `0`. You are given a 2D integer array `edges` of length `n - 1` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

At every node `i`, there is a gate. You are also given an array of even integers `amount`, where `amount[i]` represents:

  * the price needed to open the gate at node `i`, if `amount[i]` is negative, or,
  * the cash reward obtained on opening the gate at node `i`, otherwise.



The game goes on as follows:

  * Initially, Alice is at node `0` and Bob is at node `bob`.
  * At every second, Alice and Bob **each** move to an adjacent node. Alice moves towards some **leaf node** , while Bob moves towards node `0`.
  * For **every** node along their path, Alice and Bob either spend money to open the gate at that node, or accept the reward. Note that: 
    * If the gate is **already open** , no price will be required, nor will there be any cash reward.
    * If Alice and Bob reach the node **simultaneously** , they share the price/reward for opening the gate there. In other words, if the price to open the gate is `c`, then both Alice and Bob pay `c / 2` each. Similarly, if the reward at the gate is `c`, both of them receive `c / 2` each.
  * If Alice reaches a leaf node, she stops moving. Similarly, if Bob reaches node `0`, he stops moving. Note that these events are **independent** of each other.



Return _the**maximum** net income Alice can have if she travels towards the optimal leaf node._

**Example 1:**

![](./images/lc_2467_most_profitable_path_in_a_tree_img1.png)
    
    
    **Input:** edges = [[0,1],[1,2],[1,3],[3,4]], bob = 3, amount = [-2,4,2,-4,6]
    **Output:** 6
    **Explanation:** 
    The above diagram represents the given tree. The game goes as follows:
    - Alice is initially on node 0, Bob on node 3. They open the gates of their respective nodes.
      Alice's net income is now -2.
    - Both Alice and Bob move to node 1. 
      Since they reach here simultaneously, they open the gate together and share the reward.
      Alice's net income becomes -2 + (4 / 2) = 0.
    - Alice moves on to node 3. Since Bob already opened its gate, Alice's income remains unchanged.
      Bob moves on to node 0, and stops moving.
    - Alice moves on to node 4 and opens the gate there. Her net income becomes 0 + 6 = 6.
    Now, neither Alice nor Bob can make any further moves, and the game ends.
    It is not possible for Alice to get a higher net income.
    

**Example 2:**

![](./images/lc_2467_most_profitable_path_in_a_tree_img2.png)
    
    
    **Input:** edges = [[0,1]], bob = 1, amount = [-7280,2350]
    **Output:** -7280
    **Explanation:** 
    Alice follows the path 0->1 whereas Bob follows the path 1->0.
    Thus, Alice opens the gate at node 0 only. Hence, her net income is -7280. 
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `edges` represents a valid tree.
  * `1 <= bob < n`
  * `amount.length == n`
  * `amount[i]` is an **even** integer in the range `[-10^4, 10^4]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2467_MostProfitablePathInATree_Approach1.java`](./Solution2467_MostProfitablePathInATree_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Youtube**

**🚀 **Beats 100% | Most Profitable Path in a Tree | DFS Solution 🌳**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

---

**💡 Problem Breakdown**

We are given a **tree (undirected graph without cycles)** where each node has a **monetary value**.

- Alice starts from **node `0`** and explores any path.
- Bob starts from **node `bob`** and moves **towards node `0`**.
- If Alice and Bob **meet at the same time**, Alice gets **half the amount** of that node.
- The goal is to **maximize Alice’s total collected amount**.

**Example**

**Input**

**Output**

---
**🚀 Approach Overview**

**🔹 **Key Observations**

1. The **graph is a tree** (a connected acyclic graph).
2. Bob **always moves towards node `0`**.
3. Alice **chooses any path** to maximize profit.
4. If Alice and Bob meet at a node, she gets **only half** of the amount.

**🔹 **Strategy**

1. **Build an adjacency list** from `edges`.
2. **Find Bob’s path** from `bob` to `0` to track timestamps.
3. **Use DFS for Alice**:
   - If Alice reaches before Bob → take the full amount.
   - If Alice and Bob meet at the same time → take half the amount.
   - Explore all possible paths and return the **maximum profit**.

---
**⏳ Complexity Analysis**

- **Time Complexity:** `O(N)` → Each node is visited once.
- **Space Complexity:** `O(N)` → Graph storage and recursion stack.

---
**📝 Code Implementation**

**🔵 Java Solution**

---

**🟢 C++ Solution**

---

**🟣 Python3 Solution**

---

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

**🔼 Please Upvote**

🔥 **Challenge:** Try different tree structures and analyze Alice's best path! 🚀🔥

_Explanation source: [original post](https://leetcode.com/problems/most-profitable-path-in-a-tree/solutions/6461295/)_

```java
import java.util.*;

public class Solution2467_MostProfitablePathInATree_Approach1 {

    public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
        int n = amount.length, maxIncome = Integer.MIN_VALUE;
        tree = new ArrayList<>();
        bobPath = new HashMap<>();
        visited = new boolean[n];
        Queue<int[]> nodeQueue = new LinkedList<>();
        nodeQueue.add(new int[] { 0, 0, 0 });
        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }

        // Form tree with edges
        for (int[] edge : edges) {
            tree.get(edge[0]).add(edge[1]);
            tree.get(edge[1]).add(edge[0]);
        }

        // Find the path taken by Bob to reach node 0 and the times it takes to get there
        findBobPath(bob, 0);

        // Breadth First Search
        Arrays.fill(visited, false);
        while (!nodeQueue.isEmpty()) {
            int[] node = nodeQueue.poll();
            int sourceNode = node[0], time = node[1], income = node[2];

            // Alice reaches the node first
            if (
                !bobPath.containsKey(sourceNode) ||
                time < bobPath.get(sourceNode)
            ) {
                income += amount[sourceNode];
            }
            // Alice and Bob reach the node at the same time
            else if (time == bobPath.get(sourceNode)) {
                income += amount[sourceNode] / 2;
            }

            // Update max value if current node is a new leaf
            if (tree.get(sourceNode).size() == 1 && sourceNode != 0) {
                maxIncome = Math.max(maxIncome, income);
            }
            // Explore adjacent unvisited vertices
            for (int adjacentNode : tree.get(sourceNode)) {
                if (!visited[adjacentNode]) {
                    nodeQueue.add(new int[] { adjacentNode, time + 1, income });
                }
            }

            // Mark and remove current node
            visited[sourceNode] = true;
        }
        return maxIncome;
    }

    private Map<Integer, Integer> bobPath;
    private boolean[] visited;
    private List<List<Integer>> tree;

    // Depth First Search
    private boolean findBobPath(int sourceNode, int time) {
        // Mark and set time node is reached
        bobPath.put(sourceNode, time);
        visited[sourceNode] = true;

        // Destination for Bob is found
        if (sourceNode == 0) {
            return true;
        }

        // Traverse through unvisited nodes
        for (int adjacentNode : tree.get(sourceNode)) {
            if (!visited[adjacentNode]) {
                if (findBobPath(adjacentNode, time + 1)) {
                    return true;
                }
            }
        }
        // If node 0 isn't reached, remove current node from path
        bobPath.remove(sourceNode);
        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2467_MostProfitablePathInATree_Approach2.java`](./Solution2467_MostProfitablePathInATree_Approach2.java)

```java
import java.util.*;

public class Solution2467_MostProfitablePathInATree_Approach2 {

    public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
        int n = amount.length;
        tree = new ArrayList<>();
        bobPath = new HashMap<>();
        visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }

        // Form tree with edges
        for (int[] edge : edges) {
            tree.get(edge[0]).add(edge[1]);
            tree.get(edge[1]).add(edge[0]);
        }

        // Find the path taken by Bob to reach node 0 and the times it takes to get there
        findBobPath(bob, 0);

        // Find Alice's optimal path
        Arrays.fill(visited, false);
        findAlicePath(0, 0, 0, amount);

        return maxIncome;
    }

    private Map<Integer, Integer> bobPath;
    private boolean[] visited;
    private List<List<Integer>> tree;
    private int maxIncome = Integer.MIN_VALUE;

    // Depth First Search to find Bob's path
    private boolean findBobPath(int sourceNode, int time) {
        // Mark and set time node is reached
        bobPath.put(sourceNode, time);
        visited[sourceNode] = true;

        // Destination for Bob is found
        if (sourceNode == 0) {
            return true;
        }

        // Traverse through unvisited nodes
        for (int adjacentNode : tree.get(sourceNode)) {
            if (!visited[adjacentNode] && findBobPath(adjacentNode, time + 1)) {
                return true;
            }
        }

        // If node 0 isn't reached, remove current node from path
        bobPath.remove(sourceNode);
        return false;
    }

    // Depth First Search to find Alice's optimal path
    private void findAlicePath(
        int sourceNode,
        int time,
        int income,
        int[] amount
    ) {
        // Mark node as explored
        visited[sourceNode] = true;

        // Alice reaches the node first
        if (
            !bobPath.containsKey(sourceNode) || time < bobPath.get(sourceNode)
        ) {
            income += amount[sourceNode];
        }
        // Alice and Bob reach the node at the same time
        else if (time == bobPath.get(sourceNode)) {
            income += amount[sourceNode] / 2;
        }

        // Update max value if current node is a new leaf
        if (tree.get(sourceNode).size() == 1 && sourceNode != 0) {
            maxIncome = Math.max(maxIncome, income);
        }

        // Traverse through unvisited nodes
        for (int adjacentNode : tree.get(sourceNode)) {
            if (!visited[adjacentNode]) {
                findAlicePath(adjacentNode, time + 1, income, amount);
            }
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2467_MostProfitablePathInATree_Approach3.java`](./Solution2467_MostProfitablePathInATree_Approach3.java)

```java
import java.util.*;

public class Solution2467_MostProfitablePathInATree_Approach3 {

    public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
        n = amount.length;
        tree = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }
        distanceFromBob = new int[n];

        // Form tree with edges
        for (int[] edge : edges) {
            tree.get(edge[0]).add(edge[1]);
            tree.get(edge[1]).add(edge[0]);
        }

        return findPaths(0, 0, 0, bob, amount);
    }

    private List<List<Integer>> tree;
    private int[] distanceFromBob;
    private int n;

    // Depth-first Search
    private int findPaths(
        int sourceNode,
        int parentNode,
        int time,
        int bob,
        int[] amount
    ) {
        int maxIncome = 0, maxChild = Integer.MIN_VALUE;

        // Find the node distances from Bob
        if (sourceNode == bob) {
            distanceFromBob[sourceNode] = 0;
        } else {
            distanceFromBob[sourceNode] = n;
        }

        for (int adjacentNode : tree.get(sourceNode)) {
            if (adjacentNode != parentNode) {
                maxChild = Math.max(
                    maxChild,
                    findPaths(adjacentNode, sourceNode, time + 1, bob, amount)
                );
                distanceFromBob[sourceNode] = Math.min(
                    distanceFromBob[sourceNode],
                    distanceFromBob[adjacentNode] + 1
                );
            }
        }

        // Alice reaches the node first
        if (distanceFromBob[sourceNode] > time) {
            maxIncome += amount[sourceNode];
        }
        // Alice and Bob reach the node at the same time
        else if (distanceFromBob[sourceNode] == time) {
            maxIncome += amount[sourceNode] / 2;
        }

        // Return max income of leaf node
        return (maxChild == Integer.MIN_VALUE)
            ? maxIncome
            : maxIncome + maxChild;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2467_MostProfitablePathInATree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2467_most_profitable_path_in_a_tree/java/Solution2467_MostProfitablePathInATree_Approach1Test.java)
- [`Solution2467_MostProfitablePathInATree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2467_most_profitable_path_in_a_tree/java/Solution2467_MostProfitablePathInATree_Approach2Test.java)
- [`Solution2467_MostProfitablePathInATree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2467_most_profitable_path_in_a_tree/java/Solution2467_MostProfitablePathInATree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
