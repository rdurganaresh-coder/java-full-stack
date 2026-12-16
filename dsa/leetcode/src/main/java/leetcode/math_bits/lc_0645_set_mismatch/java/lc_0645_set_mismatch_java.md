<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #645 — Set Mismatch

### *Bit Manipulation & Math · Array, Hash Table, Bit Manipulation, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#645** | 🟢 Easy | Array, Hash Table, Bit Manipulation, Sorting | [`Solution0645_SetMismatch.java`](./Solution0645_SetMismatch.java) | [Open Problem](https://leetcode.com/problems/set-mismatch/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a set of integers `s`, which originally contains all the numbers from `1` to `n`. Unfortunately, due to some error, one of the numbers in `s` got duplicated to another number in the set, which results in **repetition of one** number and **loss of another** number.

You are given an integer array `nums` representing the data status of this set after the error.

Find the number that occurs twice and the number that is missing and return _them in the form of an array_.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,4]
    **Output:** [2,3]
    

**Example 2:**
    
    
    **Input:** nums = [1,1]
    **Output:** [1,2]
    

**Constraints:**

  * `2 <= nums.length <= 10^4`
  * `1 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0645_SetMismatch.java`](./Solution0645_SetMismatch.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED**

---

---
**Approaches**

(Also explained in the code)

***Approach 1 - Brute Force
Approach 2 - Vector
Approach 3 - Set + sum
Approach 4 - Maps
Approach 5 - XOR Operation***

---
**Approach 1(Brute Force)**

1. **Initialization:**

    - Initialize variables `dup` and `missing` to -1. These will be used to store the duplicate and missing numbers.
1. **Iteration through Possible Numbers:**

    - Iterate through numbers from 1 to the length of the input array (`nums`).
1. **Count Occurrences:**

    - For each number, count the occurrences in the input array `nums` by iterating through it.
1. **Identify Duplicate and Missing:**

    - If the count is 2, set `dup` to the current number, indicating a duplicate.
    - If the count is 0, set `missing` to the current number, indicating a missing number.
1. **Return Result:**

    - After the iteration, return a vector containing the found duplicate (`dup`) and missing (`missing`) numbers.

**Complexity**

- Time complexity:
   $$O(n^2)$$

- Space complexity:
   $$O(1)$$

**Approach 2(Vector)**

1. **Array Initialization:**

    - Initialize a vector `v` of size `n+1` with all elements set to 0. This array will be used to keep track of the occurrences of each number.
1. **Count Occurrences:**

    - Iterate through the given `nums` array and update the count of each number in the `v` array.
1. **Identify Duplicate and Missing:**

    - Iterate through the `v` array.
        - If the count of a number is 2, it is the duplicate number.
        - If the count of a number is 0, it is the missing number.
1. **Return Result:**

    - Return a vector containing the duplicate and missing numbers.

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(n)$$

**Approach 3(Set + Sum)**

1. **Calculate Expected Sum:**

    - Calculate the expected sum of numbers from 1 to n using the formula `(n * (n + 1)) / 2`. This assumes no duplicates and no missing numbers.
1. **Calculate Array and Unique Sums:**

    - Calculate the sum of all elements in the array (`array_sum`).
    - Use an unordered_set (`s`) to get the unique elements in the array and calculate their sum (`unique_sum`).
1. **Find Missing and Duplicate:**

    - The difference between the expected sum and the unique sum gives the missing number (`missing`).
    - The difference between the array sum and the unique sum gives the duplicate number (`duplicate`).
1. **Return Result:**

    - Return a vector containing the duplicate and missing numbers.

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(n)$$

**Approach 4(Maps)**

1. Create an unordered_map `mp` to count the occurrences of numbers from 1 to n.
1. Iterate through numbers in the input vector `nums`:
    - Increment the count of each number in `mp`.
    - Decrement the count of each number in `mp`.
1. Iterate through the entries in mp:
    - Identify the number with a count of -1 as the duplicate.
    - Identify the number with a count of 1 as the missing number.

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(n)$$

**Approach 5(XOR Operation)**

1. Calculate the XOR of all numbers from 1 to n (denoted as `xorAll`) and the XOR of the array `nums` (denoted as `xorArray`).
1. XOR the `xorAll` and `xorArray` to obtain `xorResult`.
1. Find the rightmost set bit in `xorResult` and store it in `rightmostSetBit`.
1. Divide the numbers from 1 to n into two groups based on the rightmost set bit: `xorSet` for numbers with the set bit, and `xorNotSet` for numbers without the set bit.
1. XOR all numbers in `nums` with the rightmost set bit to find the duplicate and missing numbers.
1. Iterate through `nums` and compare each number with `xorSet`. If found, return `{xorSet, xorNotSet}`; otherwise, return `{xorNotSet, xorSet}`.

**Complexity**

- Time complexity:
   $$O(n)$$

- Space complexity:
   $$O(1)$$

**PLEASE UPVOTE IF IT HELPED**

---
---

---

_Explanation source: [original post](https://leetcode.com/problems/set-mismatch/solutions/4606092/)_

```java
import java.util.*;

public class Solution0645_SetMismatch {
    public int[] findErrorNums(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0645_SetMismatchTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0645_set_mismatch/java/Solution0645_SetMismatchTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
