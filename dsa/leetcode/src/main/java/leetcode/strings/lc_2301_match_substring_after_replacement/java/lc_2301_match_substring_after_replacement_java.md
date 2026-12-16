<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2301 — Match Substring After Replacement

### *Strings · Array, Hash Table, String, String Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2301** | 🔴 Hard | Array, Hash Table, String, String Matching | [`Solution2301_MatchSubstringAfterReplacement_Approach1.java`](./Solution2301_MatchSubstringAfterReplacement_Approach1.java) · [`Solution2301_MatchSubstringAfterReplacement_Approach2.java`](./Solution2301_MatchSubstringAfterReplacement_Approach2.java) · [`Solution2301_MatchSubstringAfterReplacement_Approach3.java`](./Solution2301_MatchSubstringAfterReplacement_Approach3.java) | [Open Problem](https://leetcode.com/problems/match-substring-after-replacement/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `s` and `sub`. You are also given a 2D character array `mappings` where `mappings[i] = [old_i, new_i]` indicates that you may perform the following operation **any** number of times:

  * **Replace** a character `old_i` of `sub` with `new_i`.



Each character in `sub` **cannot** be replaced more than once.

Return `true` _if it is possible to make_`sub` _a substring of_`s` _by replacing zero or more characters according to_`mappings`. Otherwise, return `false`.

A **substring** is a contiguous non-empty sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "fool3e7bar", sub = "leet", mappings = [["e","3"],["t","7"],["t","8"]]
    **Output:** true
    **Explanation:** Replace the first 'e' in sub with '3' and 't' in sub with '7'.
    Now sub = "l3e7" is a substring of s, so we return true.

**Example 2:**
    
    
    **Input:** s = "fooleetbar", sub = "f00l", mappings = [["o","0"]]
    **Output:** false
    **Explanation:** The string "f00l" is not a substring of s and no replacements can be made.
    Note that we cannot replace '0' with 'o'.
    

**Example 3:**
    
    
    **Input:** s = "Fool33tbaR", sub = "leetd", mappings = [["e","3"],["t","7"],["t","8"],["d","b"],["p","b"]]
    **Output:** true
    **Explanation:** Replace the first and second 'e' in sub with '3' and 'd' in sub with 'b'.
    Now sub = "l33tb" is a substring of s, so we return true.
    
    

**Constraints:**

  * `1 <= sub.length <= s.length <= 5000`
  * `0 <= mappings.length <= 1000`
  * `mappings[i].length == 2`
  * `old_i != new_i`
  * `s` and `sub` consist of uppercase and lowercase English letters and digits.
  * `old_i` and `new_i` are either uppercase or lowercase English letters or digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2301_MatchSubstringAfterReplacement_Approach1.java`](./Solution2301_MatchSubstringAfterReplacement_Approach1.java)

```java
import java.util.*;

public class Solution2301_MatchSubstringAfterReplacement_Approach1 {

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character, Set<Character>> mapping = new HashMap<>();
        for (char[] p : mappings) {
            mapping.computeIfAbsent(p[0], c -> new HashSet<>()).add(p[1]);
        }
        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if (
                    s.charAt(i + j) != sub.charAt(j) &&
                    (!mapping.containsKey(sub.charAt(j)) ||
                        !mapping.get(sub.charAt(j)).contains(s.charAt(i + j)))
                ) {
                    break;
                }
                if (j == m - 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2301_MatchSubstringAfterReplacement_Approach2.java`](./Solution2301_MatchSubstringAfterReplacement_Approach2.java)

```java
import java.util.*;

public class Solution2301_MatchSubstringAfterReplacement_Approach2 {

    private static int id(char c) {
        if ('0' <= c && c <= '9') {
            return c - '0';
        }
        if ('A' <= c && c <= 'Z') {
            return c - 'A' + 10;
        }
        return c - 'a' + 36;
    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        long[] allowed = new long[62];
        for (int i = 0; i < 62; i++) {
            allowed[i] = 1L << i;
        }
        for (char[] p : mappings) {
            allowed[id(p[0])] |= 1L << id(p[1]);
        }
        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if (
                    (allowed[id(sub.charAt(j))] &
                        (1L << id(s.charAt(i + j)))) ==
                    0
                ) {
                    break;
                }
                if (j == m - 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
```

### 💡 Approach 3: 🔑 One-Time Replacement: Slide to Match — [`Solution2301_MatchSubstringAfterReplacement_Approach3.java`](./Solution2301_MatchSubstringAfterReplacement_Approach3.java)

#### 📝 Explanation

**Replacement Map Insight**

Precompute `can_map[a][b]` for mapped and self pairs.

$$can_{sub[j]}[s[i+j]] = true$$

with $i$ start, $j$ offset.

> One mapped char shows the invariant: if the lookup is true, \`j\` advances.

> **Build Matrix, Scan Windows**
>
> Set `can_map[c][c]`, add mappings. For each `i`, count `j` while the pair is allowed; stop at mismatch.

**Every Position Edge** — Every matched position has a valid self or mapping edge.

**Trace `a3c`**

**Input:** `s="a3c", sub="aac", mappings=[["a","3"]]`

$i=0,j=0$: `a` self; $j=1$: `a`→`3`; $j=2$: `c` self; $j=3$.

**Output:** `true`

*Follow \`j\` while each pair is allowed; final \`j=3\` returns true.*

> **Cost at a glance:** time $O(n*m + k)$, space $O(1)$.

n=|s|, m=|sub|, k=mappings; matrix O(k), scans O(n*m). Fixed 128×128 matrix; no stack.

**Implementation**

**One Lookup**

Fixed-size map gives $O(1)$ lookup per window char.

_Explanation source: [original post](https://leetcode.com/problems/match-substring-after-replacement/solutions/8639605/)_

```java
import java.util.*;

public class Solution2301_MatchSubstringAfterReplacement_Approach3 {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canMap = new boolean[128][128];
        for (int c = 0; c < 128; ++c) {
            canMap[c][c] = true;
        }
        for (char[] m : mappings) {
            canMap[m[0]][m[1]] = true;
        }

        int n = s.length(), m = sub.length();
        for (int i = 0; i <= n - m; ++i) {
            int j = 0;
            while (j < m && canMap[sub.charAt(j)][s.charAt(i + j)]) {
                ++j;
            }
            if (j == m) return true;
        }
        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2301_MatchSubstringAfterReplacement_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2301_match_substring_after_replacement/java/Solution2301_MatchSubstringAfterReplacement_Approach1Test.java)
- [`Solution2301_MatchSubstringAfterReplacement_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2301_match_substring_after_replacement/java/Solution2301_MatchSubstringAfterReplacement_Approach2Test.java)
- [`Solution2301_MatchSubstringAfterReplacement_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2301_match_substring_after_replacement/java/Solution2301_MatchSubstringAfterReplacement_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
