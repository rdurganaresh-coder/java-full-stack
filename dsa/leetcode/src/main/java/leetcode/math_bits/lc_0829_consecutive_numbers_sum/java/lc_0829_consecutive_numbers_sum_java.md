<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #829 — Consecutive Numbers Sum

### *Bit Manipulation & Math · Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#829** | 🔴 Hard | Math, Enumeration | [`Solution0829_ConsecutiveNumbersSum.java`](./Solution0829_ConsecutiveNumbersSum.java) | [Open Problem](https://leetcode.com/problems/consecutive-numbers-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer `n`, return _the number of ways you can write_`n` _as the sum of consecutive positive integers._

**Example 1:**
    
    
    **Input:** n = 5
    **Output:** 2
    **Explanation:** 5 = 2 + 3
    

**Example 2:**
    
    
    **Input:** n = 9
    **Output:** 3
    **Explanation:** 9 = 4 + 5 = 2 + 3 + 4
    

**Example 3:**
    
    
    **Input:** n = 15
    **Output:** 4
    **Explanation:** 15 = 8 + 7 = 4 + 5 + 6 = 1 + 2 + 3 + 4 + 5
    

**Constraints:**

  * `1 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: ☕ 🧮 Java+Math (triangular numbers) explained: simple/short/fast — [`Solution0829_ConsecutiveNumbersSum.java`](./Solution0829_ConsecutiveNumbersSum.java)

#### 📝 Explanation

**Intuition and Observations**

**The n = 1 case**

We can always form a sum of one consecutive integer (simply n itself).

**The n = 2 case**

Let's consider two consecutive numbers.  `(1 + k) +  (2 + k) = n`.  Then `1 + 2 + 2k = n`.  Then `3 + 2k = n`.  Then `2k = n - 3`.  This works when 2 divides `n - 3`.

**The n = 3 case**

Now, let's consider three consecutive numbers.  `(1 + k) + (2 + k) + (3 + k) = n`.  Then `6 + 3k = n`.  Then `3k = n - 6`.  This is works when 3 divides `n - 6`.

**The n = 4 case**

Next, let's consider four consecutive numbers.  `(1 + k) + (2 + k) + (3 + k) + (4 + k) = n`.  Then `10 + 4k = n`.  Then `4k = n - 10`.  This works when 4 divides `n - 10`

**The general case (m consective)**

A pattern is starting to become visible. But first, let's define `T[m]` as the m'th triangular number (the sum the integers from 1 to `m`, inclusive). We also note that the formula for `T[m]` is `m(m+1)/2`.

Finally, let's consider `m` consecutive numbers. Then we have `(1 + k) + ... + (m + k) = n`.  Then `T[m] + mk = n`, and so `mk = n - T[m]`.  This works when `m` divides `n - T[m]`.

**Finding the maximum value of `m` to try**

We note that `k` must be non-negative as we are looking for sums of consecutive positive integers.  Since `n - T[m]` is `mk`, this means `n - T[m] >= 0` and thus `T[m] <= n`.  (As a counter-example, in our "derivation" above, we start the series with `1 + k`, but if `k` is negative, then our first consecutive integer in the series is non-positive, which contradicts the conditions of the problem.)

We can compute the max index `m` of the triangular numbers we need with the quadratic equation. As stated above, the formula for `T[m]` is `m(m+1)/2`, and we said that `T[m] <= n` is required, so combining these, we have `m(m+1)/2 <= n`.  We solve this inequality for `m` to look for an upper bound on `m`.  We then have: `m^2 + m <= 2n`, and thus `m^2 + m - 2n <= 0`.  We apply the quadratic equation\* and discard the negative root\*, and thus, we arrive at `m <= (-1 + sqrt(1 + 8n)) / 2`\*. This means that the maximum index of the triangular numbers `maxTriangularIndex` to check is the integer floor of `(-1 + sqrt(1 + 8n)) / 2`.

(See the **Addendum** at the end for the explanations of the asterisks if you have questions like "why the postiive root?" or "how can we use the quadratic equation for an inequality?")

Now, to actually solve this, we could start with `ways = 1` and simply check every possible triangular number from `m=2` to `m=maxTriangularIndex` inclusive to see if `n - T[m]` is divisible by `m`.  It is computationally efficient to keep a running sum matching the triangular numbers by starting at `triangular=1` and looping from `m=2` to `maxTriangularIndex`, inclusive, and incrementing `triangular` by `m` each time at the beginning of the loop.  That is, we start at 1, and for `m=2` we add 2 to get `triangular=3`, for `m=3` we add 3 to get `triangular=6`, for `m=4` we add 4 to get `triangular=10`, etc.

Let's write some code!

**Complexity**

O(1) space, O(sqrt(n)) time.

We can see from the formula for the maximum triangular number that there is a square root of n factor.  We ignore the constant terms and coefficients.

Runtime:

3-4ms, faster than 93-97% as of July, 2022.
2ms, faster than 99.21% as of March, 2025.

**Standard Plea**

Thanks, and happy coding!

----

**\*Addendum: On Quadratic Inequalities**

In the last bullet point of the first section above, we did a bit of hand-waving regarding use of the quadratic equation for an inequality, and why we want only the positive root.  If you care about the argument, read on.  If not, feel free to skip this.  We are given that `n >= 1`, so we know that at the least, the smallest "max triangular number" allowed would be 1.  Additionally, `m` is the number of consecutive integers we are adding, thus we never consider `m < 1`.  This is why we can disregard the negative root for `m` - applying the quadratic formula and applying `n >= 1`, we can see that the negative root is at most -2, which contradicts `m >= 1`.  Now, we know we have a parabola `f(m) = m^2 + m - 2n` with a minimum (due to the positive coefficient of the `m^2` term), and we are seeking the positive root; therefore, we know `m` must remain less than this positive root.  Then our inequality is `f(m) <= 0`.  Suppose `r` is the positive root of `f`.  Then `f(r)` is zero.  Additionally, we know since r is the positive root and since the parabola has a minimum at some m smaller than this root, that `f(r + epsilon) > 0`, and `f(r - epsilon) < 0` for any positive sufficiently small epsilon.  That is, we know in the region of the positive root that the parabola is increasing as `m` increases.   Thus, to stay in the portion of the parabola below or on the m-axis, that is, to satisfy `f(m) <= 0`, the maximum integer value of `m` is no greater than the positive root which is `(-1 + sqrt(1 + 8n)) / 2` by the quadratic equation.  This is why we say `m <= (-1 + sqrt(1 + 8n)) / 2`.

_Explanation source: [original post](https://leetcode.com/problems/consecutive-numbers-sum/solutions/2301548/)_

```java
import java.util.*;

public class Solution0829_ConsecutiveNumbersSum {

    public int consecutiveNumbersSum(int n) {
        // Note: 8n can overflow int for problem bounds.
        // So cast to double before multiplying by 8.
	    final double eightN = (8d * ((double) n));
        final double maxM = (-1d + Math.sqrt(1d + eightN)) / 2d;
        final int maxTriangularIndex = (int) Math.floor(maxM);
        // Start with 1 as a known valid case.
        int ways = 1;
        int triangular = 1;
        // Check consecutive number counts up to maxTriangular.
        for (int m = 2; m <= maxTriangularIndex; ++m) {
            triangular += m;
            final int difference = n - triangular;
            if ((difference % m) == 0) {
                ways++;
            }
        }
        return ways;
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0829_ConsecutiveNumbersSumTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0829_consecutive_numbers_sum/java/Solution0829_ConsecutiveNumbersSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
