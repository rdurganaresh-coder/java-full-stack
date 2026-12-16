<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2172 — Maximum AND Sum of Array

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2172** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Bitmask | [`Solution2172_MaximumAndSumOfArray.java`](./Solution2172_MaximumAndSumOfArray.java) | [Open Problem](https://leetcode.com/problems/maximum-and-sum-of-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n` and an integer `numSlots` such that `2 * numSlots >= n`. There are `numSlots` slots numbered from `1` to `numSlots`.

You have to place all `n` integers into the slots such that each slot contains at **most** two numbers. The **AND sum** of a given placement is the sum of the **bitwise** `AND` of every number with its respective slot number.

  * For example, the **AND sum** of placing the numbers `[1, 3]` into slot _`1`_ and `[4, 6]` into slot _`2`_ is equal to `(1 AND _1_) + (3 AND _1_) + (4 AND _2_) + (6 AND _2_) = 1 + 1 + 0 + 2 = 4`.



Return _the maximum possible**AND sum** of _`nums` _given_`numSlots` _slots._

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5,6], numSlots = 3
    **Output:** 9
    **Explanation:** One possible placement is [1, 4] into slot _1_ , [2, 6] into slot _2_ , and [3, 5] into slot _3_. 
    This gives the maximum AND sum of (1 AND _1_) + (4 AND _1_) + (2 AND _2_) + (6 AND _2_) + (3 AND _3_) + (5 AND _3_) = 1 + 0 + 2 + 2 + 3 + 1 = 9.
    

**Example 2:**
    
    
    **Input:** nums = [1,3,10,4,7,1], numSlots = 9
    **Output:** 24
    **Explanation:** One possible placement is [1, 1] into slot _1_ , [3] into slot _3_ , [4] into slot _4_ , [7] into slot _7_ , and [10] into slot _9_.
    This gives the maximum AND sum of (1 AND _1_) + (1 AND _1_) + (3 AND _3_) + (4 AND _4_) + (7 AND _7_) + (10 AND _9_) = 1 + 1 + 3 + 4 + 7 + 8 = 24.
    Note that slots 2, 5, 6, and 8 are empty which is permitted.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= numSlots <= 9`
  * `1 <= n <= 2 * numSlots`
  * `1 <= nums[i] <= 15`

---

## ☕ Java Solutions

### 💡 Approach 1: Maximum AND Sum using Bitmask Dynamic Programming & DFS — [`Solution2172_MaximumAndSumOfArray.java`](./Solution2172_MaximumAndSumOfArray.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
> We need to assign elements from nums into numSlots such that the sum of (num AND slotNumber) is maximized.
> Each slot can hold up to 2 numbers → So total numSlots * 2 positions.
> Use Bitmask + DP to explore all possible placements efficiently.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use Bitmask DP:

- Each bit in mask represents whether a position is filled or not.

- mask size = `numSlots * 2.`

2. DFS with Memoization:

- Try to place current number at every empty position.

- Calculate (nums[index] & slotNumber) and proceed recursively.

3. Store the result of each state in dp[mask] to avoid recomputation.

**Why Efficient?**

- Instead of brute force → Bitmask reduces repeated calculations.

- Memoization ensures each mask is calculated only once.

**In Short**

>→ Explore all possible placements using Bitmask + Recursion → Cache results → Maximize sum of (num & slot).

_Explanation source: [original post](https://leetcode.com/problems/maximum-and-sum-of-array/solutions/6621581/)_

```java
import java.util.*;

public class Solution2172_MaximumAndSumOfArray {
    public int maximumANDSum(int[] nums, int numSlots) {
        // Total positions available (each slot can have up to 2 numbers)
        int totalPositions = numSlots * 2;
        // Use memoization: dp[mask] stores the maximum AND sum from this state
        int[] dp = new int[1 << totalPositions];
        Arrays.fill(dp, -1);
        return dfs(nums, numSlots, 0, dp);
    }
    
    private int dfs(int[] nums, int numSlots, int mask, int[] dp) {
        int totalPositions = numSlots * 2;
        // index is the count of numbers already placed
        int index = Integer.bitCount(mask);
        if (index == nums.length) return 0;
        if (dp[mask] != -1) return dp[mask];
        
        int maxSum = 0;
        // Try to place nums[index] into any free slot position.
        for (int pos = 0; pos < totalPositions; pos++) {
            // If the current position is not used
            if ((mask & (1 << pos)) == 0) {
                // Determine slot number (1-indexed); each slot corresponds to two positions.
                int slot = pos / 2 + 1;
                // Calculate current AND value and add the result of further placements.
                int curr = (nums[index] & slot) + dfs(nums, numSlots, mask | (1 << pos), dp);
                maxSum = Math.max(maxSum, curr);
            }
        }
        
        dp[mask] = maxSum;
        return maxSum;
    }
  
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2172_MaximumAndSumOfArrayTest.java`](../../../../../../test/java/leetcode/dp/lc_2172_maximum_and_sum_of_array/java/Solution2172_MaximumAndSumOfArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
