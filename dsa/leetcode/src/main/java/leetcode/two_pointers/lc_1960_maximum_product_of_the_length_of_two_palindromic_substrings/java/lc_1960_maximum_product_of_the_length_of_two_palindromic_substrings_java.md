<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1960 — Maximum Product of the Length of Two Palindromic Substrings

### *Sliding Window & Two Pointers · Two Pointers, String, Rolling Hash, Hash Function, Manacher, Palindromic Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1960** | 🔴 Hard | Two Pointers, String, Rolling Hash, Hash Function, Manacher, Palindromic Tree | [`Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings.java`](./Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings.java) | [Open Problem](https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s` and are tasked with finding two **non-intersecting palindromic** substrings of **odd** length such that the product of their lengths is maximized.

More formally, you want to choose four integers `i`, `j`, `k`, `l` such that `0 <= i <= j < k <= l < s.length` and both the substrings `s[i...j]` and `s[k...l]` are palindromes and have odd lengths. `s[i...j]` denotes a substring from index `i` to index `j` **inclusive**.

Return _the**maximum** possible product of the lengths of the two non-intersecting palindromic substrings._

A **palindrome** is a string that is the same forward and backward. A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** s = "ababbb"
    **Output:** 9
    **Explanation:** Substrings "aba" and "bbb" are palindromes with odd length. product = 3 * 3 = 9.
    

**Example 2:**
    
    
    **Input:** s = "zaaaxbbby"
    **Output:** 9
    **Explanation:** Substrings "aaa" and "bbb" are palindromes with odd length. product = 3 * 3 = 9.
    

**Constraints:**

  * `2 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: O(n) New Algorihtm LHE — [`Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings.java`](./Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings.java)

#### 📝 Explanation

**[OC] O(n) Maximum Product of Two Non-Intersecting Palindromes | Powered by LHE**

**Intuition**

The core challenge is finding two non-intersecting odd-length palindromes that maximize their product. Traditional approaches like Manacher's are powerful but often complex to adapt for split-point optimization.

After intensive research and solving dozens of hashing problems on LeetCode and Codeforces, **I developed an original strategy called Linear Hash-Expansion (LHE)**. You can see my original documentation for this algorithm in my [Longest Palindromic Substring solution](https://leetcode.com/problems/longest-palindromic-substring/solutions/8131523/on-linear-hash-expansion-lhe-a-new-parad-iwzr/). By applying LHE here, we can solve this "Hard" problem in strictly linear time without the overhead of Manacher's.
Submission link : [Leetcode Submission](https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-substrings/submissions/1993676642/)

**Approach**

The solution uses **LHE (Linear Hash-Expansion)** to find the longest odd-length palindrome ending or starting at any given index in $O(1)$ per step.

1.  **Hashing Phase**: Precompute forward and backward rolling hashes. This allows us to verify if any substring is a palindrome in constant time.
2.  **Forward LHE**: We traverse the string from left to right to build a `left[i]` array. This stores the maximum length of an odd palindrome that exists within the prefix `s[0...i]`. We only check if the current `maxL` can expand to `maxL + 2` at each step.
3.  **Backward LHE**: We repeat the process from right to left to build `right[i]`, storing the maximum odd palindrome within the suffix `s[i...n-1]`.
4.  **Maximization**: We iterate through all possible split points $i$ and calculate the product of `left[i-1]` and `right[i]`. The maximum value found is our answer.

**Complexity**

- **Time complexity**: $O(n)$
Since hashing, both LHE passes, and the final maximization loop are all linear, the overall complexity is strictly $O(n)$.

- **Space complexity**: $O(n)$
We maintain arrays for prefix hashes, suffix hashes, powers, and the two DP arrays (`left` and `right`).

_Explanation source: [original post](https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-substrings/solutions/8131644/)_

```java
import java.util.*;

public class Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings {
    private static final long P = 131, MOD = 1_000_000_007L;

    public long maxProduct(String s) {
        int n = s.length();
        long[] pows = new long[n + 1], pref = new long[n + 1], suff = new long[n + 1];
        pows[0] = 1;
        
        // Step 1: Precompute powers and rolling hashes
        for (int i = 0; i < n; i++) {
            pows[i + 1] = (pows[i] * P) % MOD;
            pref[i + 1] = (pref[i] * P + s.charAt(i)) % MOD;
            suff[i + 1] = (suff[i] * P + s.charAt(n - 1 - i)) % MOD;
        }

        // Step 2: Forward LHE - Max odd palindrome ending at or before i
        int[] left = new int[n];
        for (int i = 0, maxL = 1; i < n; i++) {
            int len = maxL + 2, start = i - len + 1;
            if (start >= 0 && isPal(start, i, pref, suff, pows, n)) {
                maxL = len;
            }
            left[i] = maxL;
        }
        
        // Step 3: Backward LHE - Max odd palindrome starting at or after i
        int[] right = new int[n];
        for (int i = n - 1, maxR = 1; i >= 0; i--) {
            int len = maxR + 2, end = i + len - 1;
            if (end < n && isPal(i, end, pref, suff, pows, n)) {
                maxR = len;
            }
            right[i] = maxR;
        }
        
        // Step 4: Maximize product of two non-intersecting substrings
        long maxProd = 0;
        for (int i = 1; i < n; i++) {
            maxProd = Math.max(maxProd, (long) left[i - 1] * right[i]);
        }

        return maxProd;
    }
    
    // Constant time palindrome verification
    private boolean isPal(int L, int R, long[] pref, long[] suff, long[] pows, int n) {
        long h1 = (pref[R + 1] - pref[L] * pows[R - L + 1] % MOD + MOD) % MOD;
        int mirrorL = n - 1 - R, mirrorR = n - 1 - L;
        long h2 = (suff[mirrorR + 1] - suff[mirrorL] * pows[mirrorR - mirrorL + 1] % MOD + MOD) % MOD;
        
        return h1 == h2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstringsTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1960_maximum_product_of_the_length_of_two_palindromic_substrings/java/Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
