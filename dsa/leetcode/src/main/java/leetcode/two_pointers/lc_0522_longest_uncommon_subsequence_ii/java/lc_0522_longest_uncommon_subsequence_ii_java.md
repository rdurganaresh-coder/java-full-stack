<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #522 — Longest Uncommon Subsequence II

### *Sliding Window & Two Pointers · Array, Hash Table, Two Pointers, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#522** | 🟡 Medium | Array, Hash Table, Two Pointers, String, Sorting | [`Solution0522_LongestUncommonSubsequenceIi_Approach1.java`](./Solution0522_LongestUncommonSubsequenceIi_Approach1.java) · [`Solution0522_LongestUncommonSubsequenceIi_Approach2.java`](./Solution0522_LongestUncommonSubsequenceIi_Approach2.java) | [Open Problem](https://leetcode.com/problems/longest-uncommon-subsequence-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of strings `strs`, return _the length of the**longest uncommon subsequence** between them_. If the longest uncommon subsequence does not exist, return `-1`.

An **uncommon subsequence** between an array of strings is a string that is a **subsequence of one string but not the others**.

A **subsequence** of a string `s` is a string that can be obtained after deleting any number of characters from `s`.

  * For example, `"abc"` is a subsequence of `"aebdc"` because you can delete the underlined characters in `"a _e_ b _d_ c"` to get `"abc"`. Other subsequences of `"aebdc"` include `"aebdc"`, `"aeb"`, and `""` (empty string).



**Example 1:**
    
    
    **Input:** strs = ["aba","cdc","eae"]
    **Output:** 3
    

**Example 2:**
    
    
    **Input:** strs = ["aaa","aaa","aa"]
    **Output:** -1
    

**Constraints:**

  * `2 <= strs.length <= 50`
  * `1 <= strs[i].length <= 10`
  * `strs[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% BEATS | JAVA | SORTING  GREEDT — [`Solution0522_LongestUncommonSubsequenceIi_Approach1.java`](./Solution0522_LongestUncommonSubsequenceIi_Approach1.java)

#### 📝 Explanation

**Approach to Solve**
Sort strings by length in descending order (longer strings checked first).
Check if each string is unique (not a subsequence of any other string).
The first unique string found has the maximum length.
**Algorithm Used**
Sorting for efficiency.
Greedy to find the longest unique subsequence.

_Explanation source: [original post](https://leetcode.com/problems/longest-uncommon-subsequence-ii/solutions/6442945/)_

```java
import java.util.*;

public class Solution0522_LongestUncommonSubsequenceIi_Approach1 {
    public int findLUSlength(String[] strs) {
        Arrays.sort(strs, (a, b) -> b.length() - a.length()); // Sort by length descending
        
        for (int i = 0; i < strs.length; i++) {
            boolean isUncommon = true;
            
            for (int j = 0; j < strs.length; j++) {
                if (i != j && isSubsequence(strs[i], strs[j])) {
                    isUncommon = false;
                    break;
                }
            }

            if (isUncommon) {
                return strs[i].length(); // First longest uncommon string
            }
        }

        return -1;
    }

    private static boolean isSubsequence(String a, String b) {
        int i = 0, j = 0;
        while (i < a.length() && j < b.length()) {
            if (a.charAt(i) == b.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == a.length();
    }
}
```

### 💡 Approach 2: 522. Longest Uncommon Subsequence II — [`Solution0522_LongestUncommonSubsequenceIi_Approach2.java`](./Solution0522_LongestUncommonSubsequenceIi_Approach2.java)

#### 📝 Explanation

**Intuition**

My initial thought is that for every string, I can check whether it is a subsequence of any other string.

If a string is a subsequence of another string, then it cannot be an uncommon subsequence because it also appears as a subsequence in another string.

However, if a string is **not a subsequence of any other string**, then the string itself is an uncommon subsequence.

Therefore, I can check every string as a candidate and keep the maximum length among all valid candidates.

To check whether one string is a subsequence of another, I use **two pointers**.

For example:

I try to find `a`, then `b`, then `c` in `b` while maintaining their order.

If all characters of `a` are found, then `a` is a subsequence of `b`.

**Approach**

For every `strs[i]`:

1. Assume `strs[i]` is uncommon.
2. Compare it with every other string `strs[j]`.
3. Skip when `i == j`.
4. Check whether `strs[i]` is a subsequence of `strs[j]`.
5. If it is a subsequence of even one other string, mark it as not uncommon.
6. If it is not a subsequence of any other string, update the answer with its length.
7. Return the maximum length found.

**Checking subsequence**

Use two pointers:

If:

we found the required character, so move `i`.

Regardless of whether they match, move `j` because we continue searching through `b`.

At the end:

means every character of `a` was found in `b` in the correct order.

**Complexity**

Let:

* `N` = number of strings
* `L` = maximum length of a string

We compare every pair of strings, giving `O(N²)` comparisons.

Each subsequence check takes `O(L)` time.

Therefore:

* **Time complexity:** `O(N² × L)`
* **Space complexity:** `O(1)` auxiliary space.

The `String[]` input and strings themselves are not counted as extra space.

**The key DSA pattern**

The most important part to remember is this:

And the reusable **subsequence template** is:

This two-pointer pattern is worth memorizing because it appears in many subsequence problems.

_Explanation source: [original post](https://leetcode.com/problems/longest-uncommon-subsequence-ii/solutions/8530605/)_

```java
import java.util.*;

public class Solution0522_LongestUncommonSubsequenceIi_Approach2 {

    public int findLUSlength(String[] strs) {

        int n = strs.length;
        int ans = -1;

        for (int i = 0; i < n; i++) {

            boolean uncommon = true;

            for (int j = 0; j < n; j++) {

                if (i == j) {
                    continue;
                }

                if (isSubSequence(strs[i], strs[j])) {
                    uncommon = false;
                    break;
                }
            }

            if (uncommon) {
                ans = Math.max(ans, strs[i].length());
            }
        }

        return ans;
    }

    private boolean isSubSequence(String a, String b) {

        int i = 0;
        int j = 0;

        while (i < a.length() && j < b.length()) {

            if (a.charAt(i) == b.charAt(j)) {
                i++;
            }

            j++;
        }

        return i == a.length();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0522_LongestUncommonSubsequenceIi_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0522_longest_uncommon_subsequence_ii/java/Solution0522_LongestUncommonSubsequenceIi_Approach1Test.java)
- [`Solution0522_LongestUncommonSubsequenceIi_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0522_longest_uncommon_subsequence_ii/java/Solution0522_LongestUncommonSubsequenceIi_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
