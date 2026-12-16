<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2322 — Minimum Score After Removals on a Tree

### *Trees & Tries · Array, Bit Manipulation, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2322** | 🔴 Hard | Array, Bit Manipulation, Tree, Depth-First Search | [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1.java`](./Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1.java) · [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2.java`](./Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2.java) · [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3.java`](./Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-score-after-removals-on-a-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected connected tree with `n` nodes labeled from `0` to `n - 1` and `n - 1` edges.

You are given a **0-indexed** integer array `nums` of length `n` where `nums[i]` represents the value of the `i^th` node. You are also given a 2D integer array `edges` of length `n - 1` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree.

Remove two **distinct** edges of the tree to form three connected components. For a pair of removed edges, the following steps are defined:

  1. Get the XOR of all the values of the nodes for **each** of the three components respectively.
  2. The **difference** between the **largest** XOR value and the **smallest** XOR value is the **score** of the pair.


  * For example, say the three components have the node values: `[4,5,7]`, `[1,9]`, and `[3,3,3]`. The three XOR values are `4 ^ 5 ^ 7 = _**6**_`, `1 ^ 9 = _**8**_`, and `3 ^ 3 ^ 3 = _**3**_`. The largest XOR value is `8` and the smallest XOR value is `3`. The score is then `8 - 3 = 5`.



Return _the**minimum** score of any possible pair of edge removals on the given tree_.

**Example 1:**

![](./images/lc_2322_minimum_score_after_removals_on_a_tree_img1.png)
    
    
    **Input:** nums = [1,5,5,4,11], edges = [[0,1],[1,2],[1,3],[3,4]]
    **Output:** 9
    **Explanation:** The diagram above shows a way to make a pair of removals.
    - The 1^st component has nodes [1,3,4] with values [5,4,11]. Its XOR value is 5 ^ 4 ^ 11 = 10.
    - The 2^nd component has node [0] with value [1]. Its XOR value is 1 = 1.
    - The 3^rd component has node [2] with value [5]. Its XOR value is 5 = 5.
    The score is the difference between the largest and smallest XOR value which is 10 - 1 = 9.
    It can be shown that no other pair of removals will obtain a smaller score than 9.
    

**Example 2:**

![](./images/lc_2322_minimum_score_after_removals_on_a_tree_img2.png)
    
    
    **Input:** nums = [5,5,2,4,4,2], edges = [[0,1],[1,2],[5,2],[4,3],[1,3]]
    **Output:** 0
    **Explanation:** The diagram above shows a way to make a pair of removals.
    - The 1^st component has nodes [3,4] with values [4,4]. Its XOR value is 4 ^ 4 = 0.
    - The 2^nd component has nodes [1,0] with values [5,5]. Its XOR value is 5 ^ 5 = 0.
    - The 3^rd component has nodes [2,5] with values [2,2]. Its XOR value is 2 ^ 2 = 0.
    The score is the difference between the largest and smallest XOR value which is 0 - 0 = 0.
    We cannot obtain a smaller score than 0.
    

**Constraints:**

  * `n == nums.length`
  * `3 <= n <= 1000`
  * `1 <= nums[i] <= 10^8`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1.java`](./Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1.java)

```java
import java.util.*;

public class Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1 {

    int res = Integer.MAX_VALUE;

    public int minimumScore(int[] nums, int[][] edges) {
        int n = nums.length;
        List<List<Integer>> e = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            e.add(new ArrayList<>());
        }
        for (int[] v : edges) {
            e.get(v[0]).add(v[1]);
            e.get(v[1]).add(v[0]);
        }

        int sum = 0;
        for (int x : nums) {
            sum ^= x;
        }

        dfs(0, -1, nums, e, sum);
        return res;
    }

    private int calc(int part1, int part2, int part3) {
        return (
            Math.max(part1, Math.max(part2, part3)) -
            Math.min(part1, Math.min(part2, part3))
        );
    }

    private int dfs(int x, int f, int[] nums, List<List<Integer>> e, int sum) {
        int son = nums[x];
        for (int y : e.get(x)) {
            if (y == f) {
                continue;
            }
            son ^= dfs(y, x, nums, e, sum);
        }

        for (int y : e.get(x)) {
            if (y == f) {
                dfs2(y, x, son, x, nums, e, sum);
            }
        }
        return son;
    }

    private int dfs2(
        int x,
        int f,
        int oth,
        int anc,
        int[] nums,
        List<List<Integer>> e,
        int sum
    ) {
        int son = nums[x];
        for (int y : e.get(x)) {
            if (y == f) {
                continue;
            }
            son ^= dfs2(y, x, oth, anc, nums, e, sum);
        }
        if (f == anc) {
            return son;
        }
        res = Math.min(res, calc(oth, son, sum ^ oth ^ son));
        return son;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2.java`](./Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2.java)

```java
import java.util.*;

public class Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2 {

    public int minimumScore(int[] nums, int[][] edges) {
        int n = nums.length;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        int[] sum = new int[n];
        int[] in = new int[n];
        int[] out = new int[n];
        int[] cnt = { 0 };

        dfs(0, -1, nums, adj, sum, in, out, cnt);
        int res = Integer.MAX_VALUE;
        for (int u = 1; u < n; u++) {
            for (int v = u + 1; v < n; v++) {
                if (in[v] > in[u] && in[v] < out[u]) {
                    res = Math.min(
                        res,
                        calc(sum[0] ^ sum[u], sum[u] ^ sum[v], sum[v])
                    );
                } else if (in[u] > in[v] && in[u] < out[v]) {
                    res = Math.min(
                        res,
                        calc(sum[0] ^ sum[v], sum[v] ^ sum[u], sum[u])
                    );
                } else {
                    res = Math.min(
                        res,
                        calc(sum[0] ^ sum[u] ^ sum[v], sum[u], sum[v])
                    );
                }
            }
        }
        return res;
    }

    private int calc(int part1, int part2, int part3) {
        return (
            Math.max(part1, Math.max(part2, part3)) -
            Math.min(part1, Math.min(part2, part3))
        );
    }

    private void dfs(
        int x,
        int fa,
        int[] nums,
        List<List<Integer>> adj,
        int[] sum,
        int[] in,
        int[] out,
        int[] cnt
    ) {
        in[x] = cnt[0]++;
        sum[x] = nums[x];
        for (int y : adj.get(x)) {
            if (y == fa) {
                continue;
            }
            dfs(y, x, nums, adj, sum, in, out, cnt);
            sum[x] ^= sum[y];
        }
        out[x] = cnt[0];
    }
}
```

### 💡 Approach 3: Cut the Tree - Simple DFS Pre-computation [Python/C++/Java] — [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3.java`](./Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3.java)

#### 📝 Explanation

**Cut the Tree - Simple DFS Pre-computation [Python/C++/Java]**

*Ever feel like some tree problems are just trying to stump you? This is one of them! The idea of trying every pair of cuts seems like a nightmare. But what if we could do some prep work to make the actual cutting part a piece of cake? That's exactly what we'll do. Let's dive in!*

---

**Intuition**

The brute-force approach of removing two edges, finding the three components using BFS/DFS each time, and calculating their XORs would be way too slow (`O(N^3)` or worse). The number of nodes is up to 1000, so `N^2` is our target.

The key insight is that the structure of the components is always the same relative to the cuts. When we cut an edge, we sever a subtree from the rest of the tree. If we could instantly know the XOR sum of *any* subtree, we could solve this much faster.

This leads to a two-phase strategy:
1.  **Pre-computation Phase:** Go through the tree once and calculate the XOR sum for every possible subtree. We'll use a single Depth First Search (DFS) for this. While we're at it, we'll also figure out which nodes belong to which subtree (the descendants).
2.  **Calculation Phase:** Iterate through all valid pairs of edges to cut. Using our pre-computed data, we can find the XOR sums of the three resulting components in constant `O(1)` time.

Think of it like cooking: instead of running to the store for each ingredient while making a dish, we get everything ready on the counter first. Our DFS is the prep work!

---

**Approach**

Our game plan is straightforward:

1.  **Build the Graph:** Convert the `edges` list into an adjacency list, which is perfect for tree traversals.

2.  **DFS Pre-computation:** We'll run a single DFS from a root (let's pick node `0`). This DFS will have a "post-order" nature, meaning we process a node's children *before* finalizing the calculations for the node itself. For each `node`, our DFS will compute:
    * `subtree_xor[node]`: The XOR sum of all node values in the subtree rooted at `node`.
    * `descendants[node]`: A set containing all nodes that are descendants of `node` (including the node itself).

3.  **Iterate Through All Cuts:** After the DFS, we have all the info we need. We can simulate cutting any two edges by picking two nodes, `i` and `j`, and considering the edges that connect them to their parents. For every pair of nodes `(i, j)` (where `i != j` and neither is the root), there are three geometric scenarios for how their subtrees are related.

**Scenarios for a Pair of Cuts**

For any two nodes `i` and `j` (which represent the tops of the subtrees being cut off), the relationship between their subtrees falls into one of three categories:

1.  **Nested (j is a descendant of i):** One cut is inside the other's subtree. The three components formed are:
    * The inner subtree rooted at `j`.
    * The "donut-shaped" part: `subtree(i)` excluding `subtree(j)`.
    * The rest of the tree: `total_tree` excluding `subtree(i)`.

2.  **Nested (i is a descendant of j):** This is the same as the first case, just with the roles of `i` and `j` swapped.

3.  **Independent:** The two subtrees are in completely separate branches of the main tree. The three components formed are:
    * The subtree rooted at `i`.
    * The subtree rooted at `j`.
    * The rest of the tree.

**The key is that for each of these scenarios, the XOR values of the three components can be found in constant time using the pre-calculated `subtree_xor` and `total_xor` values.**

---
**Walkthrough with an Example**

Let's use `nums = [1,5,5,4,11]` and `edges = [[0,1],[1,2],[1,3],[3,4]]`.
The tree looks like this:

Our DFS starts at `0`. It goes down to `1`, then `2`.
- **Node 2:** It's a leaf. `subtree_xor[2] = nums[2] = 5`. `descendants[2] = {2}`.
- **Node 1:** It looks at child `2`. Now it goes to child `3`.
- **Node 3:** It looks at child `4`.
- **Node 4:** It's a leaf. `subtree_xor[4] = nums[4] = 11`. `descendants[4] = {4}`.
- **Node 3 (return):** It has processed child `4`. It calculates its values:
    - `subtree_xor[3] = nums[3] ^ subtree_xor[4] = 4 ^ 11 = 15`.
    - `descendants[3] = {3} U descendants[4] = {3, 4}`.
- **Node 1 (return):** It has processed children `2` and `3`. It calculates its values:
    - `subtree_xor[1] = nums[1] ^ subtree_xor[2] ^ subtree_xor[3] = 5 ^ 5 ^ 15 = 15`.
    - `descendants[1] = {1} U descendants[2] U descendants[3] = {1, 2, 3, 4}`.
- **Node 0 (return):** It has processed child `1`.
    - `subtree_xor[0] = nums[0] ^ subtree_xor[1] = 1 ^ 15 = 14`. This is our `total_xor`.

Now, let's analyze cutting the edges `(1,3)` and `(0,1)`. This is equivalent to picking nodes `i=3` and `j=1`.

1.  **Cut 1 (Node `i=3`):** We sever the subtree at node 3. Its XOR sum is `subtree_xor[3] = 15`.
2.  **Cut 2 (Node `j=1`):** We sever the subtree at node 1. Its XOR sum is `subtree_xor[1] = 15`.

Wait, `i=3` is a descendant of `j=1`! This is a **nested cut**.

* **Component 1 (Innermost):** The subtree of `3`. XOR = `subtree_xor[3]` = **15**.
* **Component 2 (Middle "donut"):** The subtree of `1` minus the subtree of `3`. XOR = `subtree_xor[1] ^ subtree_xor[3]` = `15 ^ 15` = **0**.
* **Component 3 (Outermost):** The rest of the tree. XOR = `total_xor ^ subtree_xor[1]` = `14 ^ 15` = **1**.

The score is `max(15, 0, 1) - min(15, 0, 1) = 15 - 0 = 15`. The algorithm does this for all pairs to find the minimum. For the pair that gives the answer `9`, the components are `10, 1, 5`.

The three scenarios for any two nodes `i` and `j` are:
1.  **`j` is a descendant of `i` (Nested):** Components are `subtree(j)`, `subtree(i) - subtree(j)`, and `total - subtree(i)`.
2.  **`i` is a descendant of `j` (Nested):** Components are `subtree(i)`, `subtree(j) - subtree(i)`, and `total - subtree(j)`.
3.  **Independent:** Components are `subtree(i)`, `subtree(j)`, and `total - subtree(i) - subtree(j)`.

We can check these relationships in `O(1)` using our pre-computed `descendants` sets.

---

**Complexity**

-   **Time complexity:** $$O(N^2)$$
    -   Building the graph takes `O(N)`.
    -   The single DFS traversal takes `O(N)` because we visit each node and edge once.
    -   The main part is the nested loop that iterates through all pairs of nodes `(i, j)` to simulate the cuts. This is `O(N^2)`. Inside the loop, all calculations are `O(1)`.
    -   Total: `O(N) + O(N) + O(N^2) = O(N^2)`.

-   **Space complexity:** $$O(N^2)$$
    -   The `graph` takes `O(N)` space.
    -   The `subtree_xor` array takes `O(N)` space.
    -   The `descendants` list of sets is the main consumer. In the worst case (a star graph where one node is connected to all others), the set for the root node will contain `N-1` elements. Since there are `N` such sets, the space can be up to `O(N^2)` in the worst case. For a balanced tree, it would be closer to `O(N log N)`.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-score-after-removals-on-a-tree/solutions/6996867/)_

```java
import java.util.*;

public class Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3 {
    private int[] subtreeXor;
    private Set<Integer>[] descendants;
    private List<Integer>[] graph;

    private void dfs(int node, int parent, int[] nums) {
        subtreeXor[node] = nums[node];
        descendants[node].add(node);

        for (int neighbor : graph[node]) {
            if (neighbor != parent) {
                dfs(neighbor, node, nums);
                subtreeXor[node] ^= subtreeXor[neighbor];
                descendants[node].addAll(descendants[neighbor]);
            }
        }
    }

    public int minimumScore(int[] nums, int[][] edges) {
        int n = nums.length;
        graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }

        subtreeXor = new int[n];
        descendants = new HashSet[n];
        for (int i = 0; i < n; i++) {
            descendants[i] = new HashSet<>();
        }

        dfs(0, -1, nums);

        int totalXor = subtreeXor[0];
        int minScore = Integer.MAX_VALUE;

        for (int i = 1; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int xorI = subtreeXor[i];
                int xorJ = subtreeXor[j];
                int val1, val2, val3;

                if (descendants[i].contains(j)) { // j is in i's subtree
                    val1 = xorJ;
                    val2 = xorI ^ xorJ;
                    val3 = totalXor ^ xorI;
                } else if (descendants[j].contains(i)) { // i is in j's subtree
                    val1 = xorI;
                    val2 = xorJ ^ xorI;
                    val3 = totalXor ^ xorJ;
                } else { // Independent subtrees
                    val1 = xorI;
                    val2 = xorJ;
                    val3 = totalXor ^ xorI ^ xorJ;
                }
                
                int maxVal = Math.max(val1, Math.max(val2, val3));
                int minVal = Math.min(val1, Math.min(val2, val3));
                minScore = Math.min(minScore, maxVal - minVal);
            }
        }

        return minScore;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2322_minimum_score_after_removals_on_a_tree/java/Solution2322_MinimumScoreAfterRemovalsOnATree_Approach1Test.java)
- [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2322_minimum_score_after_removals_on_a_tree/java/Solution2322_MinimumScoreAfterRemovalsOnATree_Approach2Test.java)
- [`Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2322_minimum_score_after_removals_on_a_tree/java/Solution2322_MinimumScoreAfterRemovalsOnATree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
