<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2667 — Create Hello World Function

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2667** | 🟢 Easy | General | _None_ | [Open Problem](https://leetcode.com/problems/create-hello-world-function/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Write a function `createHelloWorld`. It should return a new function that always returns `"Hello World"`. 

**Example 1:**
    
    
    **Input:** args = []
    **Output:** "Hello World"
    **Explanation:**
    const f = createHelloWorld();
    f(); // "Hello World"
    
    The function returned by createHelloWorld should always return "Hello World".
    

**Example 2:**
    
    
    **Input:** args = [{},null,42]
    **Output:** "Hello World"
    **Explanation:**
    const f = createHelloWorld();
    f({}, null, 42); // "Hello World"
    
    Any arguments could be passed to the function but it should still always return "Hello World".
    

**Constraints:**

  * `0 <= args.length <= 10`

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
