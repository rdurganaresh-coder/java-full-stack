<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #3356 — Zero Array Transformation II

### *Binary Search · Array, Two Pointers, Binary Search, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3356** | 🟡 Medium | Array, Two Pointers, Binary Search, Prefix Sum | [`Solution3356_ZeroArrayTransformationIi_Approach1.java`](./Solution3356_ZeroArrayTransformationIi_Approach1.java) · [`Solution3356_ZeroArrayTransformationIi_Approach2.java`](./Solution3356_ZeroArrayTransformationIi_Approach2.java) · [`Solution3356_ZeroArrayTransformationIi_Approach3.java`](./Solution3356_ZeroArrayTransformationIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/zero-array-transformation-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and a 2D array `queries` where `queries[i] = [l_i, r_i, val_i]`.

Each `queries[i]` represents the following action on `nums`:

  * Decrement the value at each index in the range `[l_i, r_i]` in `nums` by **at most** `val_i`.
  * The amount by which each value is decremented can be chosen **independently** for each index.



A **Zero Array** is an array with all its elements equal to 0.

Return the **minimum** possible **non-negative** value of `k`, such that after processing the first `k` queries in **sequence** , `nums` becomes a **Zero Array**. If no such `k` exists, return -1.

**Example 1:**

**Input:** nums = [2,0,2], queries = [[0,2,1],[0,2,1],[1,1,3]]

**Output:** 2

**Explanation:**

  * **For i = 0 (l = 0, r = 2, val = 1):**
    * Decrement values at indices `[0, 1, 2]` by `[1, 0, 1]` respectively.
    * The array will become `[1, 0, 1]`.
  * **For i = 1 (l = 0, r = 2, val = 1):**
    * Decrement values at indices `[0, 1, 2]` by `[1, 0, 1]` respectively.
    * The array will become `[0, 0, 0]`, which is a Zero Array. Therefore, the minimum value of `k` is 2.



**Example 2:**

**Input:** nums = [4,3,2,1], queries = [[1,3,2],[0,2,1]]

**Output:** -1

**Explanation:**

  * **For i = 0 (l = 1, r = 3, val = 2):**
    * Decrement values at indices `[1, 2, 3]` by `[2, 2, 1]` respectively.
    * The array will become `[4, 1, 0, 0]`.
  * **For i = 1 (l = 0, r = 2, val = 1):**
    * Decrement values at indices `[0, 1, 2]` by `[1, 1, 0]` respectively.
    * The array will become `[3, 0, 0, 0]`, which is not a Zero Array.



**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 5 * 10^5`
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 3`
  * `0 <= l_i <= r_i < nums.length`
  * `1 <= val_i <= 5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3356_ZeroArrayTransformationIi_Approach1.java`](./Solution3356_ZeroArrayTransformationIi_Approach1.java)

```java
import java.util.*;

public class Solution3356_ZeroArrayTransformationIi_Approach1 {

    public int minZeroArray(int[] nums, int[][] queries) {
        int n = nums.length, left = 0, right = queries.length;

        // Zero array isn't formed after all queries are processed
        if (!currentIndexZero(nums, queries, right)) return -1;

        // Binary Search
        while (left <= right) {
            int middle = left + (right - left) / 2;
            if (currentIndexZero(nums, queries, middle)) {
                right = middle - 1;
            } else {
                left = middle + 1;
            }
        }

        // Return earliest query that zero array can be formed
        return left;
    }

    private boolean currentIndexZero(int[] nums, int[][] queries, int k) {
        int n = nums.length, sum = 0;
        int[] differenceArray = new int[n + 1];

        // Process query
        for (int queryIndex = 0; queryIndex < k; queryIndex++) {
            int left = queries[queryIndex][0], right =
                queries[queryIndex][1], val = queries[queryIndex][2];

            // Process start and end of range
            differenceArray[left] += val;
            differenceArray[right + 1] -= val;
        }

        // Check if zero array can be formed
        for (int numIndex = 0; numIndex < n; numIndex++) {
            sum += differenceArray[numIndex];
            if (sum < nums[numIndex]) return false;
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3356_ZeroArrayTransformationIi_Approach2.java`](./Solution3356_ZeroArrayTransformationIi_Approach2.java)

```java
import java.util.*;

public class Solution3356_ZeroArrayTransformationIi_Approach2 {

    public int minZeroArray(int[] nums, int[][] queries) {
        int n = nums.length, sum = 0, k = 0;
        int[] differenceArray = new int[n + 1];

        // Iterate through nums
        for (int index = 0; index < n; index++) {
            // Iterate through queries while current index of nums cannot equal zero
            while (sum + differenceArray[index] < nums[index]) {
                k++;

                // Zero array isn't formed after all queries are processed
                if (k > queries.length) {
                    return -1;
                }
                int left = queries[k - 1][0], right = queries[k - 1][1], val =
                    queries[k - 1][2];

                // Process start and end of range
                if (right >= index) {
                    differenceArray[Math.max(left, index)] += val;
                    differenceArray[right + 1] -= val;
                }
            }
            // Update prefix sum at current index
            sum += differenceArray[index];
        }
        return k;
    }
}
```

### 💡 Approach 3: ✔️ Binary Search | Python | C++ | Java | JS | C# | Go — [`Solution3356_ZeroArrayTransformationIi_Approach3.java`](./Solution3356_ZeroArrayTransformationIi_Approach3.java)

#### 📝 Explanation

**Intuition**

This problem requires finding the minimum number of queries needed to turn an array into a **Zero Array**. The key insight is to use **binary search** to efficiently find the minimum value of `k`, combined with difference arrays to quickly apply range updates.

**Approach**

The solution uses binary search on the number of queries. For each potential value of `k`, we check if applying the first `k` queries can reduce all elements to zero.
To efficiently check this, use a difference array technique:

1. Binary Search: Search for the smallest `k` where applying the first `k` queries makes the array all zeros.
2. For each query `[left, right, val]`, instead of updating each element in the range, use a difference array approach:
    - Add `val` at position `left`
    - Subtract `val` at position `right+1`
    - The cumulative sum at any position then represents the total possible decrement
3. After applying `k` queries via the difference array, check if the cumulative decrements at each position are sufficient to reduce the corresponding element to zero.

**Complexity**

- Time complexity: O((n + q) * log q)

- Space complexity: O(n)

_Explanation source: [original post](https://leetcode.com/problems/zero-array-transformation-ii/solutions/6531047/)_

```java
import java.util.*;

public class Solution3356_ZeroArrayTransformationIi_Approach3 {
    public int minZeroArray(int[] nums, int[][] queries) {
        int n = nums.length;
        
        if (Arrays.stream(nums).allMatch(x -> x == 0)) return 0;
        int left = 1, right = queries.length;
        if (!canMakeZeroArray(right, nums, queries)) return -1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (canMakeZeroArray(mid, nums, queries)) right = mid;
            else left = mid + 1;
        }
        return left;
    }

    private boolean canMakeZeroArray(int k, int[] nums, int[][] queries) {
        int n = nums.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < k; i++) {
            int left = queries[i][0], right = queries[i][1], val = queries[i][2];
            diff[left] += val;
            diff[right + 1] -= val;
        }
        int currVal = 0;
        for (int i = 0; i < n; i++) {
            currVal += diff[i];
            if (currVal < nums[i]) return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3356_ZeroArrayTransformationIi_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3356_zero_array_transformation_ii/java/Solution3356_ZeroArrayTransformationIi_Approach1Test.java)
- [`Solution3356_ZeroArrayTransformationIi_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3356_zero_array_transformation_ii/java/Solution3356_ZeroArrayTransformationIi_Approach2Test.java)
- [`Solution3356_ZeroArrayTransformationIi_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_3356_zero_array_transformation_ii/java/Solution3356_ZeroArrayTransformationIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
