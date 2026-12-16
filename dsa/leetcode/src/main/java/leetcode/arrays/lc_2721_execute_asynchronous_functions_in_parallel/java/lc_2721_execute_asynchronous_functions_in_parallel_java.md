<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2721 — Execute Asynchronous Functions in Parallel

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2721** | 🟡 Medium | General | _None_ | [Open Problem](https://leetcode.com/problems/execute-asynchronous-functions-in-parallel/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Given an array of asynchronous functions `functions`, return a new promise `promise`. Each function in the array accepts no arguments and returns a promise. All the promises should be executed in parallel.

`promise` resolves:

  * When all the promises returned from `functions` were resolved successfully in parallel. The resolved value of `promise` should be an array of all the resolved values of promises in the same order as they were in the `functions`. The `promise` should resolve when all the asynchronous functions in the array have completed execution in parallel.



`promise` rejects:

  * When any of the promises returned from `functions` were rejected. `promise` should also reject with the reason of the first rejection.



Please solve it without using the built-in `Promise.all` function.

**Example 1:**
    
    
    **Input:** functions = [
      () => new Promise(resolve => setTimeout(() => resolve(5), 200))
    ]
    **Output:** {"t": 200, "resolved": [5]}
    **Explanation:** 
    promiseAll(functions).then(console.log); // [5]
    
    The single function was resolved at 200ms with a value of 5.
    

**Example 2:**
    
    
    **Input:** functions = [
        () => new Promise(resolve => setTimeout(() => resolve(1), 200)), 
        () => new Promise((resolve, reject) => setTimeout(() => reject("Error"), 100))
    ]
    **Output:** {"t": 100, "rejected": "Error"}
    **Explanation:** Since one of the promises rejected, the returned promise also rejected with the same error at the same time.
    

**Example 3:**
    
    
    **Input:** functions = [
        () => new Promise(resolve => setTimeout(() => resolve(4), 50)), 
        () => new Promise(resolve => setTimeout(() => resolve(10), 150)), 
        () => new Promise(resolve => setTimeout(() => resolve(16), 100))
    ]
    **Output:** {"t": 150, "resolved": [4, 10, 16]}
    **Explanation:** All the promises resolved with a value. The returned promise resolved when the last promise resolved.
    

**Constraints:**

  * `functions` is an array of functions that returns promises
  * `1 <= functions.length <= 10`

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
