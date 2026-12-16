<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1640 — Check Array Formation Through Concatenation

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1640** | 🟢 Easy | Array, Hash Table | [`Solution1640_CheckArrayFormationThroughConcatenation.java`](./Solution1640_CheckArrayFormationThroughConcatenation.java) | [Open Problem](https://leetcode.com/problems/check-array-formation-through-concatenation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **distinct** integers `arr` and an array of integer arrays `pieces`, where the integers in `pieces` are **distinct**. Your goal is to form `arr` by concatenating the arrays in `pieces` **in any order**. However, you are **not** allowed to reorder the integers in each array `pieces[i]`.

Return `true` _if it is possible_ _to form the array_`arr` _from_`pieces`. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** arr = [15,88], pieces = [[88],[15]]
    **Output:** true
    **Explanation:** Concatenate [15] then [88]
    

**Example 2:**
    
    
    **Input:** arr = [49,18,16], pieces = [[16,18,49]]
    **Output:** false
    **Explanation:** Even though the numbers match, we cannot reorder pieces[0].
    

**Example 3:**
    
    
    **Input:** arr = [91,4,64,78], pieces = [[78],[4,64],[91]]
    **Output:** true
    **Explanation:** Concatenate [91] then [4,64] then [78]
    

**Constraints:**

  * `1 <= pieces.length <= arr.length <= 100`
  * `sum(pieces[i].length) == arr.length`
  * `1 <= pieces[i].length <= arr.length`
  * `1 <= arr[i], pieces[i][j] <= 100`
  * The integers in `arr` are **distinct**.
  * The integers in `pieces` are **distinct** (i.e., If we flatten pieces in a 1D array, all the integers in this array are distinct).

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1640_CheckArrayFormationThroughConcatenation.java`](./Solution1640_CheckArrayFormationThroughConcatenation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Idea:
Store the pieces in such a way that each array piece is linked and first element of each piece should be accessible in O(1) time. Hence using a HashMap. Then, traverse the arr and check if each value exits as a key (rest of the values in the arraylist of each key will be indexed over & checked in for loop)
eg:
\t\t

_Explanation source: [original post](https://leetcode.com/problems/check-array-formation-through-concatenation/solutions/996434/)_

```java
import java.util.*;

public class Solution1640_CheckArrayFormationThroughConcatenation {
    public boolean canFormArray(int[] arr, int[][] pieces) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1640_CheckArrayFormationThroughConcatenationTest.java`](../../../../../../test/java/leetcode/arrays/lc_1640_check_array_formation_through_concatenation/java/Solution1640_CheckArrayFormationThroughConcatenationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
