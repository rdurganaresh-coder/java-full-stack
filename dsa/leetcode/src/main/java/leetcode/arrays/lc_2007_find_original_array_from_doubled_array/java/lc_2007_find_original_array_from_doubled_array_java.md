<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2007 — Find Original Array From Doubled Array

### *Arrays, Hashing & Greedy · Array, Hash Table, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2007** | 🟡 Medium | Array, Hash Table, Greedy, Sorting | [`Solution2007_FindOriginalArrayFromDoubledArray.java`](./Solution2007_FindOriginalArrayFromDoubledArray.java) | [Open Problem](https://leetcode.com/problems/find-original-array-from-doubled-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An integer array `original` is transformed into a **doubled** array `changed` by appending **twice the value** of every element in `original`, and then randomly **shuffling** the resulting array.

Given an array `changed`, return `original` _if_`changed` _is a**doubled** array. If _`changed` _is not a**doubled** array, return an empty array. The elements in_ `original` _may be returned in**any** order_.

**Example 1:**
    
    
    **Input:** changed = [1,3,4,2,6,8]
    **Output:** [1,3,4]
    **Explanation:** One possible original array could be [1,3,4]:
    - Twice the value of 1 is 1 * 2 = 2.
    - Twice the value of 3 is 3 * 2 = 6.
    - Twice the value of 4 is 4 * 2 = 8.
    Other original arrays could be [4,3,1] or [3,1,4].
    

**Example 2:**
    
    
    **Input:** changed = [6,3,0,1]
    **Output:** []
    **Explanation:** changed is not a doubled array.
    

**Example 3:**
    
    
    **Input:** changed = [1]
    **Output:** []
    **Explanation:** changed is not a doubled array.
    

**Constraints:**

  * `1 <= changed.length <= 10^5`
  * `0 <= changed[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2007_FindOriginalArrayFromDoubledArray.java`](./Solution2007_FindOriginalArrayFromDoubledArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Watch this video \uD83E\uDC83 for the better explanation of the code.

https://t.me/dsacoder  \u2B05\u2B05 **Telegram link** to discuss leetcode daily questions and other dsa problems

**C++**

**JAVA**

**PYTHON**

_Explanation source: [original post](https://leetcode.com/problems/find-original-array-from-doubled-array/solutions/2578114/)_

```java
import java.util.*;

public class Solution2007_FindOriginalArrayFromDoubledArray {
    public int[] findOriginalArray(int[] changed) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2007_FindOriginalArrayFromDoubledArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_2007_find_original_array_from_doubled_array/java/Solution2007_FindOriginalArrayFromDoubledArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
