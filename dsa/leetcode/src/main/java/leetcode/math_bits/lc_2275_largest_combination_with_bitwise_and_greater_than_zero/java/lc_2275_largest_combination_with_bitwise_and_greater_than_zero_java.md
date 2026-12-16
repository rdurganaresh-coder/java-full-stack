<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2275 — Largest Combination With Bitwise AND Greater Than Zero

### *Bit Manipulation & Math · Array, Hash Table, Bit Manipulation, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2275** | 🟡 Medium | Array, Hash Table, Bit Manipulation, Counting | [`Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1.java`](./Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1.java) · [`Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2.java`](./Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2.java) | [Open Problem](https://leetcode.com/problems/largest-combination-with-bitwise-and-greater-than-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **bitwise AND** of an array `nums` is the bitwise AND of all integers in `nums`.

  * For example, for `nums = [1, 5, 3]`, the bitwise AND is equal to `1 & 5 & 3 = 1`.
  * Also, for `nums = [7]`, the bitwise AND is `7`.



You are given an array of positive integers `candidates`. Compute the **bitwise AND** for all possible **combinations** of elements in the `candidates` array.

Return _the size of the**largest** combination of _`candidates` _with a bitwise AND**greater** than _`0`.

**Example 1:**
    
    
    **Input:** candidates = [16,17,71,62,12,24,14]
    **Output:** 4
    **Explanation:** The combination [16,17,62,24] has a bitwise AND of 16 & 17 & 62 & 24 = 16 > 0.
    The size of the combination is 4.
    It can be shown that no combination with a size greater than 4 has a bitwise AND greater than 0.
    Note that more than one combination may have the largest size.
    For example, the combination [62,12,24,14] has a bitwise AND of 62 & 12 & 24 & 14 = 8 > 0.
    

**Example 2:**
    
    
    **Input:** candidates = [8,8]
    **Output:** 2
    **Explanation:** The largest combination [8,8] has a bitwise AND of 8 & 8 = 8 > 0.
    The size of the combination is 2, so we return 2.
    

**Constraints:**

  * `1 <= candidates.length <= 10^5`
  * `1 <= candidates[i] <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1.java`](./Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The problem asks us to find the largest combination of numbers in the list candidates whose AND is greater than 0 so if all the numbers in a combination has a ith bit set , it means their AND will surely be greater than 0 , so the problem breaks down to find the largest combination of numbers in the list candidates where a specific bit position (from 0 to 31) is set to 1. In other words, we want to find the maximum number of elements in candidates that share a common bit position set to 1.

**Approach**

1) Initialize Variables:

- We start by defining a variable ans to store the maximum count of elements that share the same bit position with a bit set to 1.
2) Iterate Over Bit Positions:

- Since integers are 32 bits in length, we loop from 0 to 31 to cover all possible bit positions.
3) Count Set Bits for Each Position:

- For each bit position i (from 0 to 31), we count how many elements in candidates have that specific bit set to 1.
- To check if the i-th bit of a number candidate is set, we use the expression candidate & (1 << i).
  -  1 << i shifts 1 to the i-th bit position, creating a mask (like 00010000 for i = 4).
  -  candidate & (1 << i) checks if this bit is set by applying the mask; if the result is non-zero, then this bit is set in candidate.
4) Update Maximum Count:

- After counting the elements with the i-th bit set, we update ans to hold the maximum of ans and cnt.
5) Return the Result:

- After iterating over all bit positions, ans holds the largest combination of elements with a common set bit, which is returned as the answer.

**Complexity**

- Time complexity:
O(n*32) where n is the size of candidates

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/largest-combination-with-bitwise-and-greater-than-zero/solutions/6017268/)_

```java
import java.util.*;

public class Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1 {

    public int largestCombination(int[] candidates) {
        // Initialize an array to store the count of each bit position.
        int[] bitCount = new int[24];
        for (int i = 0; i < 24; i++) {
            for (int num : candidates) {
                // Check if the i-th bit is set.
                if ((num & (1 << i)) != 0) {
                    bitCount[i]++;
                }
            }
        }
        // Return the maximum count.
        int max = 0;
        for (int count : bitCount) {
            if (count > max) {
                max = count;
            }
        }
        return max;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2.java`](./Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2.java)

```java
import java.util.*;

public class Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2 {

    public int largestCombination(int[] candidates) {
        int maxCount = 0; // Variable to track the maximum count of set bits.
        for (int i = 0; i < 24; i++) {
            int count = 0; // Count of numbers with the i-th bit set.
            for (int num : candidates) {
                if ((num & (1 << i)) != 0) { // Check if the i-th bit is set.
                    count++;
                }
            }
            maxCount = Math.max(maxCount, count); // Update the maximum count.
        }
        return maxCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2275_largest_combination_with_bitwise_and_greater_than_zero/java/Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1Test.java)
- [`Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2275_largest_combination_with_bitwise_and_greater_than_zero/java/Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
