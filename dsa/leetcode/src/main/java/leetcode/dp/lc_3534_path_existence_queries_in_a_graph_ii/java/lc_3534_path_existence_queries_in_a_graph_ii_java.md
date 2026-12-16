<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3534 — Path Existence Queries in a Graph II

### *Dynamic Programming · Array, Two Pointers, Binary Search, Dynamic Programming, Greedy, Bit Manipulation, Graph Theory, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3534** | 🔴 Hard | Array, Two Pointers, Binary Search, Dynamic Programming, Greedy, Bit Manipulation, Graph Theory, Sorting | [`Solution3534_PathExistenceQueriesInAGraphIi_Approach1.java`](./Solution3534_PathExistenceQueriesInAGraphIi_Approach1.java) · [`Solution3534_PathExistenceQueriesInAGraphIi_Approach2.java`](./Solution3534_PathExistenceQueriesInAGraphIi_Approach2.java) · [`Solution3534_PathExistenceQueriesInAGraphIi_Approach3.java`](./Solution3534_PathExistenceQueriesInAGraphIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/path-existence-queries-in-a-graph-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` representing the number of nodes in a graph, labeled from 0 to `n - 1`.

You are also given an integer array `nums` of length `n` and an integer `maxDiff`.

An **undirected** edge exists between nodes `i` and `j` if the **absolute** difference between `nums[i]` and `nums[j]` is **at most** `maxDiff` (i.e., `|nums[i] - nums[j]| <= maxDiff`).

You are also given a 2D integer array `queries`. For each `queries[i] = [u_i, v_i]`, find the **minimum** distance between nodes `u_i` and `v_i`_. If no path exists between the two nodes, return -1 for that query.

Return an array `answer`, where `answer[i]` is the result of the `i^th` query.

**Note:** The edges between the nodes are unweighted.

**Example 1:**

**Input:** n = 5, nums = [1,8,3,4,2], maxDiff = 3, queries = [[0,3],[2,4]]

**Output:** [1,1]

**Explanation:**

The resulting graph is:

![](./images/lc_3534_path_existence_queries_in_a_graph_ii_img1.png)

Query | Shortest Path | Minimum Distance  
---|---|---  
[0, 3] | 0 → 3 | 1  
[2, 4] | 2 → 4 | 1  
  
Thus, the output is `[1, 1]`.

**Example 2:**

**Input:** n = 5, nums = [5,3,1,9,10], maxDiff = 2, queries = [[0,1],[0,2],[2,3],[4,3]]

**Output:** [1,2,-1,1]

**Explanation:**

The resulting graph is:

![](./images/lc_3534_path_existence_queries_in_a_graph_ii_img2.png)

Query | Shortest Path | Minimum Distance  
---|---|---  
[0, 1] | 0 → 1 | 1  
[0, 2] | 0 → 1 → 2 | 2  
[2, 3] | None | -1  
[4, 3] | 3 → 4 | 1  
  
Thus, the output is `[1, 2, -1, 1]`.

**Example 3:**

**Input:** n = 3, nums = [3,6,1], maxDiff = 1, queries = [[0,0],[0,1],[1,2]]

**Output:** [0,-1,-1]

**Explanation:**

There are no edges between any two nodes because:

  * Nodes 0 and 1: `|nums[0] - nums[1]| = |3 - 6| = 3 > 1`
  * Nodes 0 and 2: `|nums[0] - nums[2]| = |3 - 1| = 2 > 1`
  * Nodes 1 and 2: `|nums[1] - nums[2]| = |6 - 1| = 5 > 1`



Thus, no node can reach any other node, and the output is `[0, -1, -1]`.

**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `0 <= maxDiff <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i] == [u_i, v_i]`
  * `0 <= u_i, v_i < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3534_PathExistenceQueriesInAGraphIi_Approach1.java`](./Solution3534_PathExistenceQueriesInAGraphIi_Approach1.java)

```java
import java.util.*;

public class Solution3534_PathExistenceQueriesInAGraphIi_Approach1 {

    public int[] pathExistenceQueries(
        int n,
        int[] nums,
        int maxDiff,
        int[][] queries
    ) {
        int[] idx = new int[n];
        int[] pos = new int[n];

        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }

        Integer[] ord = new Integer[n];
        for (int i = 0; i < n; i++) {
            ord[i] = i;
        }

        Arrays.sort(ord, (a, b) -> Integer.compare(nums[a], nums[b]));

        for (int i = 0; i < n; i++) {
            idx[i] = ord[i];
            pos[idx[i]] = i;
        }

        int m = 32 - Integer.numberOfLeadingZeros(n);

        int[][] f = new int[n][m];

        int left = 0;
        for (int i = 0; i < n; i++) {
            while (left < i && nums[idx[i]] - nums[idx[left]] > maxDiff) {
                left++;
            }
            f[i][0] = left;
        }

        for (int j = 1; j < m; j++) {
            for (int i = 0; i < n; i++) {
                f[i][j] = f[f[i][j - 1]][j - 1];
            }
        }

        int[] ans = new int[queries.length];

        for (int k = 0; k < queries.length; k++) {
            int x = pos[queries[k][0]];
            int y = pos[queries[k][1]];

            if (x > y) {
                int t = x;
                x = y;
                y = t;
            }

            if (x == y) {
                ans[k] = 0;
                continue;
            }

            int step = 0;

            for (int i = m - 1; i >= 0; i--) {
                if (f[y][i] > x) {
                    y = f[y][i];
                    step += 1 << i;
                }
            }

            ans[k] = f[y][0] <= x ? step + 1 : -1;
        }

        return ans;
    }
}
```

### 💡 Approach 2: ✅✅Sorting + Two Pointers + Binary Lifting | O(N log N + Q log N) — [`Solution3534_PathExistenceQueriesInAGraphIi_Approach2.java`](./Solution3534_PathExistenceQueriesInAGraphIi_Approach2.java)

#### 📝 Explanation

**Intuition**

Nodes can be connected if their value difference ≤ `maxDiff`. After sorting by value, connected components form contiguous segments. For each query, we need the minimum number of "jumps" between segments to reach from node `a` to node `b` — classic **Binary Lifting** on a sorted + windowed structure.

**Approach**

1. **Sort** nodes by value, recording original indices → `newNums`.
2. **Map** original index to sorted position → `getI`.
3. **Sliding window** on sorted array: for each `i`, find the farthest `r` reachable where no consecutive gap and total spread both stay ≤ `maxDiff`. Store as `st[i][0]`.
4. **Binary lifting**: build `st[i][j]` = farthest index reachable from `i` in `2^j` jumps.
5. **Per query**: convert both endpoints to sorted positions, binary lift from smaller to reach just before larger, check if one more jump covers it.

**Complexity**

- Time complexity: $$O((n + q) \log n)$$

- Space complexity: $$O(n \log n)$$

---

**DRY RUN**

**Example:** `nums = [1, 3, 6, 7, 10]`, `maxDiff = 2`

**Step 1 — Sort by Value**

**Step 2 — Sliding Window (st[i][0])**

**Step 3 — Binary Lifting Table**

**Step 4 — Query Example: node 0 → node 3**

**Segment Jump Summary**

**🟢Don't forget to UPVOTE⬆️**

_Explanation source: [original post](https://leetcode.com/problems/path-existence-queries-in-a-graph-ii/solutions/8387302/)_

```java
import java.util.*;

public class Solution3534_PathExistenceQueriesInAGraphIi_Approach2 {
    public int[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        int[][] newNums = new int[n][2];
        for (int i = 0; i < n; i++) newNums[i] = new int[]{nums[i], i};
        Arrays.sort(newNums, (a, b) -> a[0] - b[0]);

        int[] getI = new int[n];
        for (int i = 0; i < n; i++) getI[newNums[i][1]] = i;

        int[][] st = new int[n][18];
        int r = 0;
        for (int i = 0; i < n; i++) {
            if (r < i) r = i;
            while (r + 1 < n &&
                   newNums[r + 1][0] - newNums[r][0] <= maxDiff &&
                   newNums[r + 1][0] - newNums[i][0] <= maxDiff)
                r++;
            st[i][0] = r;
        }

        for (int j = 1; j < 18; j++)
            for (int i = 0; i < n; i++)
                st[i][j] = st[st[i][j - 1]][j - 1];

        int[] ans = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int a = getI[queries[i][0]], b = getI[queries[i][1]];
            if (a > b) { int t = a; a = b; b = t; }
            if (a == b) { ans[i] = 0; continue; }

            int curr = a, steps = 0;
            for (int j = 17; j >= 0; j--)
                if (st[curr][j] < b) { curr = st[curr][j]; steps += (1 << j); }

            ans[i] = (st[curr][0] >= b) ? steps + 1 : -1;
        }
        return ans;
    }
}
```

### 💡 Approach 3: 🚀 Binary Lifting + Two Pointers + Sorting | O((N + Q) log N) | Beginner Friendly :)  — [`Solution3534_PathExistenceQueriesInAGraphIi_Approach3.java`](./Solution3534_PathExistenceQueriesInAGraphIi_Approach3.java)

#### 📝 Explanation

**🚀 Binary Lifting + Two Pointers + Sorting | O((N + Q) log N)**

**Intuition**

Instead of constructing the graph explicitly (which could take **O(n²)**), sort the nodes by their values. After sorting, every node can only connect to a **continuous range** of nodes whose value difference is at most `maxDiff`.

Using a **two-pointer** approach, we find the farthest node reachable in one step for every position. Then, **Binary Lifting** allows us to jump multiple steps efficiently, making each query fast.

**Approach**

- Pair each value with its original index and sort the array.
- Map every original index to its position in the sorted order.
- Use a sliding window (two pointers) to compute the farthest reachable node (`up[]`) from every position.
- Build a Binary Lifting table where `dp[i][j]` stores the node reached after `2^j` jumps.
- For each query:
  - Convert both nodes to their sorted positions.
  - Jump as far as possible using Binary Lifting without crossing the destination.
  - If the destination becomes reachable, return the minimum number of jumps; otherwise return `-1`.

**Complexity**

- **Time:** `O((N + Q) log N)`
- **Space:** `O(N log N)`

_Explanation source: [original post](https://leetcode.com/problems/path-existence-queries-in-a-graph-ii/solutions/8387304/)_

```java
import java.util.*;

public class Solution3534_PathExistenceQueriesInAGraphIi_Approach3 {
    public int[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {

        int[][] sortedNums = new int[n][2];
        for (int i = 0; i < n; i++) {
            sortedNums[i][0] = nums[i];
            sortedNums[i][1] = i;
        }

        Arrays.sort(sortedNums, Comparator.comparingInt(a -> a[0]));

        int[] point = new int[n];
        for (int i = 0; i < n; i++) {
            point[sortedNums[i][1]] = i;
        }

        int[] up = new int[n + 1];
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j + 1 < n && sortedNums[j + 1][0] - sortedNums[i][0] <= maxDiff) {
                j++;
            }
            if (j < i) j = i;
            up[i] = j;
        }

        int temp = n;
        int k = 0;
        while (temp != 0) {
            k++;
            temp /= 2;
        }

        int[][] dp = new int[n + 1][k + 1];

        for (int i = 0; i < n; i++) {
            dp[i][0] = up[i];
        }

        for (int col = 1; col < k; col++) {
            for (int i = 0; i < n; i++) {
                dp[i][col] = dp[dp[i][col - 1]][col - 1];
            }
        }

        int[] ans = new int[queries.length];
        int idx = 0;

        for (int[] q : queries) {
            int u = q[0], v = q[1];

            if (u == v) {
                ans[idx++] = 0;
                continue;
            }

            int st = Math.min(point[u], point[v]);
            int en = Math.max(point[u], point[v]);

            if (up[st] == st) {
                ans[idx++] = -1;
                continue;
            }

            int node = st;
            int step = 0;

            for (int i = k - 1; i >= 0; i--) {
                if (dp[node][i] < en) {
                    node = dp[node][i];
                    step += (1 << i);
                }
            }

            if (up[node] < en)
                ans[idx++] = -1;
            else
                ans[idx++] = step + 1;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3534_PathExistenceQueriesInAGraphIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3534_path_existence_queries_in_a_graph_ii/java/Solution3534_PathExistenceQueriesInAGraphIi_Approach1Test.java)
- [`Solution3534_PathExistenceQueriesInAGraphIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3534_path_existence_queries_in_a_graph_ii/java/Solution3534_PathExistenceQueriesInAGraphIi_Approach2Test.java)
- [`Solution3534_PathExistenceQueriesInAGraphIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3534_path_existence_queries_in_a_graph_ii/java/Solution3534_PathExistenceQueriesInAGraphIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
