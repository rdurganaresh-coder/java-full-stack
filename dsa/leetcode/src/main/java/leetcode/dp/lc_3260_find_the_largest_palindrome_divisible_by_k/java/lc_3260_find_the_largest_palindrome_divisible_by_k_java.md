<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3260 — Find the Largest Palindrome Divisible by K

### *Dynamic Programming · Math, String, Dynamic Programming, Greedy, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3260** | 🔴 Hard | Math, String, Dynamic Programming, Greedy, Number Theory | [`Solution3260_FindTheLargestPalindromeDivisibleByK.java`](./Solution3260_FindTheLargestPalindromeDivisibleByK.java) | [Open Problem](https://leetcode.com/problems/find-the-largest-palindrome-divisible-by-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **positive** integers `n` and `k`.

An integer `x` is called **k-palindromic** if:

  * `x` is a palindrome.
  * `x` is divisible by `k`.



Return the**largest** integer having `n` digits (as a string) that is **k-palindromic**.

**Note** that the integer must **not** have leading zeros.

**Example 1:**

**Input:** n = 3, k = 5

**Output:** "595"

**Explanation:**

595 is the largest k-palindromic integer with 3 digits.

**Example 2:**

**Input:** n = 1, k = 4

**Output:** "8"

**Explanation:**

4 and 8 are the only k-palindromic integers with 1 digit.

**Example 3:**

**Input:** n = 5, k = 6

**Output:** "89898"

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= k <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [Java] Optimal O(N) Greedy Number Theory | 100% Beat Rate — [`Solution3260_FindTheLargestPalindromeDivisibleByK.java`](./Solution3260_FindTheLargestPalindromeDivisibleByK.java)

#### 📝 Explanation

**Intuition**

To make an $N$-digit palindrome maximal, we greedily make outer digits as large as possible ($9$). Divisibility rules for $K \in [1, 9]$ restrict only the boundary digits:
- $K \in \{1, 3, 9\}$: All 9's (sum $9n \equiv 0 \pmod 9$).
- $K = 2$: Boundary must be $8$.
- $K = 4$: Boundaries must be $88$.
- $K = 5$: Boundary must be $5$.
- $K = 8$: Boundaries must be $888$.
- $K = 6$: Boundary is $8$, and middle $1$ or $2$ digits adjust to make digit sum divisible by $3$.
- $K = 7$: Boundaries are $9$, testing middle $1$ or $2$ digits $\pmod 7$.

**Approach**

1. Handle $K \in \{1, 2, 3, 4, 5, 8, 9\}$ via direct boundary placement.
2. For $K = 6$, compute sum with boundary $8$'s and middle $9$'s, then search middle digit $d \in [9..0]$ for $\sum \equiv 0 \pmod 3$.
3. For $K = 7$, precalculate powers of $10 \pmod 7$ and search middle digit $d \in [9..0]$ to make the total remainder $0$.

**Complexity**

- Time complexity: $$\mathcal{O}(N)$$ single-pass linear time.
- Space complexity: $$\mathcal{O}(N)$$ output string.

**Code (Java)**

**Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/find-the-largest-palindrome-divisible-by-k/solutions/8512197/)_

```java
import java.util.*;

public class Solution3260_FindTheLargestPalindromeDivisibleByK {
    public String largestPalindrome(int n, int k) {
        char[] ans = new char[n];
        if (k == 1 || k == 3 || k == 9) { Arrays.fill(ans, '9'); return new String(ans); }
        if (k == 2) { Arrays.fill(ans, '9'); ans[0] = ans[n - 1] = '8'; return new String(ans); }
        if (k == 4) {
            Arrays.fill(ans, '9'); ans[0] = ans[n - 1] = '8';
            if (n >= 2) ans[1] = ans[n - 2] = '8';
            return new String(ans);
        }
        if (k == 5) { Arrays.fill(ans, '9'); ans[0] = ans[n - 1] = '5'; return new String(ans); }
        if (k == 8) {
            Arrays.fill(ans, '9'); int lim = Math.min(3, n);
            for (int i = 0; i < lim; i++) ans[i] = ans[n - 1 - i] = '8';
            return new String(ans);
        }
        if (k == 6) {
            if (n == 1) return "6"; if (n == 2) return "66";
            Arrays.fill(ans, '9'); ans[0] = ans[n - 1] = '8';
            int sum = 16 + 9 * (n - 2);
            if (n % 2 == 1) {
                int mid = n / 2;
                for (int d = 9; d >= 0; d--) if ((sum - 9 + d) % 3 == 0) { ans[mid] = (char) ('0' + d); break; }
            } else {
                int m1 = n / 2 - 1, m2 = n / 2;
                for (int d = 9; d >= 0; d--) if ((sum - 18 + 2 * d) % 3 == 0) { ans[m1] = ans[m2] = (char) ('0' + d); break; }
            }
            return new String(ans);
        }
        Arrays.fill(ans, '9');
        int[] mod7 = new int[n]; mod7[0] = 1;
        for (int i = 1; i < n; i++) mod7[i] = (mod7[i - 1] * 10) % 7;
        int base = 0;
        for (int i = 0; i < n; i++) base = (base + 9 * mod7[i]) % 7;
        if (n % 2 == 1) {
            int mid = n / 2;
            for (int d = 9; d >= 0; d--) if ((base - (9 - d) * mod7[mid]) % 7 == 0) { ans[mid] = (char) ('0' + d); break; }
        } else {
            int m1 = n / 2 - 1, m2 = n / 2, f = (mod7[m1] + mod7[m2]) % 7;
            for (int d = 9; d >= 0; d--) if ((base - (9 - d) * f) % 7 == 0) { ans[m1] = ans[m2] = (char) ('0' + d); break; }
        }
        return new String(ans);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3260_FindTheLargestPalindromeDivisibleByKTest.java`](../../../../../../test/java/leetcode/dp/lc_3260_find_the_largest_palindrome_divisible_by_k/java/Solution3260_FindTheLargestPalindromeDivisibleByKTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
