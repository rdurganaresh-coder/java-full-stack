<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3152 — Special Array II

### *Binary Search · Array, Binary Search, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3152** | 🟡 Medium | Array, Binary Search, Prefix Sum | [`Solution3152_SpecialArrayIi_Approach1.java`](./Solution3152_SpecialArrayIi_Approach1.java) · [`Solution3152_SpecialArrayIi_Approach2.java`](./Solution3152_SpecialArrayIi_Approach2.java) · [`Solution3152_SpecialArrayIi_Approach3.java`](./Solution3152_SpecialArrayIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/special-array-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An array is considered **special** if every pair of its adjacent elements contains two numbers with different parity.

You are given an array of integer `nums` and a 2D integer matrix `queries`, where for `queries[i] = [from_i, to_i]` your task is to check that subarray `nums[from_i..to_i]` is **special** or not.

Return an array of booleans `answer` such that `answer[i]` is `true` if `nums[from_i..to_i]` is special.

**Example 1:**

**Input:** nums = [3,4,1,2,6], queries = [[0,4]]

**Output:** [false]

**Explanation:**

The subarray is `[3,4,1,2,6]`. 2 and 6 are both even.

**Example 2:**

**Input:** nums = [4,3,1,6], queries = [[0,2],[2,3]]

**Output:** [false,true]

**Explanation:**

  1. The subarray is `[4,3,1]`. 3 and 1 are both odd. So the answer to this query is `false`.
  2. The subarray is `[1,6]`. There is only one pair: `(1,6)` and it contains numbers with different parity. So the answer to this query is `true`.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= queries[i][0] <= queries[i][1] <= nums.length - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3152_SpecialArrayIi_Approach1.java`](./Solution3152_SpecialArrayIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem checks if subarrays have all elements alternating in parity. A prefix sum array tracks consecutive same-parity pairs. For each query, if such pairs exist in the range, it returns `false`; otherwise, it returns `true`.

**I Think This Can Help You(For Proof Click on the Image)**

[](https://leetcode.com/problems/special-array-ii/submissions/1263285358/)

**Approach**

**Step 1: Initialize the result array**

- Create a boolean array `ans` to store the results for each query.

**Step 2: Create a prefix sum array**

- `ps` is a prefix sum array where `ps[i]` counts pairs of consecutive elements with the same parity up to index `i`.
- Loop through the `nums` array starting from index 1.
- For each element, copy the previous prefix sum (`ps[i] = ps[i - 1]`).
- If the current element and the previous element have the same parity (both even or both odd), increment the prefix sum (`ps[i]++`).

**Step 3: Process each query**

- Loop through each query.
- Extract the `from` and `to` indices from the query.
- Calculate the count of consecutive pairs with the same parity in the range by subtracting the prefix sums (`cnt = ps[to] - ps[from]`).
- If `cnt` is greater than 0, it means there are pairs with the same parity, so set the result to `false`.
- Otherwise, set the result to `true`.

**Step 4: Return the result array**

- Return the `ans` array containing the results for all queries.

**Complexity**

- Time complexity:
O(n + q)

- Space complexity:
O(n)

_Explanation source: [original post](https://leetcode.com/problems/special-array-ii/solutions/5185399/)_

```java
import java.util.*;

public class Solution3152_SpecialArrayIi_Approach1 {

    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        boolean[] ans = new boolean[queries.length];
        ArrayList<Integer> violatingIndices = new ArrayList<>();

        for (int i = 1; i < nums.length; i++) {
            // same parity, found violating index
            if (nums[i] % 2 == nums[i - 1] % 2) {
                violatingIndices.add(i);
            }
        }

        for (int i = 0; i < queries.length; i++) {
            int[] query = queries[i];
            int start = query[0];
            int end = query[1];

            boolean foundViolatingIndex = binarySearch(
                start + 1,
                end,
                violatingIndices
            );

            if (foundViolatingIndex) {
                ans[i] = false;
            } else {
                ans[i] = true;
            }
        }

        return ans;
    }

    private boolean binarySearch(
        int start,
        int end,
        ArrayList<Integer> violatingIndices
    ) {
        int left = 0;
        int right = violatingIndices.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int violatingIndex = violatingIndices.get(mid);

            if (violatingIndex < start) {
                // check right half
                left = mid + 1;
            } else if (violatingIndex > end) {
                // check left half
                right = mid - 1;
            } else {
                // violatingIndex falls in between start and end
                return true;
            }
        }

        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3152_SpecialArrayIi_Approach2.java`](./Solution3152_SpecialArrayIi_Approach2.java)

```java
import java.util.*;

public class Solution3152_SpecialArrayIi_Approach2 {

    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        boolean[] ans = new boolean[queries.length];
        int[] prefix = new int[nums.length];
        prefix[0] = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] % 2 == nums[i - 1] % 2) {
                // new violative index found
                prefix[i] = prefix[i - 1] + 1;
            } else {
                prefix[i] = prefix[i - 1];
            }
        }

        for (int i = 0; i < queries.length; i++) {
            int[] query = queries[i];
            int start = query[0];
            int end = query[1];

            ans[i] = prefix[end] - prefix[start] == 0;
        }

        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3152_SpecialArrayIi_Approach3.java`](./Solution3152_SpecialArrayIi_Approach3.java)

```java
import java.util.*;

public class Solution3152_SpecialArrayIi_Approach3 {

    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] maxReach = new int[n];

        // Step 1: Compute the maximum reachable index for each starting index from last to first
        maxReach[n - 1] = n - 1; // The last index can only reach itself
        for (int i = n - 2; i >= 0; i--) {
            // Check if adjacent elements have different parity
            if ((nums[i] % 2) != (nums[i + 1] % 2)) {
                maxReach[i] = maxReach[i + 1]; // Extend the reach
            } else {
                maxReach[i] = i; // Can only reach itself
            }
        }

        boolean[] ans = new boolean[queries.length];

        // Step 2: Answer each query based on precomputed 'maxReach'
        for (int i = 0; i < queries.length; i++) {
            int start = queries[i][0];
            int end = queries[i][1];

            // Check if the query range [start, end] lies within the max reachable range
            ans[i] = end <= maxReach[start];
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3152_SpecialArrayIi_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3152_special_array_ii/java/Solution3152_SpecialArrayIi_Approach1Test.java)
- [`Solution3152_SpecialArrayIi_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3152_special_array_ii/java/Solution3152_SpecialArrayIi_Approach2Test.java)
- [`Solution3152_SpecialArrayIi_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3152_special_array_ii/java/Solution3152_SpecialArrayIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
