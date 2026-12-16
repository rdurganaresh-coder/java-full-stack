<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2023 — Number of Pairs of Strings With Concatenation Equal to Target

### *Strings · Array, Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2023** | 🟡 Medium | Array, Hash Table, String, Counting | [`Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget.java`](./Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget.java) | [Open Problem](https://leetcode.com/problems/number-of-pairs-of-strings-with-concatenation-equal-to-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of **digit** strings `nums` and a **digit** string `target`, return _the number of pairs of indices_`(i, j)`_(where_`i != j` _) such that the**concatenation** of _`nums[i] + nums[j]`_equals_`target`.

**Example 1:**
    
    
    **Input:** nums = ["777","7","77","77"], target = "7777"
    **Output:** 4
    **Explanation:** Valid pairs are:
    - (0, 1): "777" + "7"
    - (1, 0): "7" + "777"
    - (2, 3): "77" + "77"
    - (3, 2): "77" + "77"
    

**Example 2:**
    
    
    **Input:** nums = ["123","4","12","34"], target = "1234"
    **Output:** 2
    **Explanation:** Valid pairs are:
    - (0, 1): "123" + "4"
    - (2, 3): "12" + "34"
    

**Example 3:**
    
    
    **Input:** nums = ["1","1","1"], target = "11"
    **Output:** 6
    **Explanation:** Valid pairs are:
    - (0, 1): "1" + "1"
    - (1, 0): "1" + "1"
    - (0, 2): "1" + "1"
    - (2, 0): "1" + "1"
    - (1, 2): "1" + "1"
    - (2, 1): "1" + "1"
    

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i].length <= 100`
  * `2 <= target.length <= 100`
  * `nums[i]` and `target` consist of digits.
  * `nums[i]` and `target` do not have leading zeros.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget.java`](./Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Analysis:**

Let `N = nums.length`, `M` be the average size of the digits in `nums`, and `T = target.length()`, then each `startsWith()` cost time O(min(M, T)), therefore the total time is `O(N * M)`, space cost `O(N)`.

_Explanation source: [original post](https://leetcode.com/problems/number-of-pairs-of-strings-with-concatenation-equal-to-target/solutions/1499081/)_

```java
import java.util.*;

public class Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget {
    public int numOfPairs(String[] nums, String target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTargetTest.java`](../../../../../../test/java/leetcode/strings/lc_2023_number_of_pairs_of_strings_with_concatenation_equal_to_target/java/Solution2023_NumberOfPairsOfStringsWithConcatenationEqualToTargetTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
