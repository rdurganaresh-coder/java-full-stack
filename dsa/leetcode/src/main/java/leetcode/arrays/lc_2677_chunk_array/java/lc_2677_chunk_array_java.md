<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2677 — Chunk Array

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2677** | 🟢 Easy | General | _None_ | [Open Problem](https://leetcode.com/problems/chunk-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Given an array `arr` and a chunk size `size`, return a **chunked** array.

A **chunked** array contains the original elements in `arr`, but consists of subarrays each of length `size`. The length of the last subarray may be less than `size` if `arr.length` is not evenly divisible by `size`.

Please solve it without using lodash's `_.chunk` function.

**Example 1:**
    
    
    **Input:** arr = [1,2,3,4,5], size = 1
    **Output:** [[1],[2],[3],[4],[5]]
    **Explanation:** The arr has been split into subarrays each with 1 element.
    

**Example 2:**
    
    
    **Input:** arr = [1,9,6,3,2], size = 3
    **Output:** [[1,9,6],[3,2]]
    **Explanation:** The arr has been split into subarrays with 3 elements. However, only two elements are left for the 2nd subarray.
    

**Example 3:**
    
    
    **Input:** arr = [8,5,3,2,6], size = 6
    **Output:** [[8,5,3,2,6]]
    **Explanation:** Size is greater than arr.length thus all elements are in the first subarray.
    

**Example 4:**
    
    
    **Input:** arr = [], size = 1
    **Output:** []
    **Explanation:** There are no elements to be chunked so an empty array is returned.

**Constraints:**

  * `arr` is a valid JSON array
  * `2 <= JSON.stringify(arr).length <= 10^5`
  * `1 <= size <= arr.length + 1`

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
