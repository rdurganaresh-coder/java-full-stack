<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2736 — Maximum Sum Queries

### *Trees & Tries · Array, Binary Search, Stack, Binary Indexed Tree, Segment Tree, Sorting, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2736** | 🔴 Hard | Array, Binary Search, Stack, Binary Indexed Tree, Segment Tree, Sorting, Monotonic Stack | [`Solution2736_MaximumSumQueries.java`](./Solution2736_MaximumSumQueries.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** integer arrays `nums1` and `nums2`, each of length `n`, and a **1-indexed 2D array** `queries` where `queries[i] = [x_i, y_i]`.

For the `i^th` query, find the **maximum value** of `nums1[j] + nums2[j]` among all indices `j` `(0 <= j < n)`, where `nums1[j] >= x_i` and `nums2[j] >= y_i`, or **-1** if there is no `j` satisfying the constraints.

Return _an array_`answer` _where_`answer[i]`_is the answer to the_`i^th` _query._

**Example 1:**
    
    
    **Input:** nums1 = [4,3,1,2], nums2 = [2,4,9,5], queries = [[4,1],[1,3],[2,5]]
    **Output:** [6,10,7]
    **Explanation:** 
    For the 1st query x_i = 4 and y_i = 1, we can select index j = 0 since nums1[j] >= 4 and nums2[j] >= 1. The sum nums1[j] + nums2[j] is 6, and we can show that 6 is the maximum we can obtain.
    
    For the 2nd query x_i = 1 and y_i = 3, we can select index j = 2 since nums1[j] >= 1 and nums2[j] >= 3. The sum nums1[j] + nums2[j] is 10, and we can show that 10 is the maximum we can obtain. 
    
    For the 3rd query x_i = 2 and y_i = 5, we can select index j = 3 since nums1[j] >= 2 and nums2[j] >= 5. The sum nums1[j] + nums2[j] is 7, and we can show that 7 is the maximum we can obtain.
    
    Therefore, we return [6,10,7].
    

**Example 2:**
    
    
    **Input:** nums1 = [3,2,5], nums2 = [2,3,4], queries = [[4,4],[3,2],[1,1]]
    **Output:** [9,9,9]
    **Explanation:** For this example, we can use index j = 2 for all the queries since it satisfies the constraints for each query.
    

**Example 3:**
    
    
    **Input:** nums1 = [2,1], nums2 = [2,3], queries = [[3,3]]
    **Output:** [-1]
    **Explanation:** There is one query in this example with x_i = 3 and y_i = 3. For every index, j, either nums1[j] < x_i or nums2[j] < y_i. Hence, there is no solution. 
    

**Constraints:**

  * `nums1.length == nums2.length`
  * `n == nums1.length `
  * `1 <= n <= 10^5`
  * `1 <= nums1[i], nums2[i] <= 10^9 `
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `x_i == queries[i][1]`
  * `y_i == queries[i][2]`
  * `1 <= x_i, y_i <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Fast Java Solution of 2736. Maximum Sum Queries — [`Solution2736_MaximumSumQueries.java`](./Solution2736_MaximumSumQueries.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-queries/solutions/7989817/)_

```java
import java.util.*;

public class Solution2736_MaximumSumQueries {
    public int[] maximumSumQueries(int[] nums1, int[] nums2, int[][] queries) {
        int n = nums1.length;
        int m = queries.length;

        // 1. Combine nums1 and nums2 into pairs and sort by x descending
        int[][] pairs = new int[n][2];
        for (int i = 0; i < n; i++) {
            pairs[i][0] = nums1[i];
            pairs[i][1] = nums2[i];
        }
        Arrays.sort(pairs, (a, b) -> b[0] - a[0]);

        // 2. Prepare queries with original indices and sort by xi descending
        int[][] sortedQueries = new int[m][3];
        for (int i = 0; i < m; i++) {
            sortedQueries[i][0] = queries[i][0];
            sortedQueries[i][1] = queries[i][1];
            sortedQueries[i][2] = i;
        }
        Arrays.sort(sortedQueries, (a, b) -> b[0] - a[0]);

        // 3. Coordinate Compression for y values
        int[] sortedY = Arrays.copyOf(nums2, n);
        Arrays.sort(sortedY);
        // Remove duplicates to get unique Y ranks
        int uniqueCount = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sortedY[i] != sortedY[i - 1]) {
                sortedY[uniqueCount++] = sortedY[i];
            }
        }

        // 4. Initialize Segment Tree for range max queries
        int[] tree = new int[4 * uniqueCount];
        Arrays.fill(tree, -1);

        int[] result = new int[m];
        int pairIdx = 0;

        for (int[] q : sortedQueries) {
            int xi = q[0], yi = q[1], originalIdx = q[2];

            // Add all pairs that satisfy the x-constraint (x >= xi)
            while (pairIdx < n && pairs[pairIdx][0] >= xi) {
                int yVal = pairs[pairIdx][1];
                int sum = pairs[pairIdx][0] + yVal;
                int rank = binarySearch(sortedY, uniqueCount, yVal);
                update(tree, 1, 0, uniqueCount - 1, rank, sum);
                pairIdx++;
            }

            // Query max sum for pairs satisfying y-constraint (y >= yi)
            int yRank = lowerBound(sortedY, uniqueCount, yi);
            if (yRank < uniqueCount) {
                result[originalIdx] = query(tree, 1, 0, uniqueCount - 1, yRank, uniqueCount - 1);
            } else {
                result[originalIdx] = -1;
            }
        }

        return result;
    }

    // --- Segment Tree Operations ---
    private void update(int[] tree, int node, int start, int end, int idx, int val) {
        if (start == end) {
            tree[node] = Math.max(tree[node], val);
            return;
        }
        int mid = (start + end) / 2;
        if (idx <= mid) update(tree, 2 * node, start, mid, idx, val);
        else update(tree, 2 * node + 1, mid + 1, end, idx, val);
        tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
    }

    private int query(int[] tree, int node, int start, int end, int l, int r) {
        if (r < start || end < l) return -1;
        if (l <= start && end <= r) return tree[node];
        int mid = (start + end) / 2;
        return Math.max(query(tree, 2 * node, start, mid, l, r),
                        query(tree, 2 * node + 1, mid + 1, end, l, r));
    }

    // --- Helper for Coordinate Compression ---
    private int binarySearch(int[] arr, int size, int target) {
        int l = 0, r = size - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) l = mid + 1;
            else r = mid - 1;
        }
        return -1;
    }

    private int lowerBound(int[] arr, int size, int target) {
        int l = 0, r = size - 1, ans = size;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (arr[mid] >= target) {
                ans = mid;
                r = mid - 1;
            } else l = mid + 1;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2736_MaximumSumQueriesTest.java`](../../../../../../test/java/leetcode/trees/lc_2736_maximum_sum_queries/java/Solution2736_MaximumSumQueriesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
