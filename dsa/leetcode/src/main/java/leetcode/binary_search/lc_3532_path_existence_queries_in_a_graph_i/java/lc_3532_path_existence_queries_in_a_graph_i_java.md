<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3532 — Path Existence Queries in a Graph I

### *Binary Search · Array, Hash Table, Binary Search, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3532** | 🟡 Medium | Array, Hash Table, Binary Search, Union-Find, Graph Theory | [`Solution3532_PathExistenceQueriesInAGraphI_Approach1.java`](./Solution3532_PathExistenceQueriesInAGraphI_Approach1.java) · [`Solution3532_PathExistenceQueriesInAGraphI_Approach2.java`](./Solution3532_PathExistenceQueriesInAGraphI_Approach2.java) · [`Solution3532_PathExistenceQueriesInAGraphI_Approach3.java`](./Solution3532_PathExistenceQueriesInAGraphI_Approach3.java) | [Open Problem](https://leetcode.com/problems/path-existence-queries-in-a-graph-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` representing the number of nodes in a graph, labeled from 0 to `n - 1`.

You are also given an integer array `nums` of length `n` sorted in **non-decreasing** order, and an integer `maxDiff`.

An **undirected** edge exists between nodes `i` and `j` if the **absolute** difference between `nums[i]` and `nums[j]` is **at most** `maxDiff` (i.e., `|nums[i] - nums[j]| <= maxDiff`).

You are also given a 2D integer array `queries`. For each `queries[i] = [u_i, v_i]`, determine whether there exists a path between nodes `u_i` and `v_i`.

Return a boolean array `answer`, where `answer[i]` is `true` if there exists a path between `u_i` and `v_i` in the `i^th` query and `false` otherwise.

**Example 1:**

**Input:** n = 2, nums = [1,3], maxDiff = 1, queries = [[0,0],[0,1]]

**Output:** [true,false]

**Explanation:**

  * Query `[0,0]`: Node 0 has a trivial path to itself.
  * Query `[0,1]`: There is no edge between Node 0 and Node 1 because `|nums[0] - nums[1]| = |1 - 3| = 2`, which is greater than `maxDiff`.
  * Thus, the final answer after processing all the queries is `[true, false]`.



**Example 2:**

**Input:** n = 4, nums = [2,5,6,8], maxDiff = 2, queries = [[0,1],[0,2],[1,3],[2,3]]

**Output:** [false,false,true,true]

**Explanation:**

The resulting graph is:

![](./images/lc_3532_path_existence_queries_in_a_graph_i_img1.png)

  * Query `[0,1]`: There is no edge between Node 0 and Node 1 because `|nums[0] - nums[1]| = |2 - 5| = 3`, which is greater than `maxDiff`.
  * Query `[0,2]`: There is no edge between Node 0 and Node 2 because `|nums[0] - nums[2]| = |2 - 6| = 4`, which is greater than `maxDiff`.
  * Query `[1,3]`: There is a path between Node 1 and Node 3 through Node 2 since `|nums[1] - nums[2]| = |5 - 6| = 1` and `|nums[2] - nums[3]| = |6 - 8| = 2`, both of which are within `maxDiff`.
  * Query `[2,3]`: There is an edge between Node 2 and Node 3 because `|nums[2] - nums[3]| = |6 - 8| = 2`, which is equal to `maxDiff`.
  * Thus, the final answer after processing all the queries is `[false, false, true, true]`.



**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `0 <= nums[i] <= 10^5`
  * `nums` is sorted in **non-decreasing** order.
  * `0 <= maxDiff <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i] == [u_i, v_i]`
  * `0 <= u_i, v_i < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3532_PathExistenceQueriesInAGraphI_Approach1.java`](./Solution3532_PathExistenceQueriesInAGraphI_Approach1.java)

```java
import java.util.*;

public class Solution3532_PathExistenceQueriesInAGraphI_Approach1 {

    public boolean[] pathExistenceQueries(
        int n,
        int[] nums,
        int maxDiff,
        int[][] queries
    ) {
        List<Integer> rights = new ArrayList<>();
        for (int i = 1; i < n; i++) {
            if (nums[i] - nums[i - 1] > maxDiff) {
                rights.add(i - 1);
            }
        }
        rights.add(n - 1);

        boolean[] res = new boolean[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int x = queries[i][0];
            int y = queries[i][1];

            int idxX = lowerBound(rights, x);
            int idxY = lowerBound(rights, y);
            res[i] = idxX == idxY;
        }
        return res;
    }

    private int lowerBound(List<Integer> list, int target) {
        int left = 0,
            right = list.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3532_PathExistenceQueriesInAGraphI_Approach2.java`](./Solution3532_PathExistenceQueriesInAGraphI_Approach2.java)

```java
import java.util.*;

public class Solution3532_PathExistenceQueriesInAGraphI_Approach2 {

    public boolean[] pathExistenceQueries(
        int n,
        int[] nums,
        int maxDiff,
        int[][] queries
    ) {
        int[] tags = new int[n];
        for (int i = 1; i < n; i++) {
            if (nums[i] - nums[i - 1] > maxDiff) {
                tags[i] = tags[i - 1] + 1;
            } else {
                tags[i] = tags[i - 1];
            }
        }

        boolean[] res = new boolean[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int x = queries[i][0];
            int y = queries[i][1];
            res[i] = tags[x] == tags[y];
        }
        return res;
    }
}
```

### 💡 Approach 3: assign ids to connected components | easy solution | video solution available — [`Solution3532_PathExistenceQueriesInAGraphI_Approach3.java`](./Solution3532_PathExistenceQueriesInAGraphI_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. if |nums[i] - nums[j]| > maxdiff, that means node i and j cannot have an edge between them.
- then every node before i also cannot have an edge with node j, bcz their nums value <= nums[i]
- even every node after node j cannot have an edge with node i, bcz their nums value > nums[j]
- Therefore, if an adjacent pair (i-1, i) has nums[i] - nums[i-1] > maxDiff, then no edge can cross this gap. Every node on the left of the gap is disconnected from every node on the right.
- for example:
nums = [2,5,6,8], maxDiff = 2

2. in the above example, do we have an edge between node 1 and node 3??
- |8-5| = 3 > maxDiff, so no edge possible, so there is no direct edge between node 1 and node 3
- but still there is a path: 1 -> 2 -> 3
3. so conclusion from above 2 points is that if two nodes are in same component then there will be path between them.
4. overall approach:
- first iterate over nums array and assign component ids to all the nodes
- if nums[i] - nums[i-1] <= maxDiff : means node i lies in same component as node i-1, so comp[i] = comp[i-1]
- else i will lie in a different component, so assign a new component id comp[i] = comp[i-1]+1
- after assigning the component ids, we will answer the queries.in query[u,v] there will be path between u and v if they are in same component

_Explanation source: [original post](https://leetcode.com/problems/path-existence-queries-in-a-graph-i/solutions/8385083/)_

```java
import java.util.*;

public class Solution3532_PathExistenceQueriesInAGraphI_Approach3 {
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        int[] comp = new int[n];
        comp[0] = 0;

        for (int i = 1; i < n; i++) {
            if (nums[i] - nums[i - 1] <= maxDiff) {
                comp[i] = comp[i - 1];
            } else {
                comp[i] = comp[i - 1] + 1;
            }
        }

        boolean[] ans = new boolean[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int u = queries[i][0];
            int v = queries[i][1];
            ans[i] = (comp[u] == comp[v]);
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3532_PathExistenceQueriesInAGraphI_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3532_path_existence_queries_in_a_graph_i/java/Solution3532_PathExistenceQueriesInAGraphI_Approach1Test.java)
- [`Solution3532_PathExistenceQueriesInAGraphI_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3532_path_existence_queries_in_a_graph_i/java/Solution3532_PathExistenceQueriesInAGraphI_Approach2Test.java)
- [`Solution3532_PathExistenceQueriesInAGraphI_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3532_path_existence_queries_in_a_graph_i/java/Solution3532_PathExistenceQueriesInAGraphI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
