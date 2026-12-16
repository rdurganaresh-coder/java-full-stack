<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3593 — Minimum Increments to Equalize Leaf Paths

### *Trees & Tries · Array, Dynamic Programming, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3593** | 🟡 Medium | Array, Dynamic Programming, Tree, Depth-First Search | [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1.java`](./Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1.java) · [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2.java`](./Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2.java) · [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3.java`](./Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-increments-to-equalize-leaf-paths/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and an undirected tree rooted at node 0 with `n` nodes numbered from 0 to `n - 1`. This is represented by a 2D array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i]` indicates an edge from node `u_i` to `v_i` .

Each node `i` has an associated cost given by `cost[i]`, representing the cost to traverse that node.

The **score** of a path is defined as the sum of the costs of all nodes along the path.

Your goal is to make the scores of all **root-to-leaf** paths **equal** by **increasing** the cost of any number of nodes by **any non-negative** amount.

Return the **minimum** number of nodes whose cost must be increased to make all root-to-leaf path scores equal.

**Example 1:**

**Input:** n = 3, edges = [[0,1],[0,2]], cost = [2,1,3]

**Output:** 1

**Explanation:**

![](./images/lc_3593_minimum_increments_to_equalize_leaf_paths_img1.png)

There are two root-to-leaf paths:

  * Path `0 → 1` has a score of `2 + 1 = 3`.
  * Path `0 → 2` has a score of `2 + 3 = 5`.



To make all root-to-leaf path scores equal to 5, increase the cost of node 1 by 2.  
Only one node is increased, so the output is 1.

**Example 2:**

**Input:** n = 3, edges = [[0,1],[1,2]], cost = [5,1,4]

**Output:** 0

**Explanation:**

![](./images/lc_3593_minimum_increments_to_equalize_leaf_paths_img2.png)

There is only**** one root-to-leaf path:

  * Path `0 → 1 → 2` has a score of `5 + 1 + 4 = 10`.




Since only one root-to-leaf path exists, all path costs are trivially equal, and the output is 0.

**Example 3:**

**Input:** n = 5, edges = [[0,4],[0,1],[1,2],[1,3]], cost = [3,4,1,1,7]

**Output:** 1

**Explanation:**

![](./images/lc_3593_minimum_increments_to_equalize_leaf_paths_img3.png)

There are three root-to-leaf paths:

  * Path `0 → 4` has a score of `3 + 7 = 10`.
  * Path `0 → 1 → 2` has a score of `3 + 4 + 1 = 8`.
  * Path `0 → 1 → 3` has a score of `3 + 4 + 1 = 8`.



To make all root-to-leaf path scores equal to 10, increase the cost of node 1 by 2. Thus, the output is 1.

**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i] == [u_i, v_i]`
  * `0 <= u_i, v_i < n`
  * `cost.length == n`
  * `1 <= cost[i] <= 10^9`
  * The input is generated such that `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Explanation With Example ||Optimal || Easy Approach || Beats 100%|| C++|| Java|| Python  — [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1.java`](./Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1.java)

#### 📝 Explanation

**🌲 Problem: Minimum Increments in Tree Leaves to Match Maximum Path Sum**

**🧠 Intuition**

The problem is to find the minimum number of nodes in a tree whose cost needs to be increased such that **all root-to-leaf paths have the same sum** (equal to the maximum path sum in the original tree).

Each leaf node represents the end of a path, and we want every path from the root to these leaves to have the same cost. So, we need to identify:

* The **maximum sum path** among all root-to-leaf paths.
* The **deficit** in other paths compared to this max path.
* The number of **non-leaf nodes** whose values are less than their parent path sum and contribute to this difference.

---

**✅ Approach**

1. **Build Tree Representation**:

   * Convert the given `edges` list into an adjacency list.

2. **First DFS (dfs1)**:

   * Calculate the sum from the root to every node.
   * This is a standard DFS where each node accumulates the sum from its parent.

3. **Second DFS (dfs2)**:

   * Traverse from root again and record the **minimum increment needed** at each node to make its path's sum equal to the maximum root-to-leaf path sum.
   * At leaves, this value is directly `target - sum[u]`.

4. **Third DFS (dfs3)**:

   * Count how many nodes need an increase compared to their parent path.
   * For every node, if `arr[u] > arr[parent]`, it means we increased it, so count it.

---

**💡 Key Observations**

* The root-to-leaf paths can differ, and we only need to make the **shorter cost paths equal to the max path**.
* Changes should be counted where increase happens (compared to parent).

---

**📊 Time and Space Complexity**

* **Time Complexity:** `O(n)`

  * All DFS traversals visit each node exactly once.

* **Space Complexity:** `O(n)`

  * For adjacency list, cost sum array, and DFS stack.

**🙌 Found this helpful?**

**Give it an upvote!**

---

**🔍 Code Explanation**

---

**🧪 Example**

The longest path is 1 -> 2 -> 3 -> 4. The other path needs increment to match its sum.

---

**🧱 Edge Cases**

1. **Only One Node**:

   * No increment needed.

2. **All Leaf Paths Equal**:

   * No increment needed.

3. **Skewed Tree**:

   * Works for left-heavy or right-heavy trees.

_Explanation source: [original post](https://leetcode.com/problems/minimum-increments-to-equalize-leaf-paths/solutions/6870785/)_

```java
import java.util.*;

public class Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1 {
    public int minIncrease(int n, int[][] edges, int[] cost) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        long[] sum = new long[n];
        sum[0] = cost[0];

        dfs1(0, -1, adj, cost, sum);

        long target = Long.MIN_VALUE;
        for (int u = 0; u < n; u++) {
            boolean isLeaf = (u == 0 ? adj.get(u).size() == 0 : adj.get(u).size() == 1);
            if (isLeaf) target = Math.max(target, sum[u]);
        }

        int[] arr = new int[n];
        dfs2(0, -1, adj, sum, target, arr);

        int[] ans = new int[1];
        dfs3(0, -1, adj, arr, ans);
        return ans[0];
    }

    void dfs1(int u, int p, List<List<Integer>> adj, int[] cost, long[] sum) {
        for (int v : adj.get(u)) {
            if (v == p) continue;
            sum[v] = sum[u] + cost[v];
            dfs1(v, u, adj, cost, sum);
        }
    }

    int dfs2(int u, int p, List<List<Integer>> adj, long[] sum, long target, int[] arr) {
        boolean isLeaf = true;
        int mini = Integer.MAX_VALUE;
        for (int v : adj.get(u)) {
            if (v == p) continue;
            isLeaf = false;
            mini = Math.min(mini, dfs2(v, u, adj, sum, target, arr));
        }
        if (isLeaf) mini = (int)(target - sum[u]);
        arr[u] = mini;
        return mini;
    }

    void dfs3(int u, int p, List<List<Integer>> adj, int[] arr, int[] ans) {
        int parent = p == -1 ? 0 : arr[p];
        if (arr[u] > parent) ans[0]++;
        for (int v : adj.get(u)) {
            if (v != p) dfs3(v, u, adj, arr, ans);
        }
    }
}
```

### 💡 Approach 2: Beat 97% with just one DFS! | Intuition + Clean C++ &  Java  — [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2.java`](./Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2.java)

#### 📝 Explanation

**💡 Beat 97% with Just One DFS! | Intuition + Clean C++ & Java | 3593. Minimum Increments to Equalize Leaf Paths**

---

🔍 **Problem Summary**

You are given:

- A tree with `n` nodes (0-indexed) rooted at node `0`.
- Each node `i` has a cost `cost[i]`.
- A path's score is the sum of costs from the root to a leaf.

✅ You can only **increase** a node’s cost (not decrease it).
🎯 The goal is to make all root-to-leaf path sums **equal**, while minimizing the number of nodes whose cost is increased.

---

💭 **Core Idea**

We want every root-to-leaf path to have the **same total cost**.
Since we can only increase node values, we must raise every smaller path sum up to match the **maximum** one.

To achieve this with minimum operations, we:

- Traverse the tree using **post-order DFS** (bottom-up),
- At each node:
  - Gather max path sums from each child,
  - Count how many are less than the max,
  - Apply exactly **one increase per mismatched child subtree**.

---

🔁 **What Happens at Each Node**

For a given node `u`, we:

1. Recursively ask each child:
   👉 “What is your total cost from here to a leaf?”

2. Among all returned child path sums, we find the **maximum**.

3. Any child subtree with a smaller path sum must be increased to match this max.

   🔹 But we only need to increase **one node per such child subtree**, and we choose the **topmost possible node** (the child of `u`) to save operations.

4. For `k` children, if `m` of them already match the max path sum:

5. Finally, return:

---

🌳 **Key Intuition: Where to Apply the Increments**

Let’s consider a **multi-level tree**, not just one parent and two leaf children:

**Step-by-Step**

1. **Balance the leaves A and B:**

    A = 10, B = 15 → max = 15
    ✅ Increase A by 5 → A becomes 15
    Now both `N → A` and `N → B` have path sum = `10 + 15 = 25`.

2. **Move up to F:**

    F = 10
    So F’s subtree total path to any leaf = `10 (F) + 25 = 35`

3. **Move up to P:**

    P’s other children `S1`, `S2` have path sums = 100
    F’s subtree path is only 35

    ✅ To equalize, we only need to **increase F by 65**
    → No need to touch A, B, or N again

    Now:
    F = 75
    Total path: F + N + A/B = 75 + 10 + 15 = 100
    ✔ All paths from P now equal 100

---

🧠 **Why We Don’t Touch Deeper Nodes**

Here’s the core insight:

> Once you’ve balanced a subtree (like A and B under N), you never need to touch its internals again.
> If a mismatch appears higher up (like at F or P), we just increase the **child of that ancestor pointing into the subtree**.

This ensures:

- ✅ One operation per imbalance, no matter how many leaves are involved.
- ✅ We increase at the highest possible point, avoiding redundant operations in deeper layers.

---

🧪 **Small Working Example**

**Input:**

**Tree:**

- Path `0→1` = 2 + 1 = 3
- Path `0→2` = 2 + 3 = 5

✅ To equalize:
- Increase node `1` by 2 → becomes 3
✔ Output = `1`

---

📊 **Time & Space Complexity**

| Metric         | Value         |
|----------------|---------------|
| 🕒 Time        | `O(n)`        |
| 🧠 Space       | `O(n)`        |

---

✅ **Summary**

- Use **post-order DFS** to compute path sums from bottom-up.
- At each node:
  - Collect child path sums,
  - Identify the max,
  - Increase one node per mismatched child (minimal).
- Propagate the adjusted cost upwards.
- **Each subtree is fixed once** and never revisited.

📌 This guarantees minimum number of node updates while making all root-to-leaf path costs equal.

---

**✅ C++ Code**

---

**✅ Java Code**

_Explanation source: [original post](https://leetcode.com/problems/minimum-increments-to-equalize-leaf-paths/solutions/6872018/)_

```java
import java.util.*;

public class Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2 {
    int operations = 0;

    public int minIncrease(int n, int[][] edges, int[] cost) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        dfs(0, -1, adj, cost);
        return operations;
    }

    private long dfs(int node, int parent, List<List<Integer>> adj, int[] cost) {
        long maxChild = 0;
        int count = 0, maxCount = 0;

        for (int child : adj.get(node)) {
            if (child == parent) continue;
            long childSum = dfs(child, node, adj, cost);
            if (childSum > maxChild) {
                maxChild = childSum;
                maxCount = 1;
            } else if (childSum == maxChild) {
                maxCount++;
            }
            count++;
        }

        operations += (count - maxCount);
        return cost[node] + maxChild;
    }
}
```

### 💡 Approach 3: ✅Use Long for overflow✅ — [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3.java`](./Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3.java)

#### 📝 Explanation

**5 wrong submissions due to overFlow 🤧**

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-increments-to-equalize-leaf-paths/solutions/6870826/)_

```java
import java.util.*;

public class Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3 {
    public int count;
    
    public int minIncrease(int n, int[][] edges, int[] cost) {
        count = 0;
        
        // Build adjacency list representation of the tree
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // Start DFS from root node (0)
        dfs(0, -1, adj, cost);
        return count;
    }
    
    public long dfs(int node, int parent, List<List<Integer>> adj, int[] cost) {
        // Base case: leaf node (has only one neighbor which is its parent)
        if (adj.get(node).size() == 1 && parent != -1) {
            return cost[node];
        }
    
        long maxSum = 0;
        List<Long> childPaths = new ArrayList<>();
    
        // Process all children and find their maximum path costs
        for (int neighbour : adj.get(node)) {
            if (neighbour == parent) continue; // Skip parent to avoid cycles
            
            long childCost = dfs(neighbour, node, adj, cost);
            childPaths.add(childCost);
            maxSum = Math.max(maxSum, childCost);
        }
    
        // Count how many children need increases
        // (those with path cost less than maximum)
        for (long childCost : childPaths) {
            if (childCost < maxSum) {
                count++;
            }
        }
    
        // Return this node's cost + maximum child path cost
        return cost[node] + maxSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3593_minimum_increments_to_equalize_leaf_paths/java/Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1Test.java)
- [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3593_minimum_increments_to_equalize_leaf_paths/java/Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach2Test.java)
- [`Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3593_minimum_increments_to_equalize_leaf_paths/java/Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
