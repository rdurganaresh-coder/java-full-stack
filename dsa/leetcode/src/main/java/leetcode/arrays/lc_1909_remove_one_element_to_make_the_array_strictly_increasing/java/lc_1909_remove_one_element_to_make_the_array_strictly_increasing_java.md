<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1909 — Remove One Element to Make the Array Strictly Increasing

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1909** | 🟢 Easy | Array | [`Solution1909_RemoveOneElementToMakeTheArrayStrictlyIncreasing.java`](./Solution1909_RemoveOneElementToMakeTheArrayStrictlyIncreasing.java) | [Open Problem](https://leetcode.com/problems/remove-one-element-to-make-the-array-strictly-increasing/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** integer array `nums`, return `true` _if it can be made**strictly increasing** after removing **exactly one** element, or _`false` _otherwise. If the array is already strictly increasing, return_`true`.

The array `nums` is **strictly increasing** if `nums[i - 1] < nums[i]` for each index `(1 <= i < nums.length).`

**Example 1:**
    
    
    **Input:** nums = [1,2,_10_ ,5,7]
    **Output:** true
    **Explanation:** By removing 10 at index 2 from nums, it becomes [1,2,5,7].
    [1,2,5,7] is strictly increasing, so return true.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,1,2]
    **Output:** false
    **Explanation:**
    [3,1,2] is the result of removing the element at index 0.
    [2,1,2] is the result of removing the element at index 1.
    [2,3,2] is the result of removing the element at index 2.
    [2,3,1] is the result of removing the element at index 3.
    No resulting array is strictly increasing, so return false.

**Example 3:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** false
    **Explanation:** The result of removing any element is [1,1].
    [1,1] is not strictly increasing, so return false.
    

**Constraints:**

  * `2 <= nums.length <= 1000`
  * `1 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1909_RemoveOneElementToMakeTheArrayStrictlyIncreasing.java`](./Solution1909_RemoveOneElementToMakeTheArrayStrictlyIncreasing.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Idea:**
* When a dip is found, we need to decide whether to remove the current number or the previous
* If the current number (a[i]) \u2265 previous to previous number (a[i - 2]), then remove previous number (a[i - 1]) because the ascending order will still remain with a[i - 2] < a[i]
* Else remove the current number
* If there\'s a second dip, then its not possible to remove only 1 element to make the array strictly ascending

`Example 1: [1, 2, 10, 5, 7]`

`Example 2: [2, 3, 1, 2]`

>**T/S:** O(n)/O(1), where n = size(nums)

Alternate solution

_Explanation source: [original post](https://leetcode.com/problems/remove-one-element-to-make-the-array-strictly-increasing/solutions/1734961/)_

```java
import java.util.*;

public class Solution1909_RemoveOneElementToMakeTheArrayStrictlyIncreasing {
    public boolean canBeIncreasing(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1909_RemoveOneElementToMakeTheArrayStrictlyIncreasingTest.java`](../../../../../../test/java/leetcode/arrays/lc_1909_remove_one_element_to_make_the_array_strictly_increasing/java/Solution1909_RemoveOneElementToMakeTheArrayStrictlyIncreasingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
