<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2749 — Minimum Operations to Make the Integer Zero

### *Bit Manipulation & Math · Bit Manipulation, Brainteaser, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2749** | 🟡 Medium | Bit Manipulation, Brainteaser, Enumeration | [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1.java`](./Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1.java) · [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2.java`](./Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2.java) · [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3.java`](./Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-the-integer-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `num1` and `num2`.

In one operation, you can choose integer `i` in the range `[0, 60]` and subtract `2^i + num2` from `num1`.

Return _the integer denoting the**minimum** number of operations needed to make_ `num1` _equal to_ `0`.

If it is impossible to make `num1` equal to `0`, return `-1`.

**Example 1:**
    
    
    **Input:** num1 = 3, num2 = -2
    **Output:** 3
    **Explanation:** We can make 3 equal to 0 with the following operations:
    - We choose i = 2 and subtract 2^2 + (-2) from 3, 3 - (4 + (-2)) = 1.
    - We choose i = 2 and subtract 2^2 + (-2) from 1, 1 - (4 + (-2)) = -1.
    - We choose i = 0 and subtract 2^0 + (-2) from -1, (-1) - (1 + (-2)) = 0.
    It can be proven, that 3 is the minimum number of operations that we need to perform.
    

**Example 2:**
    
    
    **Input:** num1 = 5, num2 = 7
    **Output:** -1
    **Explanation:** It can be proven, that it is impossible to make 5 equal to 0 with the given operation.
    

**Constraints:**

  * `1 <= num1 <= 10^9`
  * `-10^9 <= num2 <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1.java`](./Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1.java)

```java
import java.util.*;

public class Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1 {

    public int makeTheIntegerZero(int num1, int num2) {
        int k = 1;
        while (true) {
            long x = num1 - (long) num2 * k;
            if (x < k) {
                return -1;
            }
            if (k >= Long.bitCount(x)) {
                return k;
            }
            k++;
        }
    }
}
```

### 💡 Approach 2: Minimum Operations to Make the Integer Zero || Beats 100% — [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2.java`](./Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2.java)

#### 📝 Explanation

---

**Approach: Enumeration**

**Intuition**

Suppose we perform $k$ operations. Each operation subtracts $(2^i + num2)$.

After $k$ operations:

$$
\begin{aligned}
x = num1 - k \cdot num2
\end{aligned}
$$

We need to check if $x$ can be written as the sum of exactly $k$ <a href="https://leetcode.com/problems/power-of-two/solutions/7059233/one-simple-trick-beats-100">powers of two</a>.

<details><summary>SHOW PROOF</summary>

$$
\begin{aligned}
num1 - (2^{i_1} + num2)
  &= num1 - 2^{i_1} - num2
  && \color{gray}\text{First operation} \\

num1 - (2^{i_1} + 2^{i_2} + \dots + 2^{i_k} + k \cdot num2)
  &= num1 - (2^{i_1} + 2^{i_2} + \dots + 2^{i_k}) - k \cdot num2
  && \color{gray}\text{$k$ operations} \\

num1 - k \cdot num2
  &= (2^{i_1} + 2^{i_2} + \dots + 2^{i_k} )
  && \color{gray}\text{Sum of powers} \\\\

\end{aligned}
$$

---
$$
\begin{aligned}

c &= count\_ones(num1 - k \cdot num2)
  && \color{gray}\text{Count setbits} \\

c &\le k
  && \color{gray}\text{Minimum operations} \\
\end{aligned}
$$

</details>

---

Let $f(x)$ = number of ones in the binary representation of $x$.

Non-negativity:
$$
\begin{aligned}
x \geq 0
\end{aligned}
$$

Lower bound:
$$
\begin{aligned}
k \geq f(x)
\end{aligned}
$$
- because we need at least that many powers of two.

Upper bound:
$$
\begin{aligned}
k \leq x
\end{aligned}
$$

 - because at most $x$ ones are possible.

Thus, the condition is:

$$
\begin{aligned}
f(x) \leq k \leq x
\end{aligned}
$$

---

**Algorithm**

1. Iterate $k$ from $1$ to $60$.

   * $60$ is enough because $2^{60}$ already exceeds the problem constraints.
2. For each $k$, compute $x = num1 - k \cdot num2$.
3. If $x \geq 0$ and $f(x) \leq k \leq x$, return $k$.
4. If no valid $k$ exists, return $-1$.

---

* **Time Complexity:** $O(60) = O(1)$.
* **Space Complexity:** $O(1)$.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-the-integer-zero/solutions/7156788/)_

```java
import java.util.*;

public class Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2 {
    public int makeTheIntegerZero(int num1, int num2) {
        for (int k = 1; k <= 60; k++) {
            long x = 1L * num1 - 1L * num2 * k;
            if (x < k) {
                return -1;
            }
            if (k >= Long.bitCount(x)) {
                return k;
            }
        }
        return -1;
    }
}
```

### 💡 Approach 3: Beats 100% | ⚡ 0ms | 🔑 Bit Manipulation | 🔍 Full Explanation — [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3.java`](./Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3.java)

#### 📝 Explanation

**Understanding the problem (Intuition)**

You're given two integers `num1` and `num2`. In one operation you choose an integer `i` in the range `[0, 60]` and subtract `2^i + num2` from `num1`.

After performing `t` operations, the new value of `num1` becomes:

We want the final value to equal `0`. Rearranging, if `s` is the total sum of the chosen `t` powers of two, then:

So for a particular `t`, `s` must be a non-negative integer that can be expressed as a sum of exactly `t` powers of two (repetition allowed). Our job is to find the **minimum** `t` (number of operations) satisfying that condition, or return `-1` if impossible.

---

**Key observations (why bits?)**

* Every number `s` has a unique binary representation. The number of `1` bits in `s` (the population count or `popcount`) is the **minimum** number of powers of two needed to represent `s` (because each `1` corresponds to a distinct power-of-two term).

* Since we may repeat powers of two (e.g., use `2^0` multiple times), we can increase the number of terms beyond `popcount(s)` up to `s` (by breaking powers down into multiple `1`s). Thus it is possible to represent `s` as a sum of exactly `t` powers of two iff:

(Here `t <= s` is required because the smallest power-of-two is `1`, and the sum of `t` ones is `t`.)

* Therefore for each candidate `t` we compute `s = num1 - t * num2`. If `s >= 0` and `popcount(s) <= t <= s`, then `t` is feasible.

---

**Approach (step-by-step)**

1. **Iterate over t**: because `i` can be chosen from `[0, 60]` each operation, a safe bound for the number of operations is `t` up to `60` (in practice loops from `1` to `60`, optionally including `0`). We test every `t` starting from `0` (or `1`) upwards and return the first feasible `t`.

   * Why `60`? The constraint on `i` is `0..60`, and t larger than `60` rarely adds value because the constraints and integer sizes used in the problem make `t > 60` unnecessary for valid inputs (and typical accepted solutions test up to 60). It's a safe, small, constant bound.

2. **Compute the required sum `s`** for this `t`:

3. **Check feasibility**:

   * If `s < 0`, it's impossible for this `t` (we can't represent a negative sum as a sum of powers of two), so continue.
   * If `s < t`, it is impossible because the minimum sum using `t` terms (all `2^0 = 1`) is `t`.
   * Compute `ones = popcount(s)` (number of `1` bits). If `ones <= t` (and by previous check `t <= s`), then `t` is feasible and is the minimum because we scan `t` in increasing order.

4. **Return** the first feasible `t`. If none of `0..60` work, return `-1`.

---

**Edge cases & notes**

* Use a wider integer type (e.g., `long long` / `long`) for `s = num1 - t * num2` because intermediate multiplication may overflow 32-bit.
* If `num1 == 0`, the answer is `0` (no operations needed).
* If `num2` is negative, `s` may grow with `t`, so exploring up to 60 is still necessary.
* If `s` is extremely large, `popcount` still works, but `t <= s` check prevents impossible small `t` values.

---

**Built-in helpers and portability**

* Many languages offer built-in popcount functions:

  * C++: `__builtin_popcountll(x)` for `long long`.
  * Java: `Long.bitCount(x)`.
  * C#: `BitOperations.PopCount((ulong)s)` (or manual bit counting if unavailable).
  * Python: `bin(x).count('1')` or use `x.bit_count()` in Python 3.8+.

If a built-in is unavailable, implement a small function that counts set bits (e.g., `while(x) { count += x & 1; x >>= 1; }`).

---

**Time and space complexity**

* We try at most `61` values of `t` (from `0` to `60`), constant bound.
* For each `t` we compute `popcount(s)` which costs `O(log s)` in the number of bits (worst-case \~60 iterations). So overall complexity is `O(60 * 60)` at worst, i.e., `O(1)` constant time for practical purposes.
* Space complexity is `O(1)`.

---

**Worked example: `num1 = 3, num2 = -2`**

We test increasing `t`:

* `t = 0`: `s = 3`. `popcount(3) = 2`. Condition `popcount <= t` fails (2 <= 0 false).
* `t = 1`: `s = 3 - 1*(-2) = 5`. `popcount(5) = 2`. Need `2 <= 1` false.
* `t = 2`: `s = 3 - 2*(-2) = 7`. `popcount(7) = 3`. Need `3 <= 2` false.
* `t = 3`: `s = 3 - 3*(-2) = 9`. `popcount(9) = 2`. We have `2 <= 3` and `3 <= 9` → feasible. So answer = `3`.

---

**Final verdict**

Scan `t` from `0..60`. For each `t` compute `s = num1 - t * num2`. If `s >= 0 && s >= t && popcount(s) <= t`, return `t`. Otherwise after the loop return `-1`.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-the-integer-zero/solutions/7156791/)_

```java
import java.util.*;

public class Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3 {
    public int makeTheIntegerZero(int num1, int num2) {
        for (int t = 0; t <= 60; t++) {
            long s = (long) num1 - (long) t * num2;
            if (s < 0) continue;
            if (s < t) continue;
            int ones = Long.bitCount(s);
            if (ones <= t) return t;
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2749_minimum_operations_to_make_the_integer_zero/java/Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1Test.java)
- [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2749_minimum_operations_to_make_the_integer_zero/java/Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2Test.java)
- [`Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2749_minimum_operations_to_make_the_integer_zero/java/Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
