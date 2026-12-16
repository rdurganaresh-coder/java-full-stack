<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #214 — Shortest Palindrome

### *Strings · String, Rolling Hash, String Matching, Hash Function, Manacher, Z Algorithm, Knuth–Morris–Pratt Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#214** | 🔴 Hard | String, Rolling Hash, String Matching, Hash Function, Manacher, Z Algorithm, Knuth–Morris–Pratt Algorithm | [`Solution0214_ShortestPalindrome_Approach1.java`](./Solution0214_ShortestPalindrome_Approach1.java) · [`Solution0214_ShortestPalindrome_Approach2.java`](./Solution0214_ShortestPalindrome_Approach2.java) · [`Solution0214_ShortestPalindrome_Approach3.java`](./Solution0214_ShortestPalindrome_Approach3.java) | [Open Problem](https://leetcode.com/problems/shortest-palindrome/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`. You can convert `s` to a palindrome by adding characters in front of it.

Return _the shortest palindrome you can find by performing this transformation_.

**Example 1:**
    
    
    **Input:** s = "aacecaaa"
    **Output:** "aaacecaaa"
    

**Example 2:**
    
    
    **Input:** s = "abcd"
    **Output:** "dcbabcd"
    

**Constraints:**

  * `0 <= s.length <= 5 * 10^4`
  * `s` consists of lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0214_ShortestPalindrome_Approach1.java`](./Solution0214_ShortestPalindrome_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The idea is to use two anchors `j` and `i` to compare the String from beginning and end.
If `j` can reach the end, the String itself is Palindrome. Otherwise, we divide the String by `j`, and get `mid = s.substring(0, j)` and `suffix`.

We reverse `suffix` as beginning of result and recursively call `shortestPalindrome` to get result of `mid` then appedn `suffix` to get result.

        int j = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == s.charAt(j)) { j += 1; }
        }
        if (j == s.length()) { return s; }
        String suffix = s.substring(j);
        return new StringBuffer(suffix).reverse().toString() + shortestPalindrome(s.substring(0, j)) + suffix;

_Explanation source: [original post](https://leetcode.com/problems/shortest-palindrome/solutions/60098/)_

```java
import java.util.*;

public class Solution0214_ShortestPalindrome_Approach1 {

    public String shortestPalindrome(String s) {
        int length = s.length();
        String reversedString = new StringBuilder(s).reverse().toString();

        // Iterate through the string to find the longest palindromic prefix
        for (int i = 0; i < length; i++) {
            if (
                s.substring(0, length - i).equals(reversedString.substring(i))
            ) {
                return new StringBuilder(reversedString.substring(0, i))
                    .append(s)
                    .toString();
            }
        }
        return "";
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0214_ShortestPalindrome_Approach2.java`](./Solution0214_ShortestPalindrome_Approach2.java)

```java
import java.util.*;

public class Solution0214_ShortestPalindrome_Approach2 {

    public String shortestPalindrome(String s) {
        int length = s.length();
        if (length == 0) {
            return s;
        }

        // Find the longest palindromic prefix
        int left = 0;
        for (int right = length - 1; right >= 0; right--) {
            if (s.charAt(right) == s.charAt(left)) {
                left++;
            }
        }

        // If the whole string is a palindrome, return the original string
        if (left == length) {
            return s;
        }

        // Extract the suffix that is not part of the palindromic prefix
        String nonPalindromeSuffix = s.substring(left);
        StringBuilder reverseSuffix = new StringBuilder(
            nonPalindromeSuffix
        ).reverse();

        // Form the shortest palindrome by prepending the reversed suffix
        return reverseSuffix
            .append(shortestPalindrome(s.substring(0, left)))
            .append(nonPalindromeSuffix)
            .toString();
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0214_ShortestPalindrome_Approach3.java`](./Solution0214_ShortestPalindrome_Approach3.java)

```java
import java.util.*;

public class Solution0214_ShortestPalindrome_Approach3 {

    public String shortestPalindrome(String s) {
        String reversedString = new StringBuilder(s).reverse().toString();
        String combinedString = s + "#" + reversedString;
        int[] prefixTable = buildPrefixTable(combinedString);

        int palindromeLength = prefixTable[combinedString.length() - 1];
        StringBuilder suffix = new StringBuilder(
            s.substring(palindromeLength)
        ).reverse();
        return suffix.append(s).toString();
    }

    private int[] buildPrefixTable(String s) {
        int[] prefixTable = new int[s.length()];
        int length = 0;
        for (int i = 1; i < s.length(); i++) {
            while (length > 0 && s.charAt(i) != s.charAt(length)) {
                length = prefixTable[length - 1];
            }
            if (s.charAt(i) == s.charAt(length)) {
                length++;
            }
            prefixTable[i] = length;
        }
        return prefixTable;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0214_ShortestPalindrome_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0214_shortest_palindrome/java/Solution0214_ShortestPalindrome_Approach1Test.java)
- [`Solution0214_ShortestPalindrome_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0214_shortest_palindrome/java/Solution0214_ShortestPalindrome_Approach2Test.java)
- [`Solution0214_ShortestPalindrome_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0214_shortest_palindrome/java/Solution0214_ShortestPalindrome_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
