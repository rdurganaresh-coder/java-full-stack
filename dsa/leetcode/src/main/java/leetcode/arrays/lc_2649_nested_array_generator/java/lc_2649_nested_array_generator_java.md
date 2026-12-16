<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2649 — Nested Array Generator

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2649** | 🟡 Medium | General | _None_ | [Open Problem](https://leetcode.com/problems/nested-array-generator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Given a **multi-dimensional array** of integers, return a generator object which yields integers in the same order as **inorder traversal**.

A **multi-dimensional array** is a recursive data structure that contains both integers and other **multi-dimensional arrays**.

**inorder traversal** iterates over each array from left to right, yielding any integers it encounters or applying **inorder traversal** to any arrays it encounters.

**Example 1:**
    
    
    **Input:** arr = [[[6]],[1,3],[]]
    **Output:** [6,1,3]
    **Explanation:**
    const generator = inorderTraversal(arr);
    generator.next().value; // 6
    generator.next().value; // 1
    generator.next().value; // 3
    generator.next().done; // true
    

**Example 2:**
    
    
    **Input:** arr = []
    **Output:** []
    **Explanation:** There are no integers so the generator doesn't yield anything.
    

**Constraints:**

  * `0 <= arr.flat().length <= 10^5`
  * `0 <= arr.flat()[i] <= 10^5`
  * `maxNestingDepth <= 10^5`



**Can you solve this without creating a new flattened version of the array?**

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
