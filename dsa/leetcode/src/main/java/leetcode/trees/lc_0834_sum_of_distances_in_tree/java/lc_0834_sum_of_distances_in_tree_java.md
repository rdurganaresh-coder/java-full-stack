<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #834 — Sum of Distances in Tree

### *Trees & Tries · Dynamic Programming, Tree, Depth-First Search, Graph Theory, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#834** | 🔴 Hard | Dynamic Programming, Tree, Depth-First Search, Graph Theory, DP on Trees | [`Solution0834_SumOfDistancesInTree.java`](./Solution0834_SumOfDistancesInTree.java) | [Open Problem](https://leetcode.com/problems/sum-of-distances-in-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected connected tree with `n` nodes labeled from `0` to `n - 1` and `n - 1` edges.

You are given the integer `n` and the array `edges` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

Return an array `answer` of length `n` where `answer[i]` is the sum of the distances between the `i^th` node in the tree and all other nodes.

**Example 1:**

![](./images/lc_0834_sum_of_distances_in_tree_img1.jpg)
    
    
    **Input:** n = 6, edges = [[0,1],[0,2],[2,3],[2,4],[2,5]]
    **Output:** [8,12,6,10,10,10]
    **Explanation:** The tree is shown above.
    We can see that dist(0,1) + dist(0,2) + dist(0,3) + dist(0,4) + dist(0,5)
    equals 1 + 1 + 2 + 2 + 2 = 8.
    Hence, answer[0] = 8, and so on.
    

**Example 2:**

![](./images/lc_0834_sum_of_distances_in_tree_img2.jpg)
    
    
    **Input:** n = 1, edges = []
    **Output:** [0]
    

**Example 3:**

![](./images/lc_0834_sum_of_distances_in_tree_img3.jpg)
    
    
    **Input:** n = 2, edges = [[1,0]]
    **Output:** [1,1]
    

**Constraints:**

  * `1 <= n <= 3 * 10^4`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * The given input represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0834_SumOfDistancesInTree.java`](./Solution0834_SumOfDistancesInTree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share solution to this question with detailed explanation**

**\uD83C\uDFAFProblem Explaination**

Given a tree represented by its edges and the number of nodes `n`, the task is to find the sum of distances between all pairs of nodes in the tree.

**\uD83D\uDCE5Input**

- `n`: An integer representing the number of nodes in the tree.
- `edges`: A list of lists representing the edges of the tree. Each sublist `[u, v]` indicates an edge between node `u` and node `v`.

**\uD83D\uDCE4Output**

- A list of integers representing the sum of distances between all pairs of nodes.

**\uD83E\uDDE0Thinking Behind the Solution**

1. **Understanding the Problem**: When I encountered the problem, it was clear that I needed to find the sum of distances from each node to all other nodes in the tree. This indicated that traversing the tree and gathering information about distances would be crucial.

2. **Properties of Trees**: I recognized that in a tree, there exists only one path between any two nodes. This simplified the problem compared to a general graph.

3. **DFS for Tree Traversal**: Given the nature of the problem and the structure of a tree, DFS felt like a natural choice for tree traversal. It allowed me to explore the tree deeply before backtracking, visiting each node exactly once.

4. **Counting Nodes and Distances**: During my DFS traversal, I decided to keep track of two important pieces of information:
   - `count[node]`: The number of nodes in the subtree rooted at `node`.
   - `res[node]`: The sum of distances of all nodes in the subtree rooted at `node`.

5. **DFS to Calculate Counts and Distances**: By recursively traversing the tree using DFS, I calculated `count[node]` and `res[node]` for each node. Starting from the root and moving downwards, I updated these values as I progressed.

6. **Second DFS for Adjustments**: After the first DFS, I needed to adjust the `res` values to account for distances from each node to all other nodes. This adjustment was done in a second DFS traversal, where I updated the `res` values based on the counts calculated earlier.

7. **Handling Parent-Child Relationships**: During DFS, it was crucial to avoid revisiting the parent node. I ensured this by checking if the current child node was not equal to the parent node.

8. **Returning the Result**: Once both DFS traversals were complete, I had the required `res` values, representing the sum of distances for each node. I returned this as the final result.
**\u2705Approach**

**1. Building the Graph**

   - First, we need to represent the tree as a graph. Since the problem specifies a tree, we know it\'s acyclic and has only one path between any two nodes. Hence, we can represent it as an undirected graph.
   - We create an adjacency list representation of the graph using a dictionary (`graph`), where each node `u` is a key, and its adjacent nodes are stored in a list.

**2. DFS Traversal to Calculate Counts and Partial Distances**

   - We perform a Depth-First Search (DFS) traversal starting from the root (node 0).
   - During this traversal, we calculate two important pieces of information for each node:
     - `count[node]`: The number of nodes in the subtree rooted at `node`.
     - `res[node]`: The sum of distances of all nodes in the subtree rooted at `node`.
   - We update these values as we traverse the tree recursively, going deeper into the tree structure.

**3. Second DFS Traversal for Adjustments**

   - After the initial DFS traversal, we need to adjust the `res` values to represent the distances from each node to all other nodes.
   - We perform a second DFS traversal starting from the root (node 0).
   - During this traversal, for each child of a node `node`, we update its `res` value using the parent\'s `res` value. We subtract the count of nodes in the subtree rooted at the child (`count[child]`) and add the count of nodes not in the subtree (`n - count[child]`).
   - This adjustment accounts for the distances from the current node to all other nodes in the tree.

**4. Return the Result**

   - After both DFS traversals are complete, we have the required `res` values, representing the sum of distances for each node.
   - We return this list of `res` values as the final result.

<!-- # Time Complexity:
- Constructing the graph: O(n), where n is the number of nodes.
- Performing DFS traversals: O(n), as each node is visited exactly once.
- Overall time complexity: O(n).

**Space Complexity**

- Space required for the graph representation: O(n).
- Space required for the `count` and `res` arrays: O(n).
- Overall space complexity: O(n). -->

<!-- # Let\'s walkthrough\uD83D\uDEB6\uD83C\uDFFB\u200D\u2642\uFE0F the implementation process with an example for better understanding\uD83C\uDFAF:

Let\'s use the input `[17, 13, 11, 2, 3, 5, 7]` and go through each step of the simulation to reveal the cards in increasing order.

**Input**

Deck: `[17, 13, 11, 2, 3, 5, 7]`

**Step-by-Step Simulation**

1. **Sort the Deck**:
   - Sorted Deck: `[2, 3, 5, 7, 11, 13, 17]`

2. **Initialize Variables**:
   - `deck`: `[2, 3, 5, 7, 11, 13, 17]`
   - `n` (size of deck): `7`
   - `result`: `[0, 0, 0, 0, 0, 0, 0]` (initialized with zeros)
   - `indices`: `deque([0, 1, 2, 3, 4, 5, 6])`

**Simulation Process**

**1st Card (`2`)**

- `card`: `2`
- `idx` (popped from `indices`): `0`
- `result` after assigning `2` at `idx`: `[2, 0, 0, 0, 0, 0, 0]`
- `indices` after moving `next index: 1` to the end: `deque([2, 3, 4, 5, 6, 1])`

**2nd Card (`3`)**

- `card`: `3`
- `idx` (popped from `indices`): `2`
- `result` after assigning `3` at `idx`: `[2, 0, 3, 0, 0, 0, 0]`
- `indices` after moving `next index: 3` to the end: `deque([4, 5, 6, 1, 3])`

**3rd Card (`5`)**

- `card`: `5`
- `idx` (popped from `indices`): `4`
- `result` after assigning `5` at `idx`: `[2, 0, 3, 0, 5, 0, 0]`
- `indices` after moving `next index: 5` to the end: `deque([6, 1, 3, 5])`

**4th Card (`7`)**

- `card`: `7`
- `idx` (popped from `indices`): `6`
- `result` after assigning `7` at `idx`: `[2, 0, 3, 0, 5, 0, 7]`
- `indices` after moving `3` to the end: `deque([3, 5, 1])`

**5th Card (`11`)**

- `card`: `11`
- `idx` (popped from `indices`): `3`
- `result` after assigning `11` at `idx`: `[2, 0, 3, 11, 5, 0, 7]`
- `indices` after moving `4` to the end: `deque([1, 5])`

**6th Card (`13`)**

- `card`: `13`
- `idx` (popped from `indices`): `1`
- `result` after assigning `13` at `idx`: `[2, 13, 3, 11, 5, 0, 7]`
- `indices` after moving `5` to the end: `deque([5])`

**7th Card (`17`)**

- `card`: `17`
- `idx` (popped from `indices`): `6`
- `result` after assigning `17` at `idx`: `[2, 13, 3, 11, 5, 17, 7]`
- `indices` after moving `6` to the end: `deque([])`

**Final Result**

The `result` array after simulating the process will be `[2, 13, 3, 11, 5, 17, 7]`, which represents the deck of cards revealed in increasing order. -->

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

**\uD83D\uDCA1 I invite you to check out [my profile](https://leetcode.com/Mohammed_Raziullah_Ansari/) for detailed explanations and code for each method. Happy coding and learning! \uD83D\uDCDA**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-distances-in-tree/solutions/5082385/)_

```java
import java.util.*;

public class Solution0834_SumOfDistancesInTree {
    public int[] sumOfDistancesInTree(int n, int[][] edges) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0834_SumOfDistancesInTreeTest.java`](../../../../../../test/java/leetcode/trees/lc_0834_sum_of_distances_in_tree/java/Solution0834_SumOfDistancesInTreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
