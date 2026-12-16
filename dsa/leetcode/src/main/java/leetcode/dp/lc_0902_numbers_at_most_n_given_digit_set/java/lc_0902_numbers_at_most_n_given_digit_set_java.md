<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #902 — Numbers At Most N Given Digit Set

### *Dynamic Programming · Array, Math, String, Binary Search, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#902** | 🔴 Hard | Array, Math, String, Binary Search, Dynamic Programming | [`Solution0902_NumbersAtMostNGivenDigitSet_Approach1.java`](./Solution0902_NumbersAtMostNGivenDigitSet_Approach1.java) · [`Solution0902_NumbersAtMostNGivenDigitSet_Approach2.java`](./Solution0902_NumbersAtMostNGivenDigitSet_Approach2.java) | [Open Problem](https://leetcode.com/problems/numbers-at-most-n-given-digit-set/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of `digits` which is sorted in **non-decreasing** order. You can write numbers using each `digits[i]` as many times as we want. For example, if `digits = ['1','3','5']`, we may write numbers such as `'13'`, `'551'`, and `'1351315'`.

Return _the number of positive integers that can be generated_ that are less than or equal to a given integer `n`.

**Example 1:**
    
    
    **Input:** digits = ["1","3","5","7"], n = 100
    **Output:** 20
    **Explanation:**
    The 20 numbers that can be written are:
    1, 3, 5, 7, 11, 13, 15, 17, 31, 33, 35, 37, 51, 53, 55, 57, 71, 73, 75, 77.
    

**Example 2:**
    
    
    **Input:** digits = ["1","4","9"], n = 1000000000
    **Output:** 29523
    **Explanation:**
    We can write 3 one digit numbers, 9 two digit numbers, 27 three digit numbers,
    81 four digit numbers, 243 five digit numbers, 729 six digit numbers,
    2187 seven digit numbers, 6561 eight digit numbers, and 19683 nine digit numbers.
    In total, this is 29523 integers that can be written using the digits array.
    

**Example 3:**
    
    
    **Input:** digits = ["7"], n = 8
    **Output:** 1
    

**Constraints:**

  * `1 <= digits.length <= 9`
  * `digits[i].length == 1`
  * `digits[i]` is a digit from `'1'` to `'9'`.
  * All the values in `digits` are **unique**.
  * `digits` is sorted in **non-decreasing** order.
  * `1 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0902_NumbersAtMostNGivenDigitSet_Approach1.java`](./Solution0902_NumbersAtMostNGivenDigitSet_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

JUST SIMPLE TRY ALL CASES  BY PAPER - PEN , YOU GOT ALL YOUR ANSWERS, IT IS SIMPLE COUNTING OF NUMBER SMALLER THAN **n** USING **digits** ARRAY.
*

---
*

---
*

---
*

---
* All things goes fine till we are not filling kth position digit, we need to take care for filling kth position digit.
\t

**Lets code \uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB\uD83D\uDCBB**

---
> `writting this approch in o(1) space credited to @Cosmic_Phantom`

---
**SPACE =  O(1)
TIME = O(logn)**
---

.
.
--- Dp approch

---
**SPACE =  O(logn)
TIME = O(logn)**

---
---

>> **here (log n) term is because :**

_Explanation source: [original post](https://leetcode.com/problems/numbers-at-most-n-given-digit-set/solutions/1633656/)_

```java
import java.util.*;

public class Solution0902_NumbersAtMostNGivenDigitSet_Approach1 {
    public int atMostNGivenDigitSet(String[] D, int N) {
        String S = String.valueOf(N);
        int K = S.length();
        int[] dp = new int[K+1];
        dp[K] = 1;

        for (int i = K-1; i >= 0; --i) {
            // compute dp[i]
            int Si = S.charAt(i) - '0';
            for (String d: D) {
                if (Integer.valueOf(d) < Si)
                    dp[i] += Math.pow(D.length, K-i-1);
                else if (Integer.valueOf(d) == Si)
                    dp[i] += dp[i+1];
            }
        }

        for (int i = 1; i < K; ++i)
            dp[0] += Math.pow(D.length, i);
        return dp[0];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0902_NumbersAtMostNGivenDigitSet_Approach2.java`](./Solution0902_NumbersAtMostNGivenDigitSet_Approach2.java)

```java
import java.util.*;

public class Solution0902_NumbersAtMostNGivenDigitSet_Approach2 {
    public int atMostNGivenDigitSet(String[] D, int N) {
        int B = D.length; // bijective-base B
        char[] ca = String.valueOf(N).toCharArray();
        int K = ca.length;
        int[] A = new int[K];
        int t = 0;

        for (char c: ca) {
            int c_index = 0;  // Largest such that c >= D[c_index - 1]
            boolean match = false;
            for (int i = 0; i < B; ++i) {
                if (c >= D[i].charAt(0))
                    c_index = i+1;
                if (c == D[i].charAt(0))
                    match = true;
            }

            A[t++] = c_index;
            if (match) continue;

            if (c_index == 0) { // subtract 1
                for (int j = t-1; j > 0; --j) {
                    if (A[j] > 0) break;
                    A[j] += B;
                    A[j-1]--;
                }
            }

            while (t < K)
                A[t++] = B;
            break;
        }

        int ans = 0;
        for (int x: A)
            ans = ans * B + x;
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0902_NumbersAtMostNGivenDigitSet_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0902_numbers_at_most_n_given_digit_set/java/Solution0902_NumbersAtMostNGivenDigitSet_Approach1Test.java)
- [`Solution0902_NumbersAtMostNGivenDigitSet_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0902_numbers_at_most_n_given_digit_set/java/Solution0902_NumbersAtMostNGivenDigitSet_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
