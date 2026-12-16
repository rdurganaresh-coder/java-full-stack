<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1703 — Minimum Adjacent Swaps for K Consecutive Ones

### *Sliding Window & Two Pointers · Array, Greedy, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1703** | 🔴 Hard | Array, Greedy, Sliding Window, Prefix Sum | [`Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes.java`](./Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes.java) | [Open Problem](https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array, `nums`, and an integer `k`. `nums` comprises of only `0`'s and `1`'s. In one move, you can choose two **adjacent** indices and swap their values.

Return _the**minimum** number of moves required so that _`nums` _has_`k` _**consecutive** _`1` _'s_.

**Example 1:**
    
    
    **Input:** nums = [1,0,0,1,0,1], k = 2
    **Output:** 1
    **Explanation:** In 1 move, nums could be [1,0,0,0,_1_ ,_1_] and have 2 consecutive 1's.
    

**Example 2:**
    
    
    **Input:** nums = [1,0,0,0,0,0,1,1], k = 3
    **Output:** 5
    **Explanation:** In 5 moves, the leftmost 1 can be shifted right until nums = [0,0,0,0,0,_1_ ,_1_ ,_1_].
    

**Example 3:**
    
    
    **Input:** nums = [1,1,0,1], k = 2
    **Output:** 0
    **Explanation:** nums already has 2 consecutive 1's.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `nums[i]` is `0` or `1`.
  * `1 <= k <= sum(nums)`

---

## ☕ Java Solutions

### 💡 Approach 1: Solution : 1703. Minimum Adjacent Swaps for K Consecutive Ones, Beats 100% 🔥📈👾  — [`Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes.java`](./Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

First, notice that in order to move a 1 towards another position, the amount of moves required is just the number of 0\'s that you pass.

Then, notice that if you want to group k consecutive ones together, you can always keep at least one \'1\' in the same position, and moves other 1\'s around it towards this \'1\'.
Ex. 1001.
If you want to group 2 together, choosing to group them as 0110 is the same as grouping them as 1100 (kept left 1 at the same position).

Using these two observations, you only need to keep track of two things: the positions of the 1\'s, and how many 0\'s a \'1\' could pass if it were to move to another position.

For the latter, just use prefix sums. For the former, you can use two pointers.

First, let me define what I mean by \'center\'.
This means the \'1\' at this position stays at the same place, everything else moves towards this \'1\')
Ex. 10110101. If I want k=4, and I center at index 2, the end result will be 01111001, because the \'1\' at index 2 did not change positions. If I center at index 7, then the result will be 10001111, meaning the \'1\' at index 7 does not change position.

The idea is that if we were to center everything at one position, we could have a \'right\' pointer and a \'left\' pointer (right - left + 1 = k). This range, from left to right, defines all of the 1\'s that I want to currently make consecutive.

Then, you can just perform normal two pointers.
Note the edge case in my code "if (right == i && right+1 < n)". This is because, the right and left pointers define the range I want to make consecutive, and therefore must include the point I am centering all the 1\'s to!

Java

C++

_Explanation source: [original post](https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/solutions/987317/)_

```java
import java.util.*;

public class Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes {
    public int minMoves(int[] nums, int k) {
        int n = nums.length;
        int[] pos = new int[n];
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 1) 
                pos[m++] = i;
        }
        for (int i = 0; i < m; i++) 
            pos[i] = pos[i] - i;

        long[] prefixSum = new long[m + 1];

        for (int i = 0; i < m; i++) 
            prefixSum[i + 1] = prefixSum[i] + pos[i];

        long answer = Long.MAX_VALUE;
        for (int i = 0; i + k <= m; i++) {
            int mid = i + k / 2;
            long median = pos[mid];
            long left = median * (mid - i) - (prefixSum[mid] - prefixSum[i]);
            long right = (prefixSum[i + k] - prefixSum[mid + 1]) - median * (i + k - mid - 1);
            long cost = left + right;
            answer = Math.min(answer, cost);
        }

        return (int) answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1703_MinimumAdjacentSwapsForKConsecutiveOnesTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1703_minimum_adjacent_swaps_for_k_consecutive_ones/java/Solution1703_MinimumAdjacentSwapsForKConsecutiveOnesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
