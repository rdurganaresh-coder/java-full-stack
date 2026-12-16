<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #990 — Satisfiability of Equality Equations

### *Strings · Array, String, Union-Find, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#990** | 🟡 Medium | Array, String, Union-Find, Graph Theory | [`Solution0990_SatisfiabilityOfEqualityEquations.java`](./Solution0990_SatisfiabilityOfEqualityEquations.java) | [Open Problem](https://leetcode.com/problems/satisfiability-of-equality-equations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of strings `equations` that represent relationships between variables where each string `equations[i]` is of length `4` and takes one of two different forms: `"x_i==y_i"` or `"x_i!=y_i"`.Here, `x_i` and `y_i` are lowercase letters (not necessarily different) that represent one-letter variable names.

Return `true` _if it is possible to assign integers to variable names so as to satisfy all the given equations, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** equations = ["a==b","b!=a"]
    **Output:** false
    **Explanation:** If we assign say, a = 1 and b = 1, then the first equation is satisfied, but not the second.
    There is no way to assign the variables to satisfy both equations.
    

**Example 2:**
    
    
    **Input:** equations = ["b==a","a==b"]
    **Output:** true
    **Explanation:** We could assign a = 1 and b = 1 to satisfy both equations.
    

**Constraints:**

  * `1 <= equations.length <= 500`
  * `equations[i].length == 4`
  * `equations[i][0]` is a lowercase letter.
  * `equations[i][1]` is either `'='` or `'!'`.
  * `equations[i][2]` is `'='`.
  * `equations[i][3]` is a lowercase letter.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0990_SatisfiabilityOfEqualityEquations.java`](./Solution0990_SatisfiabilityOfEqualityEquations.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**if you liked the solution please upvote it**

**If you reached till here and my slution helped you please Upvote it**

_Explanation source: [original post](https://leetcode.com/problems/satisfiability-of-equality-equations/solutions/2624789/)_

```java
import java.util.*;

public class Solution0990_SatisfiabilityOfEqualityEquations {
    public boolean equationsPossible(String[] equations) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0990_SatisfiabilityOfEqualityEquationsTest.java`](../../../../../../test/java/leetcode/strings/lc_0990_satisfiability_of_equality_equations/java/Solution0990_SatisfiabilityOfEqualityEquationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
