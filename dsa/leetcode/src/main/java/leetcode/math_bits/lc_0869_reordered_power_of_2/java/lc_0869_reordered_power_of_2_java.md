<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #869 — Reordered Power of 2

### *Bit Manipulation & Math · Hash Table, Math, Sorting, Counting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#869** | 🟡 Medium | Hash Table, Math, Sorting, Counting, Enumeration | [`Solution0869_ReorderedPowerOf2_Approach1.java`](./Solution0869_ReorderedPowerOf2_Approach1.java) · [`Solution0869_ReorderedPowerOf2_Approach2.java`](./Solution0869_ReorderedPowerOf2_Approach2.java) | [Open Problem](https://leetcode.com/problems/reordered-power-of-2/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n`. We reorder the digits in any order (including the original order) such that the leading digit is not zero.

Return `true` _if and only if we can do this so that the resulting number is a power of two_.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** true
    

**Example 2:**
    
    
    **Input:** n = 10
    **Output:** false
    

**Constraints:**

  * `1 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Clever trick || Digit Signature Matching || Prime Factorization Hashing — [`Solution0869_ReorderedPowerOf2_Approach1.java`](./Solution0869_ReorderedPowerOf2_Approach1.java)

#### 📝 Explanation

or simply:

---

The main idea here is pretty straightforward:
-  if we can rearrange digits of $n$ to get a power of $2$, then $n$ and that power of $2$ must have exactly the same digits (just in different order).

---
Instead of generating all possible permutations of $n$ (which would be expensive), we use a clever trick:

* Normalize by sorting the digits of each number into a string.
* If two numbers have the same digits, their sorted digit strings will be identical.

---
1. first, we convert $n$ into a sorted digit string. $(target~pattern)$
2. Go through all powers of $2$ and check if any of them have the same sorted digit pattern
3. Since $n ≤ 10^9$, we only need to check $2^0$ through $2^{30}$ (because $2^{30} > 10^9$)

---

Let's walk through some examples:
- $n = 46$: sorted digits = "46"
  - $2^6 = 64$: sorted digits = "46" → $\color{lightgreen}\text{Match! Return True}$

  ---

- $n = 522$: sorted digits = "225"
  - $2^5 = 32$: sorted digits = "23" → No match
  - $2^7 = 128:$ sorted digits = "128" → No match
  . . .
  - $2^9 = 512:$ sorted digits = "125" → No match
  . . .
  - $2^{12} = 4096:$ sorted digits = "0469" → No match
  - Keep checking...  → $\color{orange}\text{none match, so return False}$

  ---
- $n = 1$: sorted digits = "1"
  - $2^0 = 1$: sorted digits = "1" →  $\color{lightgreen}\text{Match! Return True}$

Essentially... we don't need to actually generate permutations, instead we just need to check if the "digit signature" matches any power of $2$.

---
$$\large\color{pink}\textbf{Prime Factorization Hashing}:$$

- This approach avoids $sorting$ altogether, and using only constant space.

- Similar to previous approach, we want to make a unique $signature$ for any integer’s digit composition.

- This time, we use a prime number mapping for digits $0–9$ to generate a unique multiplicative signature.

* then, we compare the digit signature of the input number with the signatures of all powers of two up to $2^{30}$ to check for digit reordering equivalence.

or simply:

---

$\color{lightgreen}\large\textbf{Complexity:}$
$$
\begin{aligned}
& &&\textbf{Sort and Match}&&& &\textbf{Precomputed}&&& &\textbf{PF Hashing}\\\\
&\textbf{Time}: && ~~O(\log n)&&& & O(1)&&& & O(1)
\end{aligned}
$$

_Explanation source: [original post](https://leetcode.com/problems/reordered-power-of-2/solutions/7062566/)_

```java
import java.util.*;

public class Solution0869_ReorderedPowerOf2_Approach1 {
    public boolean reorderedPowerOf2(int n) {
        String target = sortedString(n);
        for (int i = 0; i < 31; i++) {
            if (sortedString(1 << i).equals(target)) return true;
        }
        return false;
    }

    private String sortedString(int x) {
        char[] arr = String.valueOf(x).toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }
}
```

### 💡 Approach 2: Easy Beginner friendly C++ & Java code with comments | Beats 💯✅ 🔥🚀  — [`Solution0869_ReorderedPowerOf2_Approach2.java`](./Solution0869_ReorderedPowerOf2_Approach2.java)

#### 📝 Explanation

**Problem**

Given a positive integer `N`, determine if its digits can be reordered to form a power of two (i.e. `2^0, 2^1, 2^2, ...`). Return `true` if such a reorder exists, otherwise `false`.

---

**✅ Intuition**

- Two numbers are permutations of each other if and only if they have the **same frequency of each digit** (0–9).
- There are only a **small finite set** of powers of two that fit into 32-bit integers (`2^0` through `2^30`), so we can precompute/check those.
- For each power of two, compute the digit frequency and compare with the frequency of `N`. If any match, return `true`.

---

**🧭 Approach**

1. Build a digit frequency array `freq[10]` for the input `N`.
2. For every power of two `2^i` where `i = 0..30`:
   - Compute the digit frequency for `2^i`.
   - Compare the two frequency arrays; if identical, return `true`.
3. If no power of two matches, return `false`.

This approach avoids explicit permutation generation and relies on counting digits.

---

**⏱ Complexity**

- **Time complexity:** `O(D * 31)` = `O(D)` where `D` is the number of digits in `N` (since 31 is constant). In terms of `N`, `D = O(log₁₀N)`. So overall `O(log N)`.
- **Space complexity:** `O(1)` — digit frequency arrays are fixed size (10).

---

**C++ (with comments)**

_Explanation source: [original post](https://leetcode.com/problems/reordered-power-of-2/solutions/7062596/)_

```java
import java.util.*;

public class Solution0869_ReorderedPowerOf2_Approach2 {
    // Count digit frequencies of a non-negative integer n
    private int[] digitFreq(int n) {
        int[] freq = new int[10];
        while (n > 0) {
            freq[n % 10]++;
            n /= 10;
        }
        return freq;
    }

    // Compare two frequency arrays (length 10)
    private boolean equalFreq(int[] a, int[] b) {
        for (int i = 0; i < 10; i++) {
            if (a[i] != b[i])
                return false;
        }
        return true;
    }

    public boolean reorderedPowerOf2(int N) {
        int[] target = digitFreq(N);

        // Check all powers of two up to 2^30 (fits in 32-bit signed int ie till limit ie 10^9)
        for (int i = 0; i <= 30; i++) {
            int powerof2 = (int) Math.pow(2, i); // 2^i
            if (equalFreq(target, digitFreq(powerof2)))
                return true;
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0869_ReorderedPowerOf2_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0869_reordered_power_of_2/java/Solution0869_ReorderedPowerOf2_Approach1Test.java)
- [`Solution0869_ReorderedPowerOf2_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0869_reordered_power_of_2/java/Solution0869_ReorderedPowerOf2_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
