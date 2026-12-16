<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2367 — Number of Arithmetic Triplets

### *Sliding Window & Two Pointers · Array, Hash Table, Two Pointers, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2367** | 🟢 Easy | Array, Hash Table, Two Pointers, Enumeration | [`Solution2367_NumberOfArithmeticTriplets.java`](./Solution2367_NumberOfArithmeticTriplets.java) | [Open Problem](https://leetcode.com/problems/number-of-arithmetic-triplets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** , **strictly increasing** integer array `nums` and a positive integer `diff`. A triplet `(i, j, k)` is an **arithmetic triplet** if the following conditions are met:

  * `i < j < k`,
  * `nums[j] - nums[i] == diff`, and
  * `nums[k] - nums[j] == diff`.



Return _the number of unique**arithmetic triplets**._

**Example 1:**
    
    
    **Input:** nums = [0,1,4,6,7,10], diff = 3
    **Output:** 2
    **Explanation:**
    (1, 2, 4) is an arithmetic triplet because both 7 - 4 == 3 and 4 - 1 == 3.
    (2, 4, 5) is an arithmetic triplet because both 10 - 7 == 3 and 7 - 4 == 3. 
    

**Example 2:**
    
    
    **Input:** nums = [4,5,6,7,8,9], diff = 2
    **Output:** 2
    **Explanation:**
    (0, 2, 4) is an arithmetic triplet because both 8 - 6 == 2 and 6 - 4 == 2.
    (1, 3, 5) is an arithmetic triplet because both 9 - 7 == 2 and 7 - 5 == 2.
    

**Constraints:**

  * `3 <= nums.length <= 200`
  * `0 <= nums[i] <= 200`
  * `1 <= diff <= 50`
  * `nums` is **strictly** increasing.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2367_NumberOfArithmeticTriplets.java`](./Solution2367_NumberOfArithmeticTriplets.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The "Number of Arithmetic Triplets" problem requires finding triplets in a given sorted array nums such that two consecutive differences match a given value diff. This problem tests our ability to efficiently find specific sequences in an array that meet certain numerical criteria. Given the constraints and the strictly increasing nature of the array, multiple methods can be employed, each with different trade-offs in terms of time and space efficiency.
**Approach**

<!-- Describe your approach to solving the problem. -->
**1. Brute force**

 The most straightforward approach is a brute force method using three nested loops. This method iteratively checks every possible triplet to see if the consecutive differences match \'**diff**\'. However, this approach has a cubic time complexity O(n^3), making it inefficient for larger arrays.
1. Iterate over each element as a potential first element of the triplet
2. Use a second loop to find a middle element that is greater than the first element by \'**diff**\'
3. Use a third loop to find a third element that is greater than the second element by \'**diff**\'.
4. Count each valid triple.

**2. Array**

A slightly more refined approach involves using the \'**find**\' function for the array. This reduces the nesting of llops to one, but each call to \'**find**\' is O(n), leading to overall complexity of O(n^2)

1. For each element in the array, use \'**find**\' to check if there exists another element exactly \'diff\' away.
2. If such an element exists, use \'**find**\' again to check for a third element another \'diff\' away.
3. Count valid sequences.

**3. Hashmap**

Using a hashmap significantly speeds up the search processes by allowing constant-time complexity lookups. This method achieves O(n) time complexity by trading off with O(n) space complexity.

1. First, map each number to its index in the array.
2. For each number in the array, check if the next two sequential differences of \'**diff**\' exist in the map.
3. If both exist, count this as a valid triplet.

**4. Unordered Set**

Similarly to the hashmap, using an unordered set allows for constant-time complexity lookups for existence but does not concern itself with indices. It also operates in O(n) time and O(n) space.
1. Store all numbers in an unordered set for quick lookup.
2. or each number, check if it is the first in a valid triplet by looking up the two necessary succeeding numbers formed by adding \'**diff**\' twice.
3. Count each valid sequence.

**5. Binary Search**

Using binary search leverages the sorted nature of the array to check for the existence of required numbers with O(log n) complexity per search, resulting in an overall complexity of O(n log n).
1. For each number, perform a binary search to find the next number in the sequence.
2. If found, perform another binary search for the third number.
3. Count each valid triplet found this way.

This approach is particularly useful when space is at a premium, as it avoids the need for additional data structures beyond the input array itself, making it ideal for scenarios where maintaining a low memory footprint is crucial.

**Complexity**

**1. Brute Force**

- Time complexity: O(n^3)
- Space complexity: O(1)
**2. Array**

- Time complexity: O(n^2)
- Space complexity: O(1)
**3. Hashmap**

- Time complexity: O(n)
- Space complexity: O(n)
**4. Unordered Set**

- Time complexity: O(n)
- Space complexity: O(n)
**5. Binary Search**

- Time complexity: O(n log n)
- Space complexity: O(1)
**1. Brute Force**

**2. Array**

**3. Hashmap**

**4. Unordered Set**

**5. Binary Search**

**If you found my solution useful, I\'d truly appreciate your upvote. Your support encourages me to keep sharing more solutions. Thank you!!!**

_Explanation source: [original post](https://leetcode.com/problems/number-of-arithmetic-triplets/solutions/5049086/)_

```java
import java.util.*;

public class Solution2367_NumberOfArithmeticTriplets {
    public int arithmeticTriplets(int[] nums, int diff) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2367_NumberOfArithmeticTripletsTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2367_number_of_arithmetic_triplets/java/Solution2367_NumberOfArithmeticTripletsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
