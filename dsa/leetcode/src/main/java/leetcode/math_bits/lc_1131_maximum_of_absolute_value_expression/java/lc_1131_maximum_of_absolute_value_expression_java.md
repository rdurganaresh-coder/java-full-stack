<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1131 — Maximum of Absolute Value Expression

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1131** | 🟡 Medium | Array, Math | [`Solution1131_MaximumOfAbsoluteValueExpression.java`](./Solution1131_MaximumOfAbsoluteValueExpression.java) | [Open Problem](https://leetcode.com/problems/maximum-of-absolute-value-expression/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two arrays of integers with equal lengths, return the maximum value of:

`|arr1[i] - arr1[j]| + |arr2[i] - arr2[j]| + |i - j|`

where the maximum is taken over all `0 <= i, j < arr1.length`.

**Example 1:**
    
    
    **Input:** arr1 = [1,2,3,4], arr2 = [-1,4,5,6]
    **Output:** 13
    

**Example 2:**
    
    
    **Input:** arr1 = [1,-2,-5,0,10], arr2 = [0,-2,-1,-7,-4]
    **Output:** 20
    

**Constraints:**

  * `2 <= arr1.length == arr2.length <= 40000`
  * `-10^6 <= arr1[i], arr2[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1131_MaximumOfAbsoluteValueExpression.java`](./Solution1131_MaximumOfAbsoluteValueExpression.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

If we expand 3 mods given in equation. There will get eight equations overall. Out of those 8 equations, 4 equations are negative version of other 4. So, it means we need to calculate only 4 of these 8 equations. As other 4 will give same values.

So, directly coming to final 4 eqautions:

1. arr1[i] - arr1[j] + arr2[i] - arr2[j] + i - j  ---> (arr1[i] + arr2[i] + i) - (arr1[j] + arr2[j] + j)
2. arr1[i] - arr1[j] + arr2[i] - arr2[j] - i + j  ---> (arr1[i] + arr2[i] - i) - (arr1[j] + arr2[j] - j)
3. arr1[i] - arr1[j] - arr2[i] + arr2[j] + i - j  ---> (arr1[i] - arr2[i] + i) - (arr1[j] - arr2[j] + j)
4. arr1[i] - arr1[j] - arr2[i] + arr2[j] - i + j  ---> (arr1[i] - arr2[i] - i) - (arr1[j] - arr2[j] - j)

Now, Lets looks at these simplified forms :

1. (arr1[i] + arr2[i] + i) - (arr1[j] + arr2[j] + j)
2. (arr1[i] + arr2[i] - i) - (arr1[j] + arr2[j] - j)
3. (arr1[i] - arr2[i] + i) - (arr1[j] - arr2[j] + j)
4. (arr1[i] - arr2[i] - i) - (arr1[j] - arr2[j] - j)

In each of these equation forms: (first part) - (second part), to make it maximum we need to maximize first part and minimize second part. So, we are creating 4 maxa variables and 4 mini variables. Now substracting each maxa with its corresponding mini will give us one possible value. We will get 4  possible candidates. Maximum of those 4 is right answer.

[@coderpen](http://coderpen.in)

_Explanation source: [original post](https://leetcode.com/problems/maximum-of-absolute-value-expression/solutions/1010450/)_

```java
import java.util.*;

public class Solution1131_MaximumOfAbsoluteValueExpression {
    public int maxAbsValExpr(int[] arr1, int[] arr2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1131_MaximumOfAbsoluteValueExpressionTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1131_maximum_of_absolute_value_expression/java/Solution1131_MaximumOfAbsoluteValueExpressionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
