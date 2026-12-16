<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2618 — Check if Object Instance of Class

### *Arrays, Hashing & Greedy · General*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-0-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2618** | 🟡 Medium | General | _None_ | [Open Problem](https://leetcode.com/problems/check-if-object-instance-of-class/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

---

## 📖 Problem Statement

Write a function that checks if a given value is an instance of a given class or superclass. For this problem, an object is considered an instance of a given class if that object has access to that class's methods.

There are no constraints on the data types that can be passed to the function. For example, the value or the class could be `undefined`.

**Example 1:**
    
    
    **Input:** func = () => checkIfInstanceOf(new Date(), Date)
    **Output:** true
    **Explanation:** The object returned by the Date constructor is, by definition, an instance of Date.
    

**Example 2:**
    
    
    **Input:** func = () => { class Animal {}; class Dog extends Animal {}; return checkIfInstanceOf(new Dog(), Animal); }
    **Output:** true
    **Explanation:**
    class Animal {};
    class Dog extends Animal {};
    checkIfInstanceOf(new Dog(), Animal); // true
    
    Dog is a subclass of Animal. Therefore, a Dog object is an instance of both Dog and Animal.

**Example 3:**
    
    
    **Input:** func = () => checkIfInstanceOf(Date, Date)
    **Output:** false
    **Explanation:** A date constructor cannot logically be an instance of itself.
    

**Example 4:**
    
    
    **Input:** func = () => checkIfInstanceOf(5, Number)
    **Output:** true
    **Explanation:** 5 is a Number. Note that the "instanceof" keyword would return false. However, it is still considered an instance of Number because it accesses the Number methods. For example "toFixed()".

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
