<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #14 — Longest Common Prefix

### *Trees & Tries · Array, String, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#14** | 🟢 Easy | Array, String, Trie | [`Solution0014_LongestCommonPrefix_Approach1.java`](./Solution0014_LongestCommonPrefix_Approach1.java) · [`Solution0014_LongestCommonPrefix_Approach2.java`](./Solution0014_LongestCommonPrefix_Approach2.java) · [`Solution0014_LongestCommonPrefix_Approach3.java`](./Solution0014_LongestCommonPrefix_Approach3.java) | [Open Problem](https://leetcode.com/problems/longest-common-prefix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string `""`.

**Example 1:**
    
    
    **Input:** strs = ["flower","flow","flight"]
    **Output:** "fl"
    

**Example 2:**
    
    
    **Input:** strs = ["dog","racecar","car"]
    **Output:** ""
    **Explanation:** There is no common prefix among the input strings.
    

**Constraints:**

  * `1 <= strs.length <= 200`
  * `0 <= strs[i].length <= 200`
  * `strs[i]` consists of only lowercase English letters if it is non-empty.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0014_LongestCommonPrefix_Approach1.java`](./Solution0014_LongestCommonPrefix_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please UPVOTE\uD83D\uDE0A**

This code implements the longestCommonPrefix function that takes a list of strings v as input and returns the longest common prefix of all the strings. Here is an explanation of how the code works:

1. Initialize an empty string ans to store the common prefix.
2. Sort the input list v lexicographically. This step is necessary because the common prefix should be common to all the strings, so we need to find the common prefix of the first and last string in the sorted list.
3. Iterate through the characters of the first and last string in the sorted list, stopping at the length of the shorter string.
4. If the current character of the first string is not equal to the current character of the last string, return the common prefix found so far.
5. Otherwise, append the current character to the ans string.
6. Return the ans string containing the longest common prefix.

Note that the code assumes that the input list v is non-empty, and that all the strings in v have at least one character. If either of these assumptions is not true, the code may fail.
**Python3**

**C++**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/longest-common-prefix/solutions/3273176/)_

```java
import java.util.*;

public class Solution0014_LongestCommonPrefix_Approach1 {
    public String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) return "";
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) while (
            strs[i].indexOf(prefix) != 0
        ) {
            prefix = prefix.substring(0, prefix.length() - 1);
            if (prefix.isEmpty()) return "";
        }
        return prefix;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0014_LongestCommonPrefix_Approach2.java`](./Solution0014_LongestCommonPrefix_Approach2.java)

```java
import java.util.*;

public class Solution0014_LongestCommonPrefix_Approach2 {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (
                    i == strs[j].length() || strs[j].charAt(i) != c
                ) return strs[0].substring(0, i);
            }
        }
        return strs[0];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0014_LongestCommonPrefix_Approach3.java`](./Solution0014_LongestCommonPrefix_Approach3.java)

```java
import java.util.*;

public class Solution0014_LongestCommonPrefix_Approach3 {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        return longestCommonPrefix(strs, 0, strs.length - 1);
    }

    private String longestCommonPrefix(String[] strs, int l, int r) {
        if (l == r) {
            return strs[l];
        } else {
            int mid = (l + r) / 2;
            String lcpLeft = longestCommonPrefix(strs, l, mid);
            String lcpRight = longestCommonPrefix(strs, mid + 1, r);
            return commonPrefix(lcpLeft, lcpRight);
        }
    }

    private String commonPrefix(String left, String right) {
        int min = Math.min(left.length(), right.length());
        for (int i = 0; i < min; i++) {
            if (left.charAt(i) != right.charAt(i)) return left.substring(0, i);
        }
        return left.substring(0, min);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0014_LongestCommonPrefix_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_0014_longest_common_prefix/java/Solution0014_LongestCommonPrefix_Approach1Test.java)
- [`Solution0014_LongestCommonPrefix_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_0014_longest_common_prefix/java/Solution0014_LongestCommonPrefix_Approach2Test.java)
- [`Solution0014_LongestCommonPrefix_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_0014_longest_common_prefix/java/Solution0014_LongestCommonPrefix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
