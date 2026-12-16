<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3097 — Shortest Subarray With OR at Least K II

### *Sliding Window & Two Pointers · Array, Bit Manipulation, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3097** | 🟡 Medium | Array, Bit Manipulation, Sliding Window | [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1.java`](./Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1.java) · [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2.java`](./Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of **non-negative** integers and an integer `k`.

An array is called **special** if the bitwise `OR` of all of its elements is **at least** `k`.

Return _the length of the**shortest** **special** **non-empty** subarray of_ `nums`, _or return_ `-1` _if no special subarray exists_.

**Example 1:**

**Input:** nums = [1,2,3], k = 2

**Output:** 1

**Explanation:**

The subarray `[3]` has `OR` value of `3`. Hence, we return `1`.

**Example 2:**

**Input:** nums = [2,1,8], k = 10

**Output:** 3

**Explanation:**

The subarray `[2,1,8]` has `OR` value of `11`. Hence, we return `3`.

**Example 3:**

**Input:** nums = [1,2], k = 0

**Output:** 1

**Explanation:**

The subarray `[1]` has `OR` value of `1`. Hence, we return `1`.

**Constraints:**

  * `1 <= nums.length <= 2 * 10^5`
  * `0 <= nums[i] <= 10^9`
  * `0 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1.java`](./Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Bitwise OR will never unset an already set bit. It may set some new bits. So, bitwise OR is always non-decreasing.

Let\'s say we have a fixed length variable `len`. How can we check that there exists a special subarray of length `len`? We can calculate bitwise OR of all subarrays of length `len` but this will result in TLE. We need to use sliding window of subarrays of length `len`.

Suppose we calculate the bitwise OR of first `len` elements:

If this `num >= k`, then we can just return `true` that we have found a special subarray of length `len`. If not, we will check for next window:

How can we get `num\'` from `num` without traversing on `len` elements again? How can we use the already calculated value of `nums[1] | ... | nums[len - 1]`?

We need a strategy to remove the element `nums[0]` which is not in our window anymore. But to remove it, we can not just unset the bits in bitwise OR that are set in `nums[0]`. Because those bits might be set in some elements of `nums[1] ... nums[len - 1]` too. **Hence we need to track, for each of 32 bits, the count of elements in which that particular bit is set.** And then, we can decrement the count by 1 for those bits which are set in `nums[0]`.

Rest part of the problem is classic sliding window/binary search.

**Approach 1: Binary Search on Subarray Length**

For a given length `len`, we can find if there exists a special subarray of length `len` in linear time using above mentioned approach.

Recall that bitwise OR is non-decreasing in nature. So, if we have checked and we know that there exists a special subarray of length `len`, then we can say that there will always exist special subarrays of length greater than `len`. So, we can continue our search of smallest length in range `[1, len]`. Whereas, if we have checked and we know that there is no special subarray of length `len`, then we can never find a special subarray of lengths smaller than `len`. So, we can continue our search of smallest length in range `[len + 1, n]`.

This gives the possibility of applying binary search on subarray length. For each iteration of binary search, we will check for subarrays of length `len` in linear time, and this will be done at most $\\log n$ times.

**Complexity**

- Time complexity: $O(n \\log n)$
  - There are at most $\\log n$ iterations of binary search. In each iteration, we call `isSpecial()` function which takes $O(n)$ time.
- Space complexity: $O(32) \\approx O(1)$

**Approach 2: Sliding Window**

Using the same strategy of removing element from window, can we use two pointers to keep track of current window?

Suppose we want to find the minimum length special subarray ending at index `end`. We have our current window `[0, end]` (both inclusive) and it\'s bitwise OR array (of size 32) and bitwise OR value `num`.

If `num < k` then we expand the window by `[0, end + 1]` by adding `nums[end + 1]` to the window. We keep doing it and once we reach a special subarray for which `num >= k`, then we have found one possible answer for some `[0, end\']`. Now, in order to achieve minimum length, we can try to shrink the window from left side until the special condition `num >= k` is satisfied.

Let\'s say, we shrunk the window as much as we could and reached a position `[start\' + 1, end\']` where `num < k` (special condition became `false`). We know that the condition was `true` for window `[start\', end\']` and hence we had found a possible answer `end\' - start\' + 1` (size of window `[start\', end\']`).

Therefore, when we will go to find the special subarray ending at index `end\' + 1`, we will add `nums[end\' + 1]` to the window, **and we can safely start from `start\' + 1` itself instead of starting from complete 0.** Because we have already found a possible answer `end\' - start\' + 1`, we will only check for sizes smaller than it.

This gives the idea of using two pointers for sliding window.

**Complexity**

- Time complexity: $O(n)$
- Space complexity: $O(32) \\approx O(1)$

_Explanation source: [original post](https://leetcode.com/problems/shortest-subarray-with-or-at-least-k-ii/solutions/4948082/)_

```java
import java.util.*;

public class Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1 {

    public int minimumSubarrayLength(int[] nums, int k) {
        int left = 1;
        int right = nums.length;
        int minLength = -1;

        // Binary search on the length of subarray
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (hasValidSubarray(nums, k, mid)) {
                minLength = mid;
                right = mid - 1; // Try to find smaller length
            } else {
                left = mid + 1; // Try larger length
            }
        }

        return minLength;
    }

    // Checks if there exists a subarray of given length whose bitwise OR is >= k
    private boolean hasValidSubarray(
        int[] nums,
        int targetSum,
        int windowSize
    ) {
        int arrayLength = nums.length;
        int[] bitCounts = new int[32]; // Tracks count of set bits at each position

        // Sliding window approach
        for (int right = 0; right < arrayLength; right++) {
            // Add current number to window
            updateBitCounts(bitCounts, nums[right], 1);

            // Remove leftmost number if window exceeds size
            if (right >= windowSize) {
                updateBitCounts(bitCounts, nums[right - windowSize], -1);
            }

            // Check if current window is valid
            if (
                right >= windowSize - 1 &&
                convertBitCountsToNumber(bitCounts) >= targetSum
            ) {
                return true;
            }
        }
        return false;
    }

    // Updates bit count array when adding/removing a number from window
    private void updateBitCounts(int[] bitCounts, int number, int delta) {
        for (int bitPosition = 0; bitPosition < 32; bitPosition++) {
            // Check if bit is set at current position
            if (((number >> bitPosition) & 1) != 0) {
                bitCounts[bitPosition] += delta;
            }
        }
    }

    // Converts bit count array back to number using OR operation
    private int convertBitCountsToNumber(int[] bitCounts) {
        int number = 0;
        for (int bitPosition = 0; bitPosition < 32; bitPosition++) {
            if (bitCounts[bitPosition] != 0) {
                number |= 1 << bitPosition;
            }
        }
        return number;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2.java`](./Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2.java)

```java
import java.util.*;

public class Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2 {

    public int minimumSubarrayLength(int[] nums, int k) {
        int minLength = Integer.MAX_VALUE;
        int windowStart = 0;
        int windowEnd = 0;
        int[] bitCounts = new int[32]; // Tracks count of set bits at each position

        // Expand window until end of array
        while (windowEnd < nums.length) {
            // Add current number to window
            updateBitCounts(bitCounts, nums[windowEnd], 1);

            // Contract window while OR value is valid
            while (
                windowStart <= windowEnd &&
                convertBitCountsToNumber(bitCounts) >= k
            ) {
                // Update minimum length found so far
                minLength = Math.min(minLength, windowEnd - windowStart + 1);

                // Remove leftmost number and shrink window
                updateBitCounts(bitCounts, nums[windowStart], -1);
                windowStart++;
            }

            windowEnd++;
        }

        return minLength == Integer.MAX_VALUE ? -1 : minLength;
    }

    // Updates bit count array when adding/removing a number from window
    private void updateBitCounts(int[] bitCounts, int number, int delta) {
        for (int bitPosition = 0; bitPosition < 32; bitPosition++) {
            // Check if bit is set at current position
            if (((number >> bitPosition) & 1) != 0) {
                bitCounts[bitPosition] += delta;
            }
        }
    }

    // Converts bit count array back to number using OR operation
    private int convertBitCountsToNumber(int[] bitCounts) {
        int result = 0;
        for (int bitPosition = 0; bitPosition < 32; bitPosition++) {
            if (bitCounts[bitPosition] != 0) {
                result |= 1 << bitPosition;
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3097_shortest_subarray_with_or_at_least_k_ii/java/Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach1Test.java)
- [`Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3097_shortest_subarray_with_or_at_least_k_ii/java/Solution3097_ShortestSubarrayWithOrAtLeastKIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
