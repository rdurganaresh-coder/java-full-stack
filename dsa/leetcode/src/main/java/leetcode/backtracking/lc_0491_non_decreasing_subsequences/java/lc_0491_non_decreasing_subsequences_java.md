<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #491 — Non-decreasing Subsequences

### *Backtracking · Array, Hash Table, Backtracking, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#491** | 🟡 Medium | Array, Hash Table, Backtracking, Bit Manipulation | [`Solution0491_NonDecreasingSubsequences.java`](./Solution0491_NonDecreasingSubsequences.java) | [Open Problem](https://leetcode.com/problems/non-decreasing-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return _all the different possible non-decreasing subsequences of the given array with at least two elements_. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** nums = [4,6,7,7]
    **Output:** [[4,6],[4,6,7],[4,6,7,7],[4,7],[4,7,7],[6,7],[6,7,7],[7,7]]
    

**Example 2:**
    
    
    **Input:** nums = [4,4,3,2,1]
    **Output:** [[4,4]]
    

**Constraints:**

  * `1 <= nums.length <= 15`
  * `-100 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0491_NonDecreasingSubsequences.java`](./Solution0491_NonDecreasingSubsequences.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

Recursion might be a difficult concept to understand, but let me try to explain very easily.

Think there is a magical function to which you can pass an arraylist and it fills elements from this index that are greater than the last elemnt of the arraylist. say you have <4,6> -- magical function will add 7 to it.

So at first we will pass an empty array list to this function, it will add single elements i.e 4     6     7
we pass them again, in case of 6 it will give only 6,7 because we are asking it to add elemnts next/further to the index 2.

We will be passing arraylist again recursively to obtain all the arraylist that are possible.

Since we want unique arraylists we are adding to hashSet.

**Approach**

<!-- Describe your approach to solving the problem. -->
Keep the hashSet and the given array outside the function, it will make things easier.

RecursionFunction: (arrayList, index)
ex (<4>,1) it will add from index 1 to end all > 4 i.e 4,6 and 4,7

Now call the same function with
<4,6>, 2    and <4,7>, 3

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/non-decreasing-subsequences/solutions/3074895/)_

```java
import java.util.*;

public class Solution0491_NonDecreasingSubsequences {
    public List<List<Integer>> findSubsequences(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0491_NonDecreasingSubsequencesTest.java`](../../../../../../test/java/leetcode/backtracking/lc_0491_non_decreasing_subsequences/java/Solution0491_NonDecreasingSubsequencesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
