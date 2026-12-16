<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1734 — Decode XORed Permutation

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1734** | 🟡 Medium | Array, Bit Manipulation | [`Solution1734_DecodeXoredPermutation_Approach1.java`](./Solution1734_DecodeXoredPermutation_Approach1.java) · [`Solution1734_DecodeXoredPermutation_Approach2.java`](./Solution1734_DecodeXoredPermutation_Approach2.java) | [Open Problem](https://leetcode.com/problems/decode-xored-permutation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an integer array `perm` that is a permutation of the first `n` positive integers, where `n` is always **odd**.

It was encoded into another integer array `encoded` of length `n - 1`, such that `encoded[i] = perm[i] XOR perm[i + 1]`. For example, if `perm = [1,3,2]`, then `encoded = [2,1]`.

Given the `encoded` array, return _the original array_ `perm`. It is guaranteed that the answer exists and is unique.

**Example 1:**
    
    
    **Input:** encoded = [3,1]
    **Output:** [1,2,3]
    **Explanation:** If perm = [1,2,3], then encoded = [1 XOR 2,2 XOR 3] = [3,1]
    

**Example 2:**
    
    
    **Input:** encoded = [6,5,4,6]
    **Output:** [2,4,1,5,3]
    

**Constraints:**

  * `3 <= n < 10^5`
  * `n` is odd.
  * `encoded.length == n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: 🍒 Psst, Senpai... XOR Knows the First Number! (๑>◡<๑)  — [`Solution1734_DecodeXoredPermutation_Approach1.java`](./Solution1734_DecodeXoredPermutation_Approach1.java)

#### 📝 Explanation

Umm... so our permutation is hidden inside a few XOR clues, but there's a neat little way to bring it back! (๑˃ᴗ˂)ﻭ

We know `encoded[i] = perm[i] ^ perm[i + 1]`, and `perm` contains every number from `1` to `n`, where `n` is odd. We only need to recover the **first element**; after that, the rest is easy.

**🍄 Key Observation**

- `full` = XOR of all integers from `1` to `n`.
- `tail` = XOR of `encoded[1]`, `encoded[3]`, `encoded[5]`, ...

The odd-indexed entries are disjoint pairs: `(perm[1] ^ perm[2])`, `(perm[3] ^ perm[4])`, and so on. Together, they contain every element **except `perm[0]`**.

Because equal numbers cancel under XOR (`x ^ x = 0`):

`perm[0] = full ^ tail`

That's our missing first number! Then reconstruct the rest using `perm[i + 1] = perm[i] ^ encoded[i]`.

**🏯 Approach**

1. Compute the original length `n = encoded.length + 1`.
2. Calculate `full` from `1..n` and `tail` from odd indices of `encoded`.
3. Set `perm[0] = full ^ tail`.
4. Decode each following element from the previous one. And we're done~!

**Example:** `encoded = [3, 1]`

`full = 1 ^ 2 ^ 3 = 0`, `tail = 1`, so `perm[0] = 1`. Continuing gives **`[1, 2, 3]`**.

**🍎 Complexity**

- **Time:** `O(n)` — a constant number of linear passes.
- **Space:** `O(n)` for the returned permutation, or `O(1)` auxiliary space.

**🍒 Code**

_Explanation source: [original post](https://leetcode.com/problems/decode-xored-permutation/solutions/8606584/)_

```java
import java.util.*;

public class Solution1734_DecodeXoredPermutation_Approach1 {
  public int[] decode(int[] encoded) {
    int n = encoded.length + 1;
    int full = 0, tail = 0;

    for (int i = 1; i <= n; i++) full ^= i;
    for (int i = 1; i < n - 1; i += 2) tail ^= encoded[i];

    int[] perm = new int[n];
    perm[0] = full ^ tail;

    for (int i = 0; i < n - 1; i++) {
      perm[i + 1] = perm[i] ^ encoded[i];
    }

    return perm;
  }
}
```

### 💡 Approach 2: Beats 100% !!! — [`Solution1734_DecodeXoredPermutation_Approach2.java`](./Solution1734_DecodeXoredPermutation_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
for example encoded = [6,5,4,6]
answer = [2,4,1,5,3]
therefore (2^4) ^ (4^1) ^(1^5) ^(5^3) = xr1 (lets say)
If you carefully observe then it is the xor of first and last element of original array only,
If you xor from 1 to 5 then it will be 1^2^3^4^5
now if you select alternate elements from "encoded" array, say from last, then
6^5 = (5^3) ^ (4^1) then upon careful observation you will figure out
upon that (1^2^3^4^5) ^ (5^3^4^1) = 2 is nothing but first element of our "perm" array
we are selecting alternate elements because in this way we will be selecting DISTINCT elements that we lie from index 1 to n-2 of "perm" array and the last element of the "perm" array.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/decode-xored-permutation/solutions/7007114/)_

```java
import java.util.*;

public class Solution1734_DecodeXoredPermutation_Approach2 {
    public int[] decode(int[] encoded) {
        int n = encoded.length;
        int ans[] = new int[n+1];
        int xr1 = 0, xr2 = 0;
        for(int i=1;i<=(n+1);i++) xr1 ^= i;
        for(int i=n-1;i>=0;i = i -2) xr2 ^= encoded[i];
        int first = xr1 ^ xr2;
        ans[0] = first;
        for(int i=0;i<n;i++){
            ans[i+1] = ans[i]^encoded[i];
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1734_DecodeXoredPermutation_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1734_decode_xored_permutation/java/Solution1734_DecodeXoredPermutation_Approach1Test.java)
- [`Solution1734_DecodeXoredPermutation_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1734_decode_xored_permutation/java/Solution1734_DecodeXoredPermutation_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
