<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3405 — Count the Number of Arrays with K Matching Adjacent Elements

### *Bit Manipulation & Math · Math, Combinatorics, Fermat's Little Theorem*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3405** | 🔴 Hard | Math, Combinatorics, Fermat's Little Theorem | [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1.java`](./Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1.java) · [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2.java`](./Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2.java) · [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3.java`](./Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-the-number-of-arrays-with-k-matching-adjacent-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given three integers `n`, `m`, `k`. A **good array** `arr` of size `n` is defined as follows:

  * Each element in `arr` is in the **inclusive** range `[1, m]`.
  * _Exactly_ `k` indices `i` (where `1 <= i < n`) satisfy the condition `arr[i - 1] == arr[i]`.



Return the number of **good arrays** that can be formed.

Since the answer may be very large, return it **modulo**`10^9 + 7`.

**Example 1:**

**Input:** n = 3, m = 2, k = 1

**Output:** 4

**Explanation:**

  * There are 4 good arrays. They are `[1, 1, 2]`, `[1, 2, 2]`, `[2, 1, 1]` and `[2, 2, 1]`.
  * Hence, the answer is 4.



**Example 2:**

**Input:** n = 4, m = 2, k = 2

**Output:** 6

**Explanation:**

  * The good arrays are `[1, 1, 1, 2]`, `[1, 1, 2, 2]`, `[1, 2, 2, 2]`, `[2, 1, 1, 1]`, `[2, 2, 1, 1]` and `[2, 2, 2, 1]`.
  * Hence, the answer is 6.



**Example 3:**

**Input:** n = 5, m = 2, k = 0

**Output:** 2

**Explanation:**

  * The good arrays are `[1, 2, 1, 2, 1]` and `[2, 1, 2, 1, 2]`. Hence, the answer is 2.



**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= m <= 10^5`
  * `0 <= k <= n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1.java`](./Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1.java)

```java
import java.util.*;

public class Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1 {

    static final int MOD = (int) 1e9 + 7;
    static final int MX = 100000;
    static long[] fact = new long[MX];
    static long[] invFact = new long[MX];

    static long qpow(long x, int n) {
        long res = 1;
        while (n > 0) {
            if ((n & 1) == 1) {
                res = (res * x) % MOD;
            }
            x = (x * x) % MOD;
            n >>= 1;
        }
        return res;
    }

    static {
        fact[0] = 1;
        for (int i = 1; i < MX; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
        }
        invFact[MX - 1] = qpow(fact[MX - 1], MOD - 2);
        for (int i = MX - 1; i > 0; i--) {
            invFact[i - 1] = (invFact[i] * i) % MOD;
        }
    }

    long comb(int n, int m) {
        return (((fact[n] * invFact[m]) % MOD) * invFact[n - m]) % MOD;
    }

    public int countGoodArrays(int n, int m, int k) {
        return (int) ((((comb(n - 1, k) * m) % MOD) * qpow(m - 1, n - k - 1)) %
            MOD);
    }
}
```

### 💡 Approach 2: Explained In detail, How we reached formula || example, dry run, easy & clean code — [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2.java`](./Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2.java)

#### 📝 Explanation

**Video Explanation**

> Use English Subtitle if necessary 😁🤜🏻🤛🏻

**Lecture Notes and Thinking Analogy**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

**Basic Idea** and Understanding about the Question
<details>
<summary>Click to View</summary>

As they mentioned answer can be very large, it means even if you are thinking of $$recursion$$ just please drop it !!
If You go with recursion you simply try to find/create all the array combination possible but there can be a lot-lot... combination will be computed, beyond lc server limit XD.

It simply means we have to go and compute such array using math only

</details>

>

**Observation - 01** : What are the possible way to choose the elements ?
<details>
<summary>Click to View</summary>

</details>

>

**Is Formula derived from observation - 01 is sufficient ?**
<details>
<summary>Click to View</summary>

</details>

>

**Observation - 02** : Moving the windows or breaking into multiple parts
<details>
<summary>Click to View</summary>

</details>

>

**Commonly Used Algorithms** [ the one's we used ]

> Note : You don't need to remember this algorithms, you can copy paste them.
But you need to have an idea why & when this algorithms used.

<details>
<summary>1. Binary Exponention - for power calculation (click to view) </summary>

</details>

<details>
<summary>2. nCr - Combinatorics Calculation (click to view)</summary>

</details>

>

What we are overally doing ? $$(optional)$$
<details>
<summary> Click to View </summary>

**🧠 Combinatorics Insight for the Problem**

We are given:
- `n`: length of the array
- `m`: number of unique elements we can use
- `k`: number of adjacent equal pairs we want

We are to compute the number of arrays of length `n` with exactly `k` adjacent equal pairs.

**1. **Visualizing the Array as Runs**

A **run** is a subarray of consecutive equal elements. For example:

Let `r` be the number of such runs.

- In an array of length `n`, there are `n - 1` adjacent pairs.
- Each time the element **changes**, it breaks a run. So there are `r - 1` such changes.
- Therefore, the number of **equal adjacent pairs** is:

But the question wants exactly `k` equal adjacent pairs:

**2. **Counting the Number of Ways to Split into `r` Runs**

We need to split the array of length `n` into `r = n - k` **runs**.

We can place `r - 1` dividers (bars) in the `n - 1` gaps between elements.
Each way of placing bars defines a run.

**3. **Assigning Values to Each Run**

- The **first run** can be any of `m` elements.
- Every subsequent run must be **different** from the previous one (to avoid merging runs).
- For each of the `r - 1` runs after the first, we can choose from `m - 1` elements.

**✅ Final Formula**

This gives us the number of arrays of length `n`, using `m` values, with exactly `k` equal adjacent pairs.

---

**🛠️ Implementation Notes**

Use standard combinatorial methods to compute:
- `nCr(n-1, k)` modulo MOD
- `mod_pow(m - 1, n - k - 1)` for exponentiation

Be sure to precompute factorials and inverse factorials if needed to compute combinations efficiently under a modulo.
</details>

**Complexity**

- Time complexity: `O(log(n)) + O(k * log MOD) ≈ O(k * log MOD)`
- Space complexity: `O( 1 )`

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-arrays-with-k-matching-adjacent-elements/solutions/6852803/)_

```java
import java.util.*;

public class Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2 {
    static final int MOD = 1_000_000_007;

    long modInverse(long a, long mod) {
        long res = 1;
        long power = mod - 2;

        while (power > 0) {
            if ((power & 1) == 1)
                res = res * a % mod;
            a = a * a % mod;
            power >>= 1;
        }

        return res;
    }

    int nCr(int n, int r) {
        if (r > n) return 0;
        if (r == 0 || r == n) return 1;

        long res = 1;

        for (int i = 1; i <= r; i++) {
            res = res * (n - r + i) % MOD;
            res = res * modInverse(i, MOD) % MOD;
        }

        return (int)res;
    }

    long binExpo(long a, long b) {
        long result = 1;
        while (b > 0) {
            if ((b & 1) == 1)
                result = result * a % MOD;
            a = a * a % MOD;
            b >>= 1;
        }
        return result;
    }

    public int countGoodArrays(int n, int m, int k) {
        long formula = m * binExpo(m - 1, n - (k + 1)) % MOD;
        long updatedFormula = formula * nCr(n - 1, k) % MOD;
        return (int)updatedFormula;
    }
}
```

### 💡 Approach 3: Beats💯% | JAVA🚀 | With Explanation✨| Combinatorics and Modular Arithmetic💭 — [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3.java`](./Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3.java)

#### 📝 Explanation

**Intuition**

- The problem is to count the number of arrays of length `n` formed using integers from `1` to `m`, where exactly `k` elements differ from their previous element.
- The key insight is to treat this as a combinatorial problem involving choices for the first element, positions of changes, and valid values for those changes.

**Approach**

1. **First element** can be any of the `m` values.
2. Among the remaining `n - 1` positions, exactly `k` of them should be different from their previous value.
3. This means `n - 1 - k` positions must have the same value as the previous one.
4. We:
   - Choose `(n - 1 - k)` positions to keep the same using combinations: `C(n - 1, n - 1 - k)`
   - For the first element: `m` choices
   - For every change (k positions), we can use `m - 1` options (excluding the previous value), resulting in `(m - 1)^(k)` combinations
5. Final formula:

- $$\boxed{
{}^{n - 1}C_{k} \cdot m \cdot (m - 1)^{n - k - 1}}
$$

- $$ \boxed{m \cdot (m - 1)^{n - k - 1} \cdot \frac{(n - 1)!}{k! \cdot ((n - 1) - k)!}}$$

- $$
\boxed{
m \cdot (m - 1)^{n - k - 1}\cdot C(n - 1, k) = m \cdot (m - 1)^{n - k - 1} \cdot \frac{(n - 1)!}{k! \cdot ((n - 1) - k)!}
}
$$

**Complexity**

- **Time complexity**:  $$O(\log n + k)$$
  - `O(log n)` for modular exponentiation and inverse
  - `O(k)` for factorial computation with memoization (amortized)

- **Space complexity**:  $$O(n)$$
  - for storing factorials up to `n` in the `f[]` array

**Brute Force**

_Explanation source: [original post](https://leetcode.com/problems/count-the-number-of-arrays-with-k-matching-adjacent-elements/solutions/6852129/)_

```java
import java.util.*;

public class Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3 {
    // Modulo for all calculations
    int mod = 1_000_000_007;

    // Arrays to store factorials and modular inverses
    static long[] revs = new long[100001]; // Not used in this version
    static int[] f = new int[100001];      // Factorials

    // Main function to count good arrays
    public int countGoodArrays(int n, int m, int k) {
        // Base case: factorial[0] = 1
        if (f[0] == 0)
            f[0] = 1;

        // Formula:
        // m               --> choose value for the first element
        // pow(m-1, n-1-k) --> number of ways to keep same value (for n-1-k positions)
        // C(n-1, n-1-k)   --> choose positions to remain the same among (n-1)
        long res = m * pow(m - 1, n - 1 - k) % mod * C(n - 1, n - 1 - k) % mod;
        
        return (int) res;
    }

    // Fast exponentiation: computes (a^b) % mod
    public long pow(int a, int b) {
        long res = 1;
        long base = a;
        while (b > 0) {
            if ((b & 1) == 1)
                res = res * base % mod;
            base = base * base % mod;
            b /= 2;
        }
        return res;
    }

    // Computes nCr % mod using factorial and modular inverse
    public long C(int a, int b) {
        return (long) getF(a) * rev(getF(a - b)) % mod * rev(getF(b)) % mod;
    }

    // Computes factorial with memoization: f[a] = a!
    public long getF(int a) {
        if (f[a] != 0)
            return f[a];
        return f[a] = (int) (getF(a - 1) * a % mod);
    }

    // Modular inverse using Fermat's Little Theorem: a^(-1) ≡ a^(mod - 2)
    public long rev(long a) {
        if (a == 1)
            return a;
        return mod - mod / a * rev(mod % a) % mod;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3405_count_the_number_of_arrays_with_k_matching_adjacent_elements/java/Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1Test.java)
- [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3405_count_the_number_of_arrays_with_k_matching_adjacent_elements/java/Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach2Test.java)
- [`Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3405_count_the_number_of_arrays_with_k_matching_adjacent_elements/java/Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
