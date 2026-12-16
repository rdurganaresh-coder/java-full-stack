<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1363 — Largest Multiple of Three

### *Dynamic Programming · Array, Math, Dynamic Programming, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1363** | 🔴 Hard | Array, Math, Dynamic Programming, Greedy, Sorting | [`Solution1363_LargestMultipleOfThree.java`](./Solution1363_LargestMultipleOfThree.java) | [Open Problem](https://leetcode.com/problems/largest-multiple-of-three/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of digits `digits`, return _the largest multiple of**three** that can be formed by concatenating some of the given digits in **any order**_. If there is no answer return an empty string.

Since the answer may not fit in an integer data type, return the answer as a string. Note that the returning answer must not contain unnecessary leading zeros.

**Example 1:**
    
    
    **Input:** digits = [8,1,9]
    **Output:** "981"
    

**Example 2:**
    
    
    **Input:** digits = [8,6,7,1,0]
    **Output:** "8760"
    

**Example 3:**
    
    
    **Input:** digits = [1]
    **Output:** ""
    

**Constraints:**

  * `1 <= digits.length <= 10^4`
  * `0 <= digits[i] <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1363_LargestMultipleOfThree.java`](./Solution1363_LargestMultipleOfThree.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**
We can first sort the input array so that we can pick up digits one by one to derive the answer.
Then we declare a dp array which dp[i] represents the largest number after appending the current digit and the sum of digits has the attribute: `sum % 3 == i`.
Now let\'s do some case analysis:
1. current digit % 3 == 0: apparently we should append it to all candidates in the dp array
2. current digit % 3 != 0: we add the digit to each candidate and see if it results in a larger number than the number in the corresponding position of dp array.
When we compare two numbers, we simply compare their length based on the following reason:
1. the longer length, the larger number
2. If the length is the same, we need to know if current digit is larger than dp[j][0].
Since the digits array are sorted, it guarantees current digit >= dp[j][0].
If current digit > dp[j][0], we\'re done.
If current digit == dp[j][0], it means d[i] and dp[j][1:] must belong to the same slot.
So we know append current digit produces larger number if the new length is equal to or larger than the current one.

_Explanation source: [original post](https://leetcode.com/problems/largest-multiple-of-three/solutions/517986/)_

```java
import java.util.*;

public class Solution1363_LargestMultipleOfThree {
    public String largestMultipleOfThree(int[] digits) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1363_LargestMultipleOfThreeTest.java`](../../../../../../test/java/leetcode/dp/lc_1363_largest_multiple_of_three/java/Solution1363_LargestMultipleOfThreeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
