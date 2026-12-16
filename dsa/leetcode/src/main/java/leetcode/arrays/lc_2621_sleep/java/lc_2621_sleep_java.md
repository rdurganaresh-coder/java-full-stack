<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2621 — Sleep

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2621** | 🟢 Easy | General | _None_ | [Open Problem](https://leetcode.com/problems/sleep/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Given a positive integer `millis`, write an asynchronous function that sleeps for `millis` milliseconds. It can resolve any value.

**Note** that _minor_ deviation from `millis` in the actual sleep duration is acceptable.

**Example 1:**
    
    
    **Input:** millis = 100
    **Output:** 100
    **Explanation:** It should return a promise that resolves after 100ms.
    let t = Date.now();
    sleep(100).then(() => {
      console.log(Date.now() - t); // 100
    });
    

**Example 2:**
    
    
    **Input:** millis = 200
    **Output:** 200
    **Explanation:** It should return a promise that resolves after 200ms.
    

**Constraints:**

  * `1 <= millis <= 1000`

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
