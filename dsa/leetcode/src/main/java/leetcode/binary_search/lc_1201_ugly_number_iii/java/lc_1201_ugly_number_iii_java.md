<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1201 — Ugly Number III

### *Binary Search · Math, Binary Search, Combinatorics, Number Theory, Least Common Multiple, Euclidean Algorithm, Greatest Common Divisor, Inclusion-Exclusion Principle*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1201** | 🟡 Medium | Math, Binary Search, Combinatorics, Number Theory, Least Common Multiple, Euclidean Algorithm, Greatest Common Divisor, Inclusion-Exclusion Principle | [`Solution1201_UglyNumberIii_Approach1.java`](./Solution1201_UglyNumberIii_Approach1.java) · [`Solution1201_UglyNumberIii_Approach2.java`](./Solution1201_UglyNumberIii_Approach2.java) · [`Solution1201_UglyNumberIii_Approach3.java`](./Solution1201_UglyNumberIii_Approach3.java) | [Open Problem](https://leetcode.com/problems/ugly-number-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An **ugly number** is a positive integer that is divisible by `a`, `b`, or `c`.

Given four integers `n`, `a`, `b`, and `c`, return the `n^th` **ugly number**.

**Example 1:**
    
    
    **Input:** n = 3, a = 2, b = 3, c = 5
    **Output:** 4
    **Explanation:** The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3^rd is 4.
    

**Example 2:**
    
    
    **Input:** n = 4, a = 2, b = 3, c = 4
    **Output:** 6
    **Explanation:** The ugly numbers are 2, 3, 4, 6, 8, 9, 10, 12... The 4^th is 6.
    

**Example 3:**
    
    
    **Input:** n = 5, a = 2, b = 11, c = 13
    **Output:** 10
    **Explanation:** The ugly numbers are 2, 4, 6, 8, 10, 11, 12, 13... The 5^th is 10.
    

**Constraints:**

  * `1 <= n, a, b, c <= 10^9`
  * `1 <= a * b * c <= 10^18`
  * It is guaranteed that the result will be in range `[1, 2 * 10^9]`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1201_UglyNumberIii_Approach1.java`](./Solution1201_UglyNumberIii_Approach1.java)

```java
import java.util.*;

public class Solution1201_UglyNumberIii_Approach1 {

    public int nthUglyNumber(int n, int a, int b, int c) {
        // Precompute four LCMs so each evaluation of f(x) takes O(1) time.
        long lab = lcm(a, b);
        long lac = lcm(a, c);
        long lbc = lcm(b, c);
        long labc = lcm(lab, c);

        // Binary search for the smallest x with f(x) >= n, the n-th ugly number.
        long lo = 1,
            hi = 2000000000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (countUgly(mid, a, b, c, lab, lac, lbc, labc) >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    // Inclusion-exclusion: count the ugly numbers in [1, x].
    private long countUgly(
        long x,
        long a,
        long b,
        long c,
        long lab,
        long lac,
        long lbc,
        long labc
    ) {
        return x / a + x / b + x / c - x / lab - x / lac - x / lbc + x / labc;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
}
```

### 💡 Approach 2: ✅ No Binary Search: Jump Close, Walk ≤ 4 Steps — [`Solution1201_UglyNumberIii_Approach2.java`](./Solution1201_UglyNumberIii_Approach2.java)

#### 📝 Explanation

**How Many Ugly Numbers Are There up to x?**

Finding the -th ugly number directly is hard. Counting the ugly numbers up to some  is easy, and both approaches below are built on it.

Add the three lists. A number in two lists was counted twice, and it is a multiple of the  of the two, so take those away once. A number in all three was added three times and taken away three times, so add it back.

**Approach 1: Binary Search on the Count**

**The standard part.**
The count never goes down when  grows. So the -th ugly number is the first  with , and binary search finds it.

**The range.**
The first  multiples of the smallest of , ,  are already  ugly numbers, so the answer is at most .

**Complexity**

Let $$m = \max(a, b, c)$$.

**Time** $$O(\log m + \log (n \cdot \min(a, b, c)))$$
The  calls take $$O(\log m)$$, and every step of the search is one .

**Space** $$O(1)$$

**Approach 2: Jump Close, Then Walk**

**The twist: no search.**
The pattern of ugly numbers repeats every  numbers, and every period holds  of them.

So  ugly numbers need about  numbers. Three moves replace the search.

**1. Jump** to that number.
**2. Snap** to the last ugly number up to it and count how many we have.
**3. Walk** from one ugly number to the next, or to the previous one, until we have exactly . The next one is the nearest multiple of ,  or  above .

**Why the walk is short.**
Each of the seven divisions in  rounds down by less than 1. Four of them are added and three are taken away, so  is less than 4 below and less than 3 above the even spread. The jump rounds down too, by less than one ugly number. Together: at most 4 steps forward or at most 2 steps back.

**Complexity**

**Time** $$O(\log m)$$
Only the  calls depend on the input. The jump, two counts and at most 4 steps are a fixed amount of work.

**Space** $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/ugly-number-iii/solutions/8630156/)_

```java
import java.util.*;

import java.math.BigInteger;

public class Solution1201_UglyNumberIii_Approach2 {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b), ac = lcm(a, c), bc = lcm(b, c), abc = lcm(ab, c);
        LongUnaryOperator count = x -> x / a + x / b + x / c - x / ab - x / bc - x / ac + x / abc;  // ugly numbers up to x

        long x = BigInteger.valueOf(n).multiply(BigInteger.valueOf(abc))  // n * abc does not fit in long
                .divide(BigInteger.valueOf(count.applyAsLong(abc))).longValue();  // every abc numbers hold count(abc) ugly ones, evenly enough
        x = Math.max(x / a * a, Math.max(x / b * b, x / c * c));  // the last ugly number up to x
        long have = count.applyAsLong(x);
        while (have < n) {  // too few: step to the next ugly number
            x = Math.min(x - x % a + a, Math.min(x - x % b + b, x - x % c + c));
            have++;
        }
        while (have > n) {  // too many: step back to the previous one
            x--;
            x = Math.max(x / a * a, Math.max(x / b * b, x / c * c));
            have--;
        }
        return (int) x;
    }

    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}
```

### 💡 Approach 3: 🌟 0ms | Beats 100.00%  ||  Easy Approach  ||  C++, Java, JavaScript, TypeScript, Python3, Go — [`Solution1201_UglyNumberIii_Approach3.java`](./Solution1201_UglyNumberIii_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Calculate the LCM of each pair and all three numbers using GCD.
2. Binary search for the answer in the range `[1, 2 × 10⁹]`.
3. For each `mid`, count the numbers divisible by `a`, `b`, or `c` using inclusion-exclusion:

   `count = mid/a + mid/b + mid/c`

   `- mid/lcm(a,b) - mid/lcm(a,c) - mid/lcm(b,c)`

   `+ mid/lcm(a,b,c)`

4. If `count >= n`, search in the left half. Otherwise, search in the right half.
5. When the search ends, `low` gives the nth ugly number.

---

_Explanation source: [original post](https://leetcode.com/problems/ugly-number-iii/solutions/8630279/)_

```java
import java.util.*;

public class Solution1201_UglyNumberIii_Approach3 {
    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }
    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;
        long ab = lcm(A, B), ac = lcm(A, C), bc = lcm(B, C), abc = lcm(ab, C);
        long lo = 1, hi = 2000000000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long cnt = mid / A + mid / B + mid / C
                     - mid / ab - mid / ac - mid / bc
                     + mid / abc;
            if (cnt >= n) hi = mid;
            else lo = mid + 1;
        }
        return (int)lo;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1201_UglyNumberIii_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1201_ugly_number_iii/java/Solution1201_UglyNumberIii_Approach1Test.java)
- [`Solution1201_UglyNumberIii_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1201_ugly_number_iii/java/Solution1201_UglyNumberIii_Approach2Test.java)
- [`Solution1201_UglyNumberIii_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1201_ugly_number_iii/java/Solution1201_UglyNumberIii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
