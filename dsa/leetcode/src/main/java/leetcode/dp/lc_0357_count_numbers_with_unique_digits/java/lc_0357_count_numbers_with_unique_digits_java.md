<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #357 — Count Numbers with Unique Digits

### *Dynamic Programming · Math, Dynamic Programming, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#357** | 🟡 Medium | Math, Dynamic Programming, Backtracking | [`Solution0357_CountNumbersWithUniqueDigits.java`](./Solution0357_CountNumbersWithUniqueDigits.java) | [Open Problem](https://leetcode.com/problems/count-numbers-with-unique-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return the count of all numbers with unique digits, `x`, where `0 <= x < 10^n`.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** 91
    **Explanation:** The answer should be the total numbers in the range of 0 ≤ x < 100, excluding 11,22,33,44,55,66,77,88,99
    

**Example 2:**
    
    
    **Input:** n = 0
    **Output:** 1
    

**Constraints:**

  * `0 <= n <= 8`

---

## ☕ Java Solutions

### 💡 Approach 1: 100% beats! DONE USING FOUR DIFFERENT APPROACH. — [`Solution0357_CountNumbersWithUniqueDigits.java`](./Solution0357_CountNumbersWithUniqueDigits.java)

#### 📝 Explanation

**using dynamic programming**

**using recursion + backtracking**

**using recursion + backtracking + memoization**

**cheating hai ye (credit - [Yuvraj singh aka lucifer](https://leetcode.com/u/Yuvi_514/))**

_Explanation source: [original post](https://leetcode.com/problems/count-numbers-with-unique-digits/solutions/6348404/)_

```java
import java.util.*;

public class Solution0357_CountNumbersWithUniqueDigits {

    public int countNumbersWithUniqueDigits(int n) {
        int res[] = new int[n+1];
        res[0] = 1;

        for(int i=1;i<=n;i++){
            int j = i-1, m = 9, val = 9;
            while(j>0){
                val*=m;
                m--;
                j--;
            }
            res[i] = val+res[i-1];
        }
        return res[n];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0357_CountNumbersWithUniqueDigitsTest.java`](../../../../../../test/java/leetcode/dp/lc_0357_count_numbers_with_unique_digits/java/Solution0357_CountNumbersWithUniqueDigitsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
