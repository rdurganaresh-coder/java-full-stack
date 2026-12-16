<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #796 — Rotate String

### *Strings · String, String Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#796** | 🟢 Easy | String, String Matching | [`Solution0796_RotateString_Approach1.java`](./Solution0796_RotateString_Approach1.java) · [`Solution0796_RotateString_Approach2.java`](./Solution0796_RotateString_Approach2.java) · [`Solution0796_RotateString_Approach3.java`](./Solution0796_RotateString_Approach3.java) | [Open Problem](https://leetcode.com/problems/rotate-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `goal`, return `true` _if and only if_ `s` _can become_ `goal` _after some number of**shifts** on_ `s`.

A **shift** on `s` consists of moving the leftmost character of `s` to the rightmost position.

  * For example, if `s = "abcde"`, then it will be `"bcdea"` after one shift.



**Example 1:**

**Input:** s = "abcde", goal = "cdeab"

**Output:** true

**Explanation:**

Rotating `s` to the left by 2 positions moves `"ab"` to the end, resulting in `"cdeab"`, which is equal to `goal`.

**Example 2:**

**Input:** s = "abcde", goal = "abced"

**Output:** false

**Explanation:**

No sequence of rotations of `s` can produce `"abced"`. The characters appear in a different relative order, so `goal` is not a rotation of `s`.

**Constraints:**

  * `1 <= s.length, goal.length <= 100`
  * `s` and `goal` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0796_RotateString_Approach1.java`](./Solution0796_RotateString_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Code (all beats 100%)**

**Complexity**

- Time complexity: O(n) because buid-in Boyer\u2013Moore\u2013Horspool algorithm or simmilar
[[1]](https://github.com/gcc-mirror/gcc/blob/master/libstdc%2B%2B-v3/include/bits/basic_string.tcc) [[2]](https://github.com/llvm/llvm-project/blob/main/libcxx/include/string) [[3]](https://github.com/python/cpython/blob/main/Objects/stringlib/fastsearch.h) [[4]](https://github.com/dotnet/runtime/blob/main/src/libraries/System.Private.CoreLib/src/System/String.Searching.cs) [[5]](https://github.com/openjdk/jdk/blob/master/src/java.base/share/classes/java/lang/String.java)

- Space complexity: O(n)

**Explanation**

---

**Intuition**

The key insight is that when you concatenate a string with itself (s + s), it contains all possible rotations of the original string.

For example, if s = "abcde", then s + s = "abcdeabcde" contains all rotations: "abcde", "bcdea", "cdeab", "deabc", "eabcd".

**Approach**

1. First, check if lengths are equal (if not, rotation is impossible)
2. Create a concatenated string s + s which contains all possible rotations
3. Check if goal is a substring of s + s
- s = "abcde", goal = "cdeab"
- s + s = "abcdeabcde"
- "cdeab" is present in "abcdeabcde", so return **True**

---

**Still dont understand string/array/pointers**

**Video with IMO best explained:** google "Pointers in C / C++ [Full Course]"
(leetscode flag video in solution :)

**Most common String Interview Problems**

From the most to the least common (from GitHub/reddit):

 [[8. String to Integer (atoi)]](https://leetcode.com/problems/string-to-integer-atoi/description/)
  [[20. Valid Parentheses]](https://leetcode.com/problems/valid-parentheses/description/)
[[28. Implement strStr()]](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/description/) [
[65. Valid Number]](https://leetcode.com/problems/valid-number/description/)
 [[125. Valid Palindrome]](https://leetcode.com/problems/valid-palindrome/description/)
[[680. Valid Palindrome II]](https://leetcode.com/problems/valid-palindrome-ii)
[[49. Group Anagrams]](https://leetcode.com/problems/group-anagrams/description/)
[[91. Decode Ways]](https://leetcode.com/problems/decode-ways/description/)

[List Most Common String Problem](https://leetcode.com/problem-list/atf8zle5/)

**[Interview Questions and Answers Repository](https://github.com/RooTinfinite/Interview-questions-and-answers)**

**Interview Priorities**

| Patterns                | Difficulty | Interview Frequently           |
|----------------------|---------------------|----------------------|
| **Basic [Array](https://leetcode.com/problems/two-sum/solutions/5999466/beats-100-explained-step-by-step-list-most-common-array-inverview) / String**                 | **Easy**              | **Very High**               |
| **Two Pointers**         | **Easy**                | **High**                 |
| **Sliding Window**       | **Easy**                | **High**                 |
| **Breadth-First Search** | **Easy**                | **High**                 |
| **Depth-First Search**   | **Medium**              | **High**                 |
| **[Backtracking](https://leetcode.com/problems/letter-combinations-of-a-phone-number/solutions/5976064/complex-backtracking-interview-prepare-list-of-backtracking-questions-beats-100)**         | **High**                | **High**                 |
| Heap                 | Medium              | Medium               |
| Binary Search        | Easy                | Medium               |
| [Dynamic Programming](https://leetcode.com/problem-list/atwflvk7/)  | High                | Medium               |
| Divide and Conquer   | Medium              | Low                  |
| Trie                 | Medium              | Low                  |
| Union Find           | Medium              | Low                  |
| Greedy               | High                | Low                  |

_Explanation source: [original post](https://leetcode.com/problems/rotate-string/solutions/5999665/)_

```java
import java.util.*;

public class Solution0796_RotateString_Approach1 {

    public boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()) return false;
        int length = s.length();
        char[] sChars = s.toCharArray();

        // Try all possible rotations of the string
        for (int rotationCount = 0; rotationCount < length; ++rotationCount) {
            // Perform one rotation
            sChars = rotateOnce(sChars);
            if (new String(sChars).equals(goal)) return true;
        }
        return false;
    }

    private char[] rotateOnce(char[] arr) {
        char firstChar = arr[0];
        System.arraycopy(arr, 1, arr, 0, arr.length - 1);
        arr[arr.length - 1] = firstChar;
        return arr;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0796_RotateString_Approach2.java`](./Solution0796_RotateString_Approach2.java)

```java
import java.util.*;

public class Solution0796_RotateString_Approach2 {

    public boolean rotateString(String s, String goal) {
        // Check if the lengths are different
        if (s.length() != goal.length()) return false;

        // Create a new string by concatenating 's' with itself
        String doubledString = s + s;

        // Use contains to search for 'goal' in 'doubledString'
        // If contains return true, 'goal' is a substring
        return doubledString.contains(goal);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0796_RotateString_Approach3.java`](./Solution0796_RotateString_Approach3.java)

```java
import java.util.*;

public class Solution0796_RotateString_Approach3 {

    public boolean rotateString(String s, String goal) {
        // Check if the lengths of both strings are different; if so, they can't be rotations
        if (s.length() != goal.length()) return false;

        // Concatenate 's' with itself to create a new string containing all possible rotations
        String doubledString = s + s;

        // Perform KMP substring search to check if 'goal' is a substring of 'doubledString'
        return kmpSearch(doubledString, goal);
    }

    private boolean kmpSearch(String text, String pattern) {
        // Precompute the LPS (Longest Prefix Suffix) array for the pattern
        int[] lps = computeLPS(pattern);
        int textIndex = 0, patternIndex = 0;
        int textLength = text.length(), patternLength = pattern.length();

        // Loop through the text to find the pattern
        while (textIndex < textLength) {
            // If characters match, move both indices forward
            if (text.charAt(textIndex) == pattern.charAt(patternIndex)) {
                textIndex++;
                patternIndex++;
                // If we've matched the entire pattern, return true
                if (patternIndex == patternLength) return true;
            }
            // If there's a mismatch after some matches, use the LPS array to skip unnecessary comparisons
            else if (patternIndex > 0) {
                patternIndex = lps[patternIndex - 1];
            }
            // If no matches, move to the next character in text
            else {
                textIndex++;
            }
        }
        // Pattern not found in text
        return false;
    }

    private int[] computeLPS(String pattern) {
        int patternLength = pattern.length();
        int[] lps = new int[patternLength];
        int length = 0, index = 1;

        // Build the LPS array
        while (index < patternLength) {
            // If characters match, increment length and set lps value
            if (pattern.charAt(index) == pattern.charAt(length)) {
                length++;
                lps[index++] = length;
            }
            // If there's a mismatch, update length using the previous LPS value
            else if (length > 0) {
                length = lps[length - 1];
            }
            // No match and length is zero
            else {
                lps[index++] = 0;
            }
        }
        return lps;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0796_RotateString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0796_rotate_string/java/Solution0796_RotateString_Approach1Test.java)
- [`Solution0796_RotateString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0796_rotate_string/java/Solution0796_RotateString_Approach2Test.java)
- [`Solution0796_RotateString_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0796_rotate_string/java/Solution0796_RotateString_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
