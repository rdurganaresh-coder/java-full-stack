<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2665 — Counter II

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2665** | 🟢 Easy | General | _None_ | [Open Problem](https://leetcode.com/problems/counter-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Write a function `createCounter`. It should accept an initial integer `init`. It should return an object with three functions.

The three functions are:

  * `increment()` increases the current value by 1 and then returns it.
  * `decrement()` reduces the current value by 1 and then returns it.
  * `reset()` sets the current value to `init` and then returns it.



**Example 1:**
    
    
    **Input:** init = 5, calls = ["increment","reset","decrement"]
    **Output:** [6,5,4]
    **Explanation:**
    const counter = createCounter(5);
    counter.increment(); // 6
    counter.reset(); // 5
    counter.decrement(); // 4
    

**Example 2:**
    
    
    **Input:** init = 0, calls = ["increment","increment","decrement","reset","reset"]
    **Output:** [1,2,1,0,0]
    **Explanation:**
    const counter = createCounter(0);
    counter.increment(); // 1
    counter.increment(); // 2
    counter.decrement(); // 1
    counter.reset(); // 0
    counter.reset(); // 0
    

**Constraints:**

  * `-1000 <= init <= 1000`
  * `0 <= calls.length <= 1000`
  * `calls[i]` is one of "increment", "decrement" and "reset"

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
