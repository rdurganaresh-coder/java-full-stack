<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1487 — Making File Names Unique

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1487** | 🟡 Medium | Array, Hash Table, String | [`Solution1487_MakingFileNamesUnique.java`](./Solution1487_MakingFileNamesUnique.java) | [Open Problem](https://leetcode.com/problems/making-file-names-unique/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `names` of size `n`. You will create `n` folders in your file system **such that** , at the `i^th` minute, you will create a folder with the name `names[i]`.

Since two files **cannot** have the same name, if you enter a folder name that was previously used, the system will have a suffix addition to its name in the form of `(k)`, where, `k` is the **smallest positive integer** such that the obtained name remains unique.

Return _an array of strings of length_`n` where `ans[i]` is the actual name the system will assign to the `i^th` folder when you create it.

**Example 1:**
    
    
    **Input:** names = ["pes","fifa","gta","pes(2019)"]
    **Output:** ["pes","fifa","gta","pes(2019)"]
    **Explanation:** Let's see how the file system creates folder names:
    "pes" --> not assigned before, remains "pes"
    "fifa" --> not assigned before, remains "fifa"
    "gta" --> not assigned before, remains "gta"
    "pes(2019)" --> not assigned before, remains "pes(2019)"
    

**Example 2:**
    
    
    **Input:** names = ["gta","gta(1)","gta","avalon"]
    **Output:** ["gta","gta(1)","gta(2)","avalon"]
    **Explanation:** Let's see how the file system creates folder names:
    "gta" --> not assigned before, remains "gta"
    "gta(1)" --> not assigned before, remains "gta(1)"
    "gta" --> the name is reserved, system adds (k), since "gta(1)" is also reserved, systems put k = 2. it becomes "gta(2)"
    "avalon" --> not assigned before, remains "avalon"
    

**Example 3:**
    
    
    **Input:** names = ["onepiece","onepiece(1)","onepiece(2)","onepiece(3)","onepiece"]
    **Output:** ["onepiece","onepiece(1)","onepiece(2)","onepiece(3)","onepiece(4)"]
    **Explanation:** When the last folder is created, the smallest positive valid k is 4, and it becomes "onepiece(4)".
    

**Constraints:**

  * `1 <= names.length <= 5 * 10^4`
  * `1 <= names[i].length <= 20`
  * `names[i]` consists of lowercase English letters, digits, and/or round brackets.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1487_MakingFileNamesUnique.java`](./Solution1487_MakingFileNamesUnique.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Idea is to store all the strings with count and output strings as well with count. Iterate till no match starting from count and display.

_Explanation source: [original post](https://leetcode.com/problems/making-file-names-unique/solutions/698136/)_

```java
import java.util.*;

public class Solution1487_MakingFileNamesUnique {
    public String[] getFolderNames(String[] names) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1487_MakingFileNamesUniqueTest.java`](../../../../../../test/java/leetcode/strings/lc_1487_making_file_names_unique/java/Solution1487_MakingFileNamesUniqueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
