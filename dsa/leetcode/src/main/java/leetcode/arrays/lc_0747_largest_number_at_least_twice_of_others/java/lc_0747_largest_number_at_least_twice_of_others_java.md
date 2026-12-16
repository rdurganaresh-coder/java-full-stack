<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #747 — Largest Number At Least Twice of Others

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#747** | 🟢 Easy | Array, Sorting | [`Solution0747_LargestNumberAtLeastTwiceOfOthers.java`](./Solution0747_LargestNumberAtLeastTwiceOfOthers.java) | [Open Problem](https://leetcode.com/problems/largest-number-at-least-twice-of-others/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` where the largest integer is **unique**.

Determine whether the largest element in the array is **at least twice** as much as every other number in the array. If it is, return _the**index** of the largest element, or return _`-1` _otherwise_.

**Example 1:**
    
    
    **Input:** nums = [3,6,1,0]
    **Output:** 1
    **Explanation:** 6 is the largest integer.
    For every other number in the array x, 6 is at least twice as big as x.
    The index of value 6 is 1, so we return 1.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** -1
    **Explanation:** 4 is less than twice the value of 3, so we return -1.
    

**Constraints:**

  * `2 <= nums.length <= 50`
  * `0 <= nums[i] <= 100`
  * The largest element in `nums` is unique.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0747_LargestNumberAtLeastTwiceOfOthers.java`](./Solution0747_LargestNumberAtLeastTwiceOfOthers.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/largest-number-at-least-twice-of-others/solutions/5026048/)_

```java
import java.util.*;

public class Solution0747_LargestNumberAtLeastTwiceOfOthers {
    public int dominantIndex(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0747_LargestNumberAtLeastTwiceOfOthersTest.java`](../../../../../../test/java/leetcode/arrays/lc_0747_largest_number_at_least_twice_of_others/java/Solution0747_LargestNumberAtLeastTwiceOfOthersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
