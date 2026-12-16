<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2635 — Apply Transform Over Each Element in Array

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2635** | 🟢 Easy | General | _None_ | [Open Problem](https://leetcode.com/problems/apply-transform-over-each-element-in-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Given an integer array `arr` and a mapping function `fn`, return a new array with a transformation applied to each element.

The returned array should be created such that `returnedArray[i] = fn(arr[i], i)`.

Please solve it without the built-in `Array.map` method.

**Example 1:**
    
    
    **Input:** arr = [1,2,3], fn = function plusone(n) { return n + 1; }
    **Output:** [2,3,4]
    **Explanation:**
    const newArray = map(arr, plusone); // [2,3,4]
    The function increases each value in the array by one. 
    

**Example 2:**
    
    
    **Input:** arr = [1,2,3], fn = function plusI(n, i) { return n + i; }
    **Output:** [1,3,5]
    **Explanation:** The function increases each value by the index it resides in.
    

**Example 3:**
    
    
    **Input:** arr = [10,20,30], fn = function constant() { return 42; }
    **Output:** [42,42,42]
    **Explanation:** The function always returns 42.
    

**Constraints:**

  * `0 <= arr.length <= 1000`
  * `-10^9 <= arr[i] <= 10^9`
  * `fn` returns an integer.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
