<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2217 — Find Palindrome With Fixed Length

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2217** | 🟡 Medium | Array, Math | [`Solution2217_FindPalindromeWithFixedLength.java`](./Solution2217_FindPalindromeWithFixedLength.java) | [Open Problem](https://leetcode.com/problems/find-palindrome-with-fixed-length/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `queries` and a **positive** integer `intLength`, return _an array_ `answer` _where_ `answer[i]` _is either the_`queries[i]^th` _smallest**positive palindrome** of length_ `intLength` _or_ `-1` _if no such palindrome exists_.

A **palindrome** is a number that reads the same backwards and forwards. Palindromes cannot have leading zeros.

**Example 1:**
    
    
    **Input:** queries = [1,2,3,4,5,90], intLength = 3
    **Output:** [101,111,121,131,141,999]
    **Explanation:**
    The first few palindromes of length 3 are:
    101, 111, 121, 131, 141, 151, 161, 171, 181, 191, 202, ...
    The 90^th palindrome of length 3 is 999.
    

**Example 2:**
    
    
    **Input:** queries = [2,4,6], intLength = 4
    **Output:** [1111,1331,1551]
    **Explanation:**
    The first six palindromes of length 4 are:
    1001, 1111, 1221, 1331, 1441, and 1551.
    

**Constraints:**

  * `1 <= queries.length <= 5 * 10^4`
  * `1 <= queries[i] <= 10^9`
  * `1 <= intLength <= 15`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2217_FindPalindromeWithFixedLength.java`](./Solution2217_FindPalindromeWithFixedLength.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Observation:
length = 1
pallindrome starts from 1
length = 2
pallindrome starts from 11
length = 3
pallindrome starts from 101
length = 4
pallindrome starts from 1001

To approach this problem we can see that we can consider only half the digits and rest of the half is repeated:
for example:
length = 1

length = 2
p1 | p2
 1 | 1
            2 | 2
            3 | 3
            4 | 4

length = 3
omit the first character in the reversed part
p1 | p2
10 | 01 = 101
11 | 11 = 111
12 | 21 = 121
13 | 31 = 131
14 | 41 = 141

99 | 99 = 999

length = 4
p1 | p2
10 | 01 = 1001
11 | 11 = 1111
12 | 21 = 1221
13 | 31 = 1331
14 | 41 = 1441

99 | 99

Hence the start of pallindrome of
length 4 : | x= 4/2 -1 |   10^(x-1)
10
length 5 : | x= (5+1)/2-1 | 10^(x-1)
100
length 6 : | x=6/2 |10^(x-1)
100

Hence the end of pallindrome of
length 4 : | x= 4/2 -1 = 1 |   10^x-1
99
length 5 : | x= (5+1)/2-1 = 2| 10^x-1
999
length 6 : | x=6/2 = 3 | 10^x-1
999
for even just reverse and add
for odd just reverse the number by ommiting the last character by doing (number/10)

**Approach**

self explanatory Code

**Complexity**

- Time complexity: o(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-palindrome-with-fixed-length/solutions/4599778/)_

```java
import java.util.*;

public class Solution2217_FindPalindromeWithFixedLength {
    public long[] kthPalindrome(int[] queries, int intLength) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2217_FindPalindromeWithFixedLengthTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2217_find_palindrome_with_fixed_length/java/Solution2217_FindPalindromeWithFixedLengthTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
