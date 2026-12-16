<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2947 — Count Beautiful Substrings I

### *Bit Manipulation & Math · Hash Table, Math, String, Enumeration, Number Theory, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2947** | 🟡 Medium | Hash Table, Math, String, Enumeration, Number Theory, Prefix Sum | [`Solution2947_CountBeautifulSubstringsI.java`](./Solution2947_CountBeautifulSubstringsI.java) | [Open Problem](https://leetcode.com/problems/count-beautiful-substrings-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and a positive integer `k`.

Let `vowels` and `consonants` be the number of vowels and consonants in a string.

A string is **beautiful** if:

  * `vowels == consonants`.
  * `(vowels * consonants) % k == 0`, in other terms the multiplication of `vowels` and `consonants` is divisible by `k`.



Return _the number of**non-empty beautiful substrings** in the given string_ `s`.

A **substring** is a contiguous sequence of characters in a string.

**Vowel letters** in English are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`.

**Consonant letters** in English are every letter except vowels.

**Example 1:**
    
    
    **Input:** s = "baeyh", k = 2
    **Output:** 2
    **Explanation:** There are 2 beautiful substrings in the given string.
    - Substring "b _aeyh_ ", vowels = 2 (["a",e"]), consonants = 2 (["y","h"]).
    You can see that string "aeyh" is beautiful as vowels == consonants and vowels * consonants % k == 0.
    - Substring "_baey_ h", vowels = 2 (["a",e"]), consonants = 2 (["b","y"]). 
    You can see that string "baey" is beautiful as vowels == consonants and vowels * consonants % k == 0.
    It can be shown that there are only 2 beautiful substrings in the given string.
    

**Example 2:**
    
    
    **Input:** s = "abba", k = 1
    **Output:** 3
    **Explanation:** There are 3 beautiful substrings in the given string.
    - Substring "_ab_ ba", vowels = 1 (["a"]), consonants = 1 (["b"]). 
    - Substring "ab _ba_ ", vowels = 1 (["a"]), consonants = 1 (["b"]).
    - Substring "_abba_ ", vowels = 2 (["a","a"]), consonants = 2 (["b","b"]).
    It can be shown that there are only 3 beautiful substrings in the given string.
    

**Example 3:**
    
    
    **Input:** s = "bcdf", k = 1
    **Output:** 0
    **Explanation:** There are no beautiful substrings in the given string.
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `1 <= k <= 1000`
  * `s` consists of only English lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Balanced Counts with Divisibility Constraint — [`Solution2947_CountBeautifulSubstringsI.java`](./Solution2947_CountBeautifulSubstringsI.java)

#### 📝 Explanation

**Beautiful Substrings**

**Intuition**

A substring is considered "beautiful" if it satisfies two conditions:

1. The number of vowels equals the number of consonants.
2. The product of vowels and consonants is divisible by `k`.

Key observations:

* If `vowels == consonants = x`, then:

* Therefore, the condition simplifies to:

So instead of tracking two independent values, we only need to:

* Ensure equal counts
* Check divisibility of `x²`

---

**Approach**

1. Iterate over all possible starting indices `i`.

2. For each starting index, expand the substring ending at `j`:

   * Maintain two counters:

     * `v` → number of vowels
     * `c` → number of consonants

3. For every extension:

   * Update counts based on the current character.
   * If `v == c`, check:

   * If true, increment the answer.

4. Return the total count.

---

**Complexity**

* **Time Complexity:** `O(n²)`

  * All substrings are explored

* **Space Complexity:** `O(1)`

  * Only a few counters are used

---

**Key Insights**

* Equal vowels and consonants reduce the condition to a single variable (`x² % k == 0`).
* Brute-force substring exploration is acceptable due to constraints (`n ≤ 1000`).
* Early condition checks allow pruning unnecessary computation.

---

**Summary**

The problem combines substring enumeration with simple counting logic. By recognizing that equal counts simplify the condition, we can efficiently validate substrings using a straightforward nested loop approach.

---

**Catchy Title Suggestion**

Balanced Strings Under Constraints: Counting Beautiful Substrings Efficiently

_Explanation source: [original post](https://leetcode.com/problems/count-beautiful-substrings-i/solutions/8129586/)_

```java
import java.util.*;

public class Solution2947_CountBeautifulSubstringsI {
    public int beautifulSubstrings(String s, int k) {
        int ans = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int v = 0, c = 0;

            for (int j = i; j < n; j++) {
                char ch = s.charAt(j);

                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    v++;
                } else {
                    c++;
                }

                if (v == c && (v * c) % k == 0) {
                    ans++;
                }
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2947_CountBeautifulSubstringsITest.java`](../../../../../../test/java/leetcode/math_bits/lc_2947_count_beautiful_substrings_i/java/Solution2947_CountBeautifulSubstringsITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
