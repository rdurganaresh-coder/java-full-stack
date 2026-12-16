<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1814 — Count Nice Pairs in an Array

### *Bit Manipulation & Math · Array, Hash Table, Math, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1814** | 🟡 Medium | Array, Hash Table, Math, Counting | [`Solution1814_CountNicePairsInAnArray.java`](./Solution1814_CountNicePairsInAnArray.java) | [Open Problem](https://leetcode.com/problems/count-nice-pairs-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` that consists of non-negative integers. Let us define `rev(x)` as the reverse of the non-negative integer `x`. For example, `rev(123) = 321`, and `rev(120) = 21`. A pair of indices `(i, j)` is **nice** if it satisfies all of the following conditions:

  * `0 <= i < j < nums.length`
  * `nums[i] + rev(nums[j]) == nums[j] + rev(nums[i])`



Return _the number of nice pairs of indices_. Since that number can be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** nums = [42,11,1,97]
    **Output:** 2
    **Explanation:** The two pairs are:
     - (0,3) : 42 + rev(97) = 42 + 79 = 121, 97 + rev(42) = 97 + 24 = 121.
     - (1,2) : 11 + rev(1) = 11 + 1 = 12, 1 + rev(11) = 1 + 11 = 12.
    

**Example 2:**
    
    
    **Input:** nums = [13,10,35,24,76]
    **Output:** 4
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1814_CountNicePairsInAnArray.java`](./Solution1814_CountNicePairsInAnArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- We have an array of non-negative integers.
- We\'re looking for pairs of indices (i, j) where a specific condition is satisfied.
- The condition involves the sum of a number and its reverse (digits reversed).
- More precisely, for indices i and j (where i < j):
- Original condition: $$nums[i] + rev(nums[j]) == nums[j] + rev(nums[i])$$
- Modified condition: We simplify this by creating a new array, subtracting the reverse from each number, and storing the differences, $$nums[i] - rev(nums[i]) == nums[j] - rev(nums[j])$$.
- For each number in the original array, we create a new array by subtracting its reverse from itself.
- To efficiently count pairs, we sort the new array. This helps group numbers with the same differences together.
- We count how many times each unique difference appears consecutively in the sorted array.
- This count represents the number of pairs that satisfy the modified condition.
- We use these counts to calculate the total number of pairs satisfying the modified condition.
- This involves counting combinations, essentially determining how many ways we can choose pairs from the counted occurrences.
- Since the result might be a large number, we take the answer modulo $$10^9 + 7$$ to keep it within a reasonable range.

**Approach**

- Define a function reverse to reverse the digits of a non-negative integer.
- Iterate through the array and subtract the reversed form of each number from the original number, updating the array with the differences.
- Sort the modified array to group identical differences together.
- Iterate through the sorted array to count the occurrences of each unique difference.
- Use the count of occurrences to calculate the number of pairs that meet the condition.
- Return the result modulo 10^9 + 7.

**Complexity**

- Time complexity: $$O(n log n)$$
- Space complexity: $$O(n)$$ for the modified array.

_Explanation source: [original post](https://leetcode.com/problems/count-nice-pairs-in-an-array/solutions/4311950/)_

```java
import java.util.*;

public class Solution1814_CountNicePairsInAnArray {
    public int countNicePairs(int[] nums) {
        int[] arr = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            arr[i] = nums[i] - rev(nums[i]);
        }
        
        Map<Integer, Integer> dic = new HashMap();
        int ans = 0;
        int MOD = (int) 1e9 + 7;
        for (int num : arr) {
            ans = (ans + dic.getOrDefault(num, 0)) % MOD;
            dic.put(num, dic.getOrDefault(num, 0) + 1);
        }
        
        return ans;
    }
    
    public int rev(int num) {
        int result = 0;
        while (num > 0) {
            result = result * 10 + num % 10;
            num /= 10;
        }
        
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1814_CountNicePairsInAnArrayTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1814_count_nice_pairs_in_an_array/java/Solution1814_CountNicePairsInAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
