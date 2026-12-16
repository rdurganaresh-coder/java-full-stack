<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2666 — Allow One Function Call

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2666** | 🟢 Easy | General | _None_ | [Open Problem](https://leetcode.com/problems/allow-one-function-call/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Given a function `fn`, return a new function that is identical to the original function except that it ensures `fn` is called at most once.

  * The first time the returned function is called, it should return the same result as `fn`.
  * Every subsequent time it is called, it should return `undefined`.



**Example 1:**
    
    
    **Input:** fn = (a,b,c) => (a + b + c), calls = [[1,2,3],[2,3,6]]
    **Output:** [{"calls":1,"value":6}]
    **Explanation:**
    const onceFn = once(fn);
    onceFn(1, 2, 3); // 6
    onceFn(2, 3, 6); // undefined, fn was not called
    

**Example 2:**
    
    
    **Input:** fn = (a,b,c) => (a * b * c), calls = [[5,7,4],[2,3,6],[4,6,8]]
    **Output:** [{"calls":1,"value":140}]
    **Explanation:**
    const onceFn = once(fn);
    onceFn(5, 7, 4); // 140
    onceFn(2, 3, 6); // undefined, fn was not called
    onceFn(4, 6, 8); // undefined, fn was not called
    

**Constraints:**

  * `calls` is a valid JSON array
  * `1 <= calls.length <= 10`
  * `1 <= calls[i].length <= 100`
  * `2 <= JSON.stringify(calls).length <= 1000`

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
