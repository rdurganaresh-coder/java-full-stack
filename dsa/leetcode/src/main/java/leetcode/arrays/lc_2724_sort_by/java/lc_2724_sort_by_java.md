<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2724 — Sort By

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2724** | 🟢 Easy | General | _None_ | [Open Problem](https://leetcode.com/problems/sort-by/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Given an array `arr` and a function `fn`, return a sorted array `sortedArr`. You can assume `fn` only returns numbers and those numbers determine the sort order of `sortedArr`. `sortedArr` must be sorted in **ascending order** by `fn` output.

You may assume that `fn` will never duplicate numbers for a given array.

**Example 1:**
    
    
    **Input:** arr = [5, 4, 1, 2, 3], fn = (x) => x
    **Output:** [1, 2, 3, 4, 5]
    **Explanation:** fn simply returns the number passed to it so the array is sorted in ascending order.
    

**Example 2:**
    
    
    **Input:** arr = [{"x": 1}, {"x": 0}, {"x": -1}], fn = (d) => d.x
    **Output:** [{"x": -1}, {"x": 0}, {"x": 1}]
    **Explanation:** fn returns the value for the "x" key. So the array is sorted based on that value.
    

**Example 3:**
    
    
    **Input:** arr = [[3, 4], [5, 2], [10, 1]], fn = (x) => x[1]
    **Output:** [[10, 1], [5, 2], [3, 4]]
    **Explanation:** arr is sorted in ascending order by number at index=1. 
    

**Constraints:**

  * `arr` is a valid JSON array
  * `fn` is a function that returns a number
  * `1 <= arr.length <= 5 * 10^5`

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
