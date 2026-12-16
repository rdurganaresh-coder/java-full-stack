<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3303 — Find the Occurrence of First Almost Equal Substring

### *Strings · String, String Matching, Knuth–Morris–Pratt Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3303** | 🔴 Hard | String, String Matching, Knuth–Morris–Pratt Algorithm | [`Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring.java`](./Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring.java) | [Open Problem](https://leetcode.com/problems/find-the-occurrence-of-first-almost-equal-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s` and `pattern`.

A string `x` is called **almost equal** to `y` if you can change **at most** one character in `x` to make it _identical_ to `y`.

Return the **smallest** _starting index_ of a substring in `s` that is **almost equal** to `pattern`. If no such index exists, return `-1`.

A **substring** is a contiguous **non-empty** sequence of characters within a string. 

**Example 1:**

**Input:** s = "abcdefg", pattern = "bcdffg"

**Output:** 1

**Explanation:**

The substring `s[1..6] == "bcdefg"` can be converted to `"bcdffg"` by changing `s[4]` to `"f"`.

**Example 2:**

**Input:** s = "ababbababa", pattern = "bacaba"

**Output:** 4

**Explanation:**

The substring `s[4..9] == "bababa"` can be converted to `"bacaba"` by changing `s[6]` to `"c"`.

**Example 3:**

**Input:** s = "abcd", pattern = "dba"

**Output:** -1

**Example 4:**

**Input:** s = "dde", pattern = "d"

**Output:** 0

**Constraints:**

  * `1 <= pattern.length < s.length <= 10^5`
  * `s` and `pattern` consist only of lowercase English letters.



**Follow-up:** Could you solve the problem if **at most** `k` **consecutive** characters can be changed?

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 [C++/Python/Java] Clean O(N + M) Bidirectional Z-Algorithm | 100% Deterministic ⚡ — [`Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring.java`](./Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring.java)

#### 📝 Explanation

**💡 Intuition**

An "almost equal substring" differs from `pattern` by **at most 1 character**.
For any substring `s[i .. i + m - 1]`:
- Let $L$ be the Longest Common Prefix (LCP) of `pattern` and `s[i .. n - 1]`.
- Let $R$ be the Longest Common Suffix (LCS) of `pattern` and `s[i .. i + m - 1]`.
If there is at most 1 mismatch, the matching prefix from the left and matching suffix from the right must meet or overlap, which translates to:
$$\mathbf{L + R \ge m - 1}$$
Instead of error-prone rolling hashes that risk modulo collisions, the **Z-algorithm** computes $L$ and $R$ for all positions in strictly deterministic $\mathcal{O}(N + M)$ time!

**🛠️ Approach**

1. ⏩ **Forward Z-Algorithm**: Construct `pattern + "#" + s`. The Z-array gives $L = z_1[m + 1 + i]$ for each index $i$ in $s$.
2. ⏪ **Backward Z-Algorithm**: Reverse both strings and construct `rev(pattern) + "#" + rev(s)`. The Z-array gives $R = z_2[m + 1 + (n - m - i)]$.
3. 🎯 **Find First Match**: Iterate $i$ from $0$ to $n - m$. The very first index satisfying $L + R \ge m - 1$ is returned. If no such index exists, return $-1$.

**📊 Complexity Analysis**

- ⏱️ **Time Complexity**: $\mathcal{O}(N + M)$ — Computing the two Z-arrays runs in linear time. Checking each index $i$ takes $\mathcal{O}(1)$.
- 💾 **Space Complexity**: $\mathcal{O}(N + M)$ — Space for concatenated strings and Z-arrays.

**⚖️ Comparison of Approaches**

| Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- |
| Brute Force Window | $\mathcal{O}(N \times M)$ | $\mathcal{O}(1)$ | ❌ TLE ($9 \cdot 10^{10}$ ops) |
| Rolling Hash + Binary Search | $\mathcal{O}(N \log M)$ | $\mathcal{O}(N)$ | ⚠️ Hash collision risk |
| **Bidirectional Z-Algorithm** | $\mathcal{O}(N + M)$ | $\mathcal{O}(N + M)$ | **✅ Accepted (Optimal & 100% Deterministic)** |

**💻 Code**

**C++ (with fast I/O speed hack)**

**Python 3**

**Java**

**🛡️ Edge Cases & Pitfalls**

- ⚠️ **Exact Match**: When $L = m$, $L + R = m + R \ge m - 1$, which handles 0-mismatch matches correctly.
- ⚠️ **Mismatches at Boundaries**: When the single mismatch is at index 0 ($L = 0, R = m - 1$) or at the end ($L = m - 1, R = 0$), $L + R = m - 1$ holds seamlessly.

**🌟 Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/find-the-occurrence-of-first-almost-equal-substring/solutions/8516922/)_

```java
import java.util.*;

public class Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstring {
    private int[] computeZ(String s) {
        int n = s.length(), l = 0, r = 0;
        int[] z = new int[n];
        for (int i = 1; i < n; i++) {
            if (i <= r) z[i] = Math.min(r - i + 1, z[i - l]);
            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) z[i]++;
            if (i + z[i] - 1 > r) { l = i; r = i + z[i] - 1; }
        }
        return z;
    }

    public int minStartingIndex(String s, String pattern) {
        int n = s.length(), m = pattern.length();
        if (m > n) return -1;

        int[] z1 = computeZ(pattern + "#" + s);
        int[] z2 = computeZ(new StringBuilder(pattern).reverse().toString() + "#" + new StringBuilder(s).reverse().toString());

        for (int i = 0; i <= n - m; i++) {
            int lcp = Math.min(z1[m + 1 + i], m);
            int lcs = Math.min(z2[m + 1 + (n - m - i)], m);
            if (lcp + lcs >= m - 1) return i;
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstringTest.java`](../../../../../../test/java/leetcode/strings/lc_3303_find_the_occurrence_of_first_almost_equal_substring/java/Solution3303_FindTheOccurrenceOfFirstAlmostEqualSubstringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
