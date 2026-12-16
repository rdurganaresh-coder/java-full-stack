<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2851 — String Transformation

### *Dynamic Programming · Math, String, Dynamic Programming, String Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2851** | 🔴 Hard | Math, String, Dynamic Programming, String Matching | [`Solution2851_StringTransformation.java`](./Solution2851_StringTransformation.java) | [Open Problem](https://leetcode.com/problems/string-transformation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s` and `t` of equal length `n`. You can perform the following operation on the string `s`:

  * Remove a **suffix** of `s` of length `l` where `0 < l < n` and append it at the start of `s`.  
For example, let `s = 'abcd'` then in one operation you can remove the suffix `'cd'` and append it in front of `s` making `s = 'cdab'`.



You are also given an integer `k`. Return _the number of ways in which_`s` _can be transformed into_`t` _in**exactly** _`k` _operations._

Since the answer can be large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** s = "abcd", t = "cdab", k = 2
    **Output:** 2
    **Explanation:** 
    First way:
    In first operation, choose suffix from index = 3, so resulting s = "dabc".
    In second operation, choose suffix from index = 3, so resulting s = "cdab".
    
    Second way:
    In first operation, choose suffix from index = 1, so resulting s = "bcda".
    In second operation, choose suffix from index = 1, so resulting s = "cdab".
    

**Example 2:**
    
    
    **Input:** s = "ababab", t = "ababab", k = 1
    **Output:** 2
    **Explanation:** 
    First way:
    Choose suffix from index = 2, so resulting s = "ababab".
    
    Second way:
    Choose suffix from index = 4, so resulting s = "ababab".
    

**Constraints:**

  * `2 <= s.length <= 5 * 10^5`
  * `1 <= k <= 10^15`
  * `s.length == t.length`
  * `s` and `t` consist of only lowercase English alphabets.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2851_StringTransformation.java`](./Solution2851_StringTransformation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

> **I know almost nothing about English, pointing out the mistakes in my article would be much appreciated.**

> **In addition, I\'m too weak, please be critical of my ideas.**
---

**Brief Solution**

**Rolling will change the beginning index of $$s$$. So enumerate each index as the beginning index, count the number of ways to obtain it. And then use [KMP](https://en.wikipedia.org/wiki/Knuth%E2%80%93Morris%E2%80%93Pratt_algorithm) algorithm to find which indexes can let $$s=t$$, summing their counting.**

**Intuition**

1. Move suffix to prefix is actually a "rolling" operation.
    Let $$s\'$$ be the string obtained after $$k$$ time rollings of string $$s$$. According to the beginning index of $$s\'$$ on $$s$$, it has at most $$n$$ kinds of situations.
    This is illustration, $$s="abcd"$$:

2. Define $$f_{k}(i)$$ as "after $$k$$ steps, the number of ways which can let $$s\'$$ starting from $$s[i]$$".
3. Because $$s$$ can be rolled with the length from $$1$$ to $$n-1$$ once, easily write a recursion function:
    $$f_{k}(i) = \\sum\\limits_{j=1}^{n-1}f_{k-1}((i-j)\\%n) = \\sum\\limits_{j=0}^{n-1}f_{k-1}(j) - f_{k-1}(i)$$
4. Now we can try to calculate some values of $$f_{k}$$, suppose now $$n=4$$:
$
\\begin{array}{|c|c|c|c|c|c|}
\\hline
\\color{red}{k} & \\color{green}{i=0} & \\color{green}{i=1} & \\color{green}{i=2} & \\color{green}{i=3} & \\color{green}{SUM} \\\\
\\hline
\\color{orange}{0} & \\color{magenta}{1} & \\color{magenta}{0} & \\color{magenta}{0} & \\color{magenta}{0} & \\color{magenta}{\\textbf{1}} \\\\
\\hline
\\color{orange}{1} & \\color{magenta}{0} & \\color{magenta}{1} & \\color{magenta}{1} & \\color{magenta}{1} & \\color{magenta}{\\textbf{3}}\\\\
\\hline
\\color{orange}{2} & \\color{magenta}{3} & \\color{magenta}{2} & \\color{magenta}{2} & \\color{magenta}{2} & \\color{magenta}{\\textbf{9}}\\\\
\\hline
\\color{orange}{3} & \\color{magenta}{6} & \\color{magenta}{7} & \\color{magenta}{7} & \\color{magenta}{7} & \\color{magenta}{\\textbf{27}}\\\\
\\hline
\\color{orange}{4} & \\color{magenta}{21} & \\color{magenta}{20} & \\color{magenta}{20} & \\color{magenta}{20} & \\color{magenta}{\\textbf{81}}\\\\
\\hline
\\end{array}
$
5. From the table, what can you find?
    - $$\\sum f_{k}(i) = (n-1)^k$$
    - For all $$i \u2260 0$$, $$f_k(i)$$ equals.
    - $$f_k(0) - f_k(\
eg 0) = (-1)^{k}$$
6. **So you can directly calculate all $$f_k(i)$$ as:
    $$f_k(1) = f_k(2)=\u2026=f_k(n-1)=\\frac{(n-1)^k-(-1)^k}{n}$$
    $$f_k(0) = f_k(1) + (-1)^k$$**
    *Explain:
    Because there are totally $$n$$ elements, and their sum is $$(n-1)^k$$. That is:
    $$f_k(0) + f_k(1) +... +f_k(n-1) = (n-1)^k$$
    And from part 5, we can transform it into:
    $$(n-1)^k=f_k(0) + (n-1) \\cdot f_k(\
eg 0)=n \\cdot f_k(\
eg 0) + (-1)^k$$
    So: $$f_k(\
eg 0) = \\frac{(n-1)^k-(-1)^k}{n}$$*

7. Now we only have one problem, how to find the beginning positions which can let $$s=t$$?
    It\'s a classical problem, we can let $$ss=s+s$$, then match $$t$$ with $$ss$$ by KMP algorithm, and don\'t forget to remove the situation of $$i=n$$.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1. To calculate the $$x^y$$, you need to study [fast power](https://en.wikipedia.org/wiki/Exponentiation_by_squaring) algorithm at first.
2. For division with remainder $$\\frac{x}{y} \\% M$$, if module $$M$$ is a prime number, you can use multiply $$x \\cdot y^{M-2}$$ to calculate division.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(n + \\log k)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/string-transformation/solutions/4024703/)_

```java
import java.util.*;

public class Solution2851_StringTransformation {
    public int numberOfWays(String s, String t, long k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2851_StringTransformationTest.java`](../../../../../../test/java/leetcode/dp/lc_2851_string_transformation/java/Solution2851_StringTransformationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
