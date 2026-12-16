<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1712 — Ways to Split Array Into Three Subarrays

### *Binary Search · Array, Two Pointers, Binary Search, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1712** | 🟡 Medium | Array, Two Pointers, Binary Search, Prefix Sum | [`Solution1712_WaysToSplitArrayIntoThreeSubarrays.java`](./Solution1712_WaysToSplitArrayIntoThreeSubarrays.java) | [Open Problem](https://leetcode.com/problems/ways-to-split-array-into-three-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A split of an integer array is **good** if:

  * The array is split into three **non-empty** contiguous subarrays - named `left`, `mid`, `right` respectively from left to right.
  * The sum of the elements in `left` is less than or equal to the sum of the elements in `mid`, and the sum of the elements in `mid` is less than or equal to the sum of the elements in `right`.



Given `nums`, an array of **non-negative** integers, return _the number of**good** ways to split_ `nums`. As the number may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** 1
    **Explanation:** The only good way to split nums is [1] [1] [1].

**Example 2:**
    
    
    **Input:** nums = [1,2,2,2,5,0]
    **Output:** 3
    **Explanation:** There are three good ways of splitting nums:
    [1] [2] [2,2,5,0]
    [1] [2,2] [2,5,0]
    [1,2] [2,2] [5,0]
    

**Example 3:**
    
    
    **Input:** nums = [3,2,1]
    **Output:** 0
    **Explanation:** There is no good way to split nums.

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Solution approach: Ways to split array into three subarray — [`Solution1712_WaysToSplitArrayIntoThreeSubarrays.java`](./Solution1712_WaysToSplitArrayIntoThreeSubarrays.java)

#### 📝 Explanation

**Intuition**

We are asked to split the array into three contiguous non-empty parts: **left**, **mid**, and **right**, such that:

* `sum(left) <= sum(mid) <= sum(right)`

A brute force method checking all possible splits would take `O(n^2)` time and won't scale to large inputs (up to `10^5` elements). So we need an optimized way.

The idea is to:

* Use a **prefix sum** array to compute subarray sums in constant time.
* For each possible **end of left subarray**, use **binary search** to efficiently find valid ranges for the **mid subarray**.

---

**Approach**

1. **Build a prefix sum array**:
   This allows us to get the sum of any subarray in O(1) time using:

2. **Iterate through possible `i` values (end of left subarray)**:
   For each `i`, we want to find all `j` (start of right subarray) such that:

   * `sum(left) <= sum(mid)`
   * `sum(mid) <= sum(right)`

   We apply **two binary searches** to find:

   * The **first** `j` that satisfies `sum(left) <= sum(mid)`
   * The **last** `j` that satisfies `sum(mid) <= sum(right)`

3. **Count valid splits**:
   The number of valid ways to split for a given `i` is `last - first + 1`. We sum this for all `i`.

4. **Take modulo `10^9 + 7`** for the result, as required by the problem.

---

**Complexity**

* **Time complexity:**
  $O(n \log n)$
  We loop through `n` indices and for each, do two binary searches (each O(log n)).

* **Space complexity:**
  $O(n)$
  Only extra space used is the prefix sum array.

---

_Explanation source: [original post](https://leetcode.com/problems/ways-to-split-array-into-three-subarrays/solutions/7018293/)_

```java
import java.util.*;

public class Solution1712_WaysToSplitArrayIntoThreeSubarrays {
    public int waysToSplit(int[] nums) {
        int MOD = 1_000_000_007;
        int n = nums.length;

        // Step 1: Build prefix sum array
        int[] prefix = new int[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        int totalWays = 0;

        // Step 2: Iterate through the first cut position (i)
        // i is the end index of the left subarray
        for (int i = 0; i < n - 2; i++) {
            int leftSum = prefix[i];

            // Step 3a: Binary search to find first valid j (start of right subarray)
            int low = i + 1;
            int high = n - 2;
            int first = -1;

            while (low <= high) {
                int mid = low + (high - low) / 2;
                int midSum = prefix[mid] - prefix[i];

                if (midSum >= leftSum) {
                    // Valid mid found; try to find an earlier one
                    first = mid;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            // If no valid j found, skip this i
            if (first == -1) continue;

            // Step 3b: Binary search to find last valid j
            low = first;
            high = n - 2;
            int last = -1;

            while (low <= high) {
                int mid = low + (high - low) / 2;
                int midSum = prefix[mid] - prefix[i];
                int rightSum = prefix[n - 1] - prefix[mid];

                if (midSum <= rightSum) {
                    // Valid mid found; try to find a later one
                    last = mid;
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            // Step 4: Add number of valid splits for this i
            if (last != -1) {
                totalWays = (totalWays + (last - first + 1)) % MOD;
            }
        }

        return totalWays;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1712_WaysToSplitArrayIntoThreeSubarraysTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1712_ways_to_split_array_into_three_subarrays/java/Solution1712_WaysToSplitArrayIntoThreeSubarraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
