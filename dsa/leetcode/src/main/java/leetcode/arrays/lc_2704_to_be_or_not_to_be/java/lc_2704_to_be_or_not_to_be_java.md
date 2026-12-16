<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2704 — To Be Or Not To Be

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2704** | 🟢 Easy | General | _None_ | [Open Problem](https://leetcode.com/problems/to-be-or-not-to-be/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Write a function `expect` that helps developers test their code. It should take in any value `val` and return an object with the following two functions.

  * `toBe(val)` accepts another value and returns `true` if the two values `===` each other. If they are not equal, it should throw an error `"Not Equal"`.
  * `notToBe(val)` accepts another value and returns `true` if the two values `!==` each other. If they are equal, it should throw an error `"Equal"`.



**Example 1:**
    
    
    **Input:** func = () => expect(5).toBe(5)
    **Output:** {"value": true}
    **Explanation:** 5 === 5 so this expression returns true.
    

**Example 2:**
    
    
    **Input:** func = () => expect(5).toBe(null)
    **Output:** {"error": "Not Equal"}
    **Explanation:** 5 !== null so this expression throw the error "Not Equal".
    

**Example 3:**
    
    
    **Input:** func = () => expect(5).notToBe(null)
    **Output:** {"value": true}
    **Explanation:** 5 !== null so this expression returns true.

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
