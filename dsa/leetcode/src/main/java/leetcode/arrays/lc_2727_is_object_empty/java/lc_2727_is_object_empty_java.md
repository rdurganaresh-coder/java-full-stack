<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2727 — Is Object Empty

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2727** | 🟢 Easy | General | _None_ | [Open Problem](https://leetcode.com/problems/is-object-empty/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Given an object or an array, return if it is empty.

  * An empty object contains no key-value pairs.
  * An empty array contains no elements.



You may assume the object or array is the output of `JSON.parse`.

**Example 1:**
    
    
    **Input:** obj = {"x": 5, "y": 42}
    **Output:** false
    **Explanation:** The object has 2 key-value pairs so it is not empty.
    

**Example 2:**
    
    
    **Input:** obj = {}
    **Output:** true
    **Explanation:** The object doesn't have any key-value pairs so it is empty.
    

**Example 3:**
    
    
    **Input:** obj = [null, false, 0]
    **Output:** false
    **Explanation:** The array has 3 elements so it is not empty.
    

**Constraints:**

  * `obj` is a valid JSON object or array
  * `2 <= JSON.stringify(obj).length <= 10^5`



**Can you solve it in O(1) time?**

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
