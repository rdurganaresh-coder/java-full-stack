<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #633 — Sum of Square Numbers

### *Binary Search · Math, Two Pointers, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#633** | 🟡 Medium | Math, Two Pointers, Binary Search | [`Solution0633_SumOfSquareNumbers_Approach1.java`](./Solution0633_SumOfSquareNumbers_Approach1.java) · [`Solution0633_SumOfSquareNumbers_Approach2.java`](./Solution0633_SumOfSquareNumbers_Approach2.java) · [`Solution0633_SumOfSquareNumbers_Approach3.java`](./Solution0633_SumOfSquareNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-square-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a non-negative integer `c`, decide whether there're two integers `a` and `b` such that `a^2 + b^2 = c`.

**Example 1:**
    
    
    **Input:** c = 5
    **Output:** true
    **Explanation:** 1 * 1 + 2 * 2 = 5
    

**Example 2:**
    
    
    **Input:** c = 3
    **Output:** false
    

**Constraints:**

  * `0 <= c <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0633_SumOfSquareNumbers_Approach1.java`](./Solution0633_SumOfSquareNumbers_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires determining whether a given non-negative integer \\( c \\) can be expressed as the sum of two squares. A mathematical theorem by Fermat states that a number can be represented as the sum of two squares if and only if all prime factors of the form \\( 4k + 3 \\) have even powers in its prime factorization. Leveraging this theorem, we can design an efficient algorithm to solve the problem.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Prime Factorization**:
    - We start by iterating over possible divisors `i`  from `2` to `\u221Ac`.
    - For each `i`, if `i` is a divisor of `c`, we count how many times `i` divides `c` (i.e., the power of `i` in the prime factorization of `c`.
    - If `i mod 4 = 3` and the power of `i` is odd, then `c` cannot be expressed as the sum of two squares, and we return `false`.

2. **Remaining Prime Factor**:
    - After checking all divisors up to ` \u221A{c}`, if the remaining value of ` c `1 is of the form ` 4k + 3 `, it must be raised to an even power. If it\'s not, we return `false`.

3. **Final Check**:
    - If none of the above conditions for returning `false` are met, we return `true`.

**Complexity**

- **Time Complexity**: ` O(sqrt{c}) ` because we iterate from 2 to ` sqrt{c} `1.
- **Space Complexity**: ` O(1) ` as we use only a constant amount of extra space.

---

**Step By Step Explanation**

Let\'s use an example ` c = 45 ` to demonstrate the approach.

1. **Initialization**:
    - Start with ` c = 45 `.

2. **Prime Factorization**:

| Iteration | Divisor  (i)  |  c \\% i  | c / i | Exponent Count | Comment                                |
|-----------|-----------------|--------------|-------------|----------------|----------------------------------------|
| 1         | 2               | 45 % 2 != 0  | -           | 0              | 2 is not a factor of 45                |
| 2         | 3               | 45 % 3 == 0  | 45 / 3 = 15 | 1              | 3 is a factor, count exponent          |
| 3         | 3               | 15 % 3 == 0  | 15 / 3 = 5  | 2              | 3 is a factor, count exponent          |
| 4         | 3               | 5 % 3 != 0   | -           | -              | 3 is no longer a factor                |
| 5         | 5               | 5 % 5 == 0   | -           | -              | 5 is a factor but does not affect logic|

3. **Final Prime Factorization Check**:
    - Remaining \\( c = 5 \\).
    - \\( 5 \\% 4 \
eq 3 \\) so final check passes.

4. **Conclusion**:
    - Since all conditions are satisfied, \\( c = 45 \\) can be expressed as a sum of two squares.

---

_Explanation source: [original post](https://leetcode.com/problems/sum-of-square-numbers/solutions/5324398/)_

```java
import java.util.*;

public class Solution0633_SumOfSquareNumbers_Approach1 {

    public boolean judgeSquareSum(int c) {
        for (long a = 0; a * a <= c; a++) {
            for (long b = 0; b * b <= c; b++) {
                if (a * a + b * b == c) return true;
            }
        }
        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0633_SumOfSquareNumbers_Approach2.java`](./Solution0633_SumOfSquareNumbers_Approach2.java)

```java
import java.util.*;

public class Solution0633_SumOfSquareNumbers_Approach2 {

    public boolean judgeSquareSum(int c) {
        for (long a = 0; a * a <= c; a++) {
            int b = c - (int) (a * a);
            int i = 1, sum = 0;
            while (sum < b) {
                sum += i;
                i += 2;
            }
            if (sum == b) return true;
        }
        return false;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0633_SumOfSquareNumbers_Approach3.java`](./Solution0633_SumOfSquareNumbers_Approach3.java)

```java
import java.util.*;

public class Solution0633_SumOfSquareNumbers_Approach3 {

    public boolean judgeSquareSum(int c) {
        for (long a = 0; a * a <= c; a++) {
            double b = Math.sqrt(c - a * a);
            if (b == (int) b) return true;
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0633_SumOfSquareNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0633_sum_of_square_numbers/java/Solution0633_SumOfSquareNumbers_Approach1Test.java)
- [`Solution0633_SumOfSquareNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0633_sum_of_square_numbers/java/Solution0633_SumOfSquareNumbers_Approach2Test.java)
- [`Solution0633_SumOfSquareNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0633_sum_of_square_numbers/java/Solution0633_SumOfSquareNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
