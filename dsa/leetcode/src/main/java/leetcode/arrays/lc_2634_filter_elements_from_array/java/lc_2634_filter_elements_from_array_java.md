<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2634 — Filter Elements from Array

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2634** | 🟢 Easy | General | _None_ | [Open Problem](https://leetcode.com/problems/filter-elements-from-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Given an integer array `arr` and a filtering function `fn`, return a filtered array `filteredArr`.

The `fn` function takes one or two arguments:

  * `arr[i]` \- number from the `arr`
  * `i` \- index of `arr[i]`



`filteredArr` should only contain the elements from the `arr` for which the expression `fn(arr[i], i)` evaluates to a **truthy** value. A **truthy** value is a value where `Boolean(value)` returns `true`.

Please solve it without the built-in `Array.filter` method.

**Example 1:**
    
    
    **Input:** arr = [0,10,20,30], fn = function greaterThan10(n) { return n > 10; }
    **Output:** [20,30]
    **Explanation:**
    const newArray = filter(arr, fn); // [20, 30]
    The function filters out values that are not greater than 10

**Example 2:**
    
    
    **Input:** arr = [1,2,3], fn = function firstIndex(n, i) { return i === 0; }
    **Output:** [1]
    **Explanation:**
    fn can also accept the index of each element
    In this case, the function removes elements not at index 0
    

**Example 3:**
    
    
    **Input:** arr = [-2,-1,0,1,2], fn = function plusOne(n) { return n + 1 }
    **Output:** [-2,0,1,2]
    **Explanation:**
    Falsey values such as 0 should be filtered out
    

**Constraints:**

  * `0 <= arr.length <= 1000`
  * `-10^9 <= arr[i] <= 10^9`

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
