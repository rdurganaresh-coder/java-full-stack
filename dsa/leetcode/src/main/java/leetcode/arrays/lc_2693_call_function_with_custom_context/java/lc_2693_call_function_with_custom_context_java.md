<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2693 — Call Function with Custom Context

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2693** | 🟡 Medium | General | _None_ | [Open Problem](https://leetcode.com/problems/call-function-with-custom-context/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Enhance all functions to have the `callPolyfill` method. The method accepts an object `obj` as its first parameter and any number of additional arguments. The `obj` becomes the `this` context for the function. The additional arguments are passed to the function (that the `callPolyfill` method belongs on).

For example if you had the function:
    
    
    function tax(price, taxRate) {
      const totalCost = price * (1 + taxRate);
      console.log(`The cost of ${this.item} is ${totalCost}`);
    }
    

Calling this function like `tax(10, 0.1)` will log `"The cost of undefined is 11"`. This is because the `this` context was not defined.

However, calling the function like `tax.callPolyfill({item: "salad"}, 10, 0.1)` will log `"The cost of salad is 11"`. The `this` context was appropriately set, and the function logged an appropriate output.

Please solve this without using the built-in `Function.call` method.

**Example 1:**
    
    
    **Input:**
    fn = function add(b) {
      return this.a + b;
    }
    args = [{"a": 5}, 7]
    **Output:** 12
    **Explanation:**
    fn.callPolyfill({"a": 5}, 7); // 12
    callPolyfill sets the "this" context to {"a": 5}. 7 is passed as an argument.
    

**Example 2:**
    
    
    **Input:** 
    fn = function tax(price, taxRate) { 
     return `The cost of the ${this.item} is ${price * taxRate}`; 
    }
    args = [{"item": "burger"}, 10, 1.1]
    **Output:** "The cost of the burger is 11"
    **Explanation:** callPolyfill sets the "this" context to {"item": "burger"}. 10 and 1.1 are passed as additional arguments.
    

**Constraints:**

  * `typeof args[0] == 'object' and args[0] != null`
  * `1 <= args.length <= 100`
  * `2 <= JSON.stringify(args[0]).length <= 10^5`

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
