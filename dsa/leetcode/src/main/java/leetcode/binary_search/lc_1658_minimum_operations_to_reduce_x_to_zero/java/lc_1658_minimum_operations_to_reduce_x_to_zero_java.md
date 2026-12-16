<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1658 — Minimum Operations to Reduce X to Zero

### *Binary Search · Array, Hash Table, Binary Search, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1658** | 🟡 Medium | Array, Hash Table, Binary Search, Sliding Window, Prefix Sum | [`Solution1658_MinimumOperationsToReduceXToZero_Approach1.java`](./Solution1658_MinimumOperationsToReduceXToZero_Approach1.java) · [`Solution1658_MinimumOperationsToReduceXToZero_Approach2.java`](./Solution1658_MinimumOperationsToReduceXToZero_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `x`. In one operation, you can either remove the leftmost or the rightmost element from the array `nums` and subtract its value from `x`. Note that this **modifies** the array for future operations.

Return _the**minimum number** of operations to reduce _`x` _to**exactly**_ `0` _if it is possible_ _, otherwise, return_`-1`.

**Example 1:**
    
    
    **Input:** nums = [1,1,4,2,3], x = 5
    **Output:** 2
    **Explanation:** The optimal solution is to remove the last two elements to reduce x to zero.
    

**Example 2:**
    
    
    **Input:** nums = [5,6,7,8,9], x = 4
    **Output:** -1
    

**Example 3:**
    
    
    **Input:** nums = [3,2,20,1,1,3], x = 10
    **Output:** 5
    **Explanation:** The optimal solution is to remove the last three elements and the first two elements (5 operations in total) to reduce x to zero.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^4`
  * `1 <= x <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: ᯓ★ 100% Beats ⚡︎ • Master Sliding Window ★ Less Theory • Pookie POTD! ✈︎ — [`Solution1658_MinimumOperationsToReduceXToZero_Approach1.java`](./Solution1658_MinimumOperationsToReduceXToZero_Approach1.java)

#### 📝 Explanation

***Small daily improvements over time lead to stunning results!***

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

**⧉ Approach**

---
**ᯓ★ Complexity**

**Time complexity:**

**Space complexity:**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/solutions/8535339/)_

```java
import java.util.*;

public class Solution1658_MinimumOperationsToReduceXToZero_Approach1 {
    public int minOperations(int[] nums, int x) {

        int n = nums.length;
        int total = 0;
        for (int num : nums) total += num;

        int target = total - x;

        if (target < 0) return -1;
        if (target == 0) return n;

        int left = 0;
        int sum = 0;
        int longest = -1;

        for (int right = 0; right < n; right++) {
            sum += nums[right];

            while (left <= right && sum > target)
                sum -= nums[left++];

            if (sum == target)
                longest = Math.max(longest, right - left + 1);
        }

        return longest == -1 ? -1 : n - longest;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1658_MinimumOperationsToReduceXToZero_Approach2.java`](./Solution1658_MinimumOperationsToReduceXToZero_Approach2.java)

```java
import java.util.*;

public class Solution1658_MinimumOperationsToReduceXToZero_Approach2 {
    public int minOperations(int[] nums, int x) {
        int arrSum = IntStream.of(nums).sum();
        int target = arrSum - x, cur_sum = 0, max_win = -1, l = 0;

        for (int r = 0; r < nums.length; r++) {
            cur_sum += nums[r];

            while (l <= r && cur_sum > target) {
                cur_sum -= nums[l];
                l++;
            }

            if (cur_sum == target)
                max_win = Math.max(max_win, r - l + 1);
        }

        return max_win == -1 ? -1 : nums.length - max_win;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1658_MinimumOperationsToReduceXToZero_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1658_minimum_operations_to_reduce_x_to_zero/java/Solution1658_MinimumOperationsToReduceXToZero_Approach1Test.java)
- [`Solution1658_MinimumOperationsToReduceXToZero_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1658_minimum_operations_to_reduce_x_to_zero/java/Solution1658_MinimumOperationsToReduceXToZero_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
