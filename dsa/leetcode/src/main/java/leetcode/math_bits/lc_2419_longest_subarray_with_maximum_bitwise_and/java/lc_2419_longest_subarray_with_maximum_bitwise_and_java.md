<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2419 — Longest Subarray With Maximum Bitwise AND

### *Bit Manipulation & Math · Array, Bit Manipulation, Brainteaser*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2419** | 🟡 Medium | Array, Bit Manipulation, Brainteaser | [`Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach1.java`](./Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach1.java) · [`Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2.java`](./Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2.java) | [Open Problem](https://leetcode.com/problems/longest-subarray-with-maximum-bitwise-and/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of size `n`.

Consider a **non-empty** subarray from `nums` that has the **maximum** possible **bitwise AND**.

  * In other words, let `k` be the maximum value of the bitwise AND of **any** subarray of `nums`. Then, only subarrays with a bitwise AND equal to `k` should be considered.



Return _the length of the**longest** such subarray_.

The bitwise AND of an array is the bitwise AND of all the numbers in it.

A **subarray** is a contiguous sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,3,2,2]
    **Output:** 2
    **Explanation:**
    The maximum possible bitwise AND of a subarray is 3.
    The longest subarray with that value is [3,3], so we return 2.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 1
    **Explanation:**
    The maximum possible bitwise AND of a subarray is 4.
    The longest subarray with that value is [4], so we return 1.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach1.java`](./Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach1.java)

```java
import java.util.*;

public class Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach1 {

    public int longestSubarray(int[] nums) {
        int maxVal = 0, ans = 0, currentStreak = 0;

        for (int num : nums) {
            if (maxVal < num) {
                maxVal = num;
                ans = currentStreak = 0;
            }

            if (maxVal == num) {
                currentStreak++;
            } else {
                currentStreak = 0;
            }

            ans = Math.max(ans, currentStreak);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Longest Subarray With Maximum Bitwise AND [Python/C++/Java] — [`Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2.java`](./Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2.java)

#### 📝 Explanation

**Longest Subarray With Maximum Bitwise AND**

---
**Intuition**

The problem asks for the length of the longest subarray that has the maximum possible bitwise AND value. Let's break down the properties of the bitwise AND operation (`&`) to find a simple insight.

The key property of bitwise AND is that for any two positive integers `a` and `b`, the result `a & b` will always be **less than or equal to** both `a` and `b`.
`a & b <= min(a, b)`

When we extend this to a subarray of numbers, like `[n1, n2, n3, ...]`, the bitwise AND of all its elements (`n1 & n2 & n3 & ...`) can **never be greater than the smallest number in that subarray**.

So, what is the highest possible value we can get for a bitwise AND? It can't be larger than the maximum element in the entire input array, `nums`. Let's call this value `max_val`.

Can we actually achieve `max_val`? Yes! A subarray consisting of a single occurrence of `max_val` (e.g., `[max_val]`) will have a bitwise AND of `max_val`.

This leads to a powerful conclusion:
**The maximum possible bitwise AND value for any subarray is simply the maximum value present in the entire `nums` array.**

The problem now becomes much simpler: "Find the length of the longest contiguous subarray that contains only the number `max_val`."

---
**Approach**

Based on our intuition, the algorithm is straightforward:

1.  **Find the Maximum Value**: First, iterate through `nums` to find the highest number, `max_val`.
2.  **Find the Longest Streak**: Iterate through `nums` a second time to find the longest consecutive run of `max_val`.
3.  **Track Lengths**: We'll use two variables:
    - `max_len`: Stores the length of the longest streak found so far. Initialize to 0.
    - `current_len`: Stores the length of the current streak of `max_val`s.
4.  **Iterate and Count**:
    - If the current number is `max_val`, we are in a streak, so we increment `current_len`.
    - If the current number is *not* `max_val`, the streak is broken. We must then:
        a. Update our overall `max_len` by comparing it with the `current_len` of the streak that just ended (`max_len = max(max_len, current_len)`).
        b. Reset `current_len` to 0.
5.  **Final Check**: After the loop finishes, we perform one last `max_len = max(max_len, current_len)` check. This is crucial for cases where the longest streak is at the very end of the array.
6.  **Return**: The final `max_len` is our answer.

---
**Visualization (Example: `nums = [1, 2, 3, 3, 2, 2]`)**

1.  **Find `max_val`**: The maximum value in the array is `3`.
2.  **Find Longest Streak of `3`**:

| Current Number (`num`) | Is `num == 3`? | `current_len` (Action) | `max_len` (After Action) |
| :------------------- | :------------- | :--------------------- | :----------------------- |
| - (Start)            | -              | 0                      | 0                        |
| 1                    | No             | Reset to 0             | `max(0, 0) = 0`          |
| 2                    | No             | Reset to 0             | `max(0, 0) = 0`          |
| 3                    | Yes            | Increment to 1         | 0                        |
| 3                    | Yes            | Increment to 2         | 0                        |
| 2                    | No             | Reset to 0             | `max(0, 2) = 2`          |
| 2                    | No             | Reset to 0             | `max(2, 0) = 2`          |
| - (End of Loop)      | -              | 0                      | `max(2, 0) = 2`          |

The final answer is `2`.

---
**Complexity Analysis**

- **Time Complexity (TC): O(N)**
    We perform two main passes over the array: one to find the maximum element (`O(N)`) and a second to find the longest streak (`O(N)`). The total time is `O(N) + O(N) = O(2N)`, which simplifies to `O(N)`.

- **Space Complexity (SC): O(1)**
    We only use a few extra variables (`max_val`, `max_len`, `current_len`) to store single values. The space required does not grow with the size of the input array.

---

_Explanation source: [original post](https://leetcode.com/problems/longest-subarray-with-maximum-bitwise-and/solutions/7021909/)_

```java
import java.util.*;

public class Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2 {
    public int longestSubarray(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        // 1. Find the maximum value in the array.
        int maxVal = 0;
        for (int num : nums) {
            if (num > maxVal) {
                maxVal = num;
            }
        }
        
        // 2. Find the length of the longest subarray of maxVal.
        int maxLen = 0;
        int currentLen = 0;
        
        for (int num : nums) {
            if (num == maxVal) {
                currentLen++;
            } else {
                maxLen = Math.max(maxLen, currentLen);
                currentLen = 0;
            }
        }
        
        // 3. Final check for a trailing streak.
        return Math.max(maxLen, currentLen);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2419_longest_subarray_with_maximum_bitwise_and/java/Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach1Test.java)
- [`Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2419_longest_subarray_with_maximum_bitwise_and/java/Solution2419_LongestSubarrayWithMaximumBitwiseAnd_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
