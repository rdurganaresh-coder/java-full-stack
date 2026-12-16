<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2648 — Generate Fibonacci Sequence

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2648** | 🟢 Easy | General | _None_ | [Open Problem](https://leetcode.com/problems/generate-fibonacci-sequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Write a generator function that returns a generator object which yields the **fibonacci sequence**.

The **fibonacci sequence** is defined by the relation `X_n = X_n-1 + X_n-2`.

The first few numbers of the series are `0, 1, 1, 2, 3, 5, 8, 13`.

**Example 1:**
    
    
    **Input:** callCount = 5
    **Output:** [0,1,1,2,3]
    **Explanation:**
    const gen = fibGenerator();
    gen.next().value; // 0
    gen.next().value; // 1
    gen.next().value; // 1
    gen.next().value; // 2
    gen.next().value; // 3
    

**Example 2:**
    
    
    **Input:** callCount = 0
    **Output:** []
    **Explanation:** gen.next() is never called so nothing is outputted
    

**Constraints:**

  * `0 <= callCount <= 50`

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
