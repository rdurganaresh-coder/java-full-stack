<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3171 — Find Subarray With Bitwise OR Closest to K

### *Trees & Tries · Array, Binary Search, Bit Manipulation, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3171** | 🔴 Hard | Array, Binary Search, Bit Manipulation, Segment Tree | [`Solution3171_FindSubarrayWithBitwiseOrClosestToK.java`](./Solution3171_FindSubarrayWithBitwiseOrClosestToK.java) | [Open Problem](https://leetcode.com/problems/find-subarray-with-bitwise-or-closest-to-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` and an integer `k`. You need to find a subarray of `nums` such that the **absolute difference** between `k` and the bitwise `OR` of the subarray elements is as**small** as possible. In other words, select a subarray `nums[l..r]` such that `|k - (nums[l] OR nums[l + 1] ... OR nums[r])|` is minimum.

Return the **minimum** possible value of the absolute difference.

A **subarray** is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**

**Input:** nums = [1,2,4,5], k = 3

**Output:** 0

**Explanation:**

The subarray `nums[0..1]` has `OR` value 3, which gives the minimum absolute difference `|3 - 3| = 0`.

**Example 2:**

**Input:** nums = [1,3,1,3], k = 2

**Output:** 1

**Explanation:**

The subarray `nums[1..1]` has `OR` value 3, which gives the minimum absolute difference `|3 - 2| = 1`.

**Example 3:**

**Input:** nums = [1], k = 10

**Output:** 9

**Explanation:**

There is a single subarray with `OR` value 1, which gives the minimum absolute difference `|10 - 1| = 9`.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Find Subarray With Bitwise OR Closest to K — [`Solution3171_FindSubarrayWithBitwiseOrClosestToK.java`](./Solution3171_FindSubarrayWithBitwiseOrClosestToK.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We need a subarray whose bitwise OR is as close as possible to k.

- OR is a monotonic operation → once a bit becomes 1, it never turns back to 0.

- If we extend the subarray, the OR value either stays the same or increases.

- Therefore, we can use a two-pointer (sliding window) approach, maintaining the OR dynamically.

Instead of recalculating the OR every time from scratch, we maintain a bit frequency array (bit[32]) to track how many numbers in the window contribute to each bit.

- Adding a number increases the bit counts.

- Removing a number decreases them.

- From this frequency array, we can reconstruct the OR efficiently.

This way, we can dynamically adjust the subarray [j..i] and check the absolute difference with k.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize:

    - bit[32] = counts of bits in current window.

    - Two pointers i (right) and j (left).

    - mini = ∞ for storing the minimum absolute difference.

2. xpand the window:

    - Add nums[i] to the bit count.

    - Compute current OR.

    - Update mini = min(mini, |k - OR|).

3. Shrink the window when OR >= k:

    - Remove nums[j] from bit count.

    - Recompute OR.

    - Update mini again.

    - Increment j.

4. Continue until i reaches the end.

5. Return mini.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Each element is added once and removed once $$O(n * 32)$$ = $$O(n)$$
(since 32 is constant for integer bit length).

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Only the bit frequency array of size 32 $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/find-subarray-with-bitwise-or-closest-to-k/solutions/7128158/)_

```java
import java.util.*;

public class Solution3171_FindSubarrayWithBitwiseOrClosestToK {
    private void add(int x, int[] bit) {
        for(int i = 0; i < 32; i++)
            if(((x >> i) & 1) == 1) bit[i]++;
    }

    private void remove(int x, int[] bit) {
        for(int i = 0; i < 32; i++)
            if(((x >> i) & 1) == 1) bit[i]--;
    }

    private int getOr(int[] bit) {
        int val = 0;
        for(int i = 0; i < 32; i++)
            if(bit[i] > 0) val |= (1 << i);
        return val;
    }

    public int minimumDifference(int[] nums, int k) {
        int n = nums.length;
        int[] bit = new int[32];
        int j = 0, ans = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++) {
            add(nums[i], bit);
            int currOr = getOr(bit);
            ans = Math.min(ans, Math.abs(currOr - k));

            while(j < i && currOr > k) {
                remove(nums[j], bit);
                currOr = getOr(bit);
                ans = Math.min(ans, Math.abs(currOr - k));
                j++;
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3171_FindSubarrayWithBitwiseOrClosestToKTest.java`](../../../../../../test/java/leetcode/trees/lc_3171_find_subarray_with_bitwise_or_closest_to_k/java/Solution3171_FindSubarrayWithBitwiseOrClosestToKTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
