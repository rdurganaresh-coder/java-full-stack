<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3163 — String Compression III

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3163** | 🟡 Medium | String | [`Solution3163_StringCompressionIii.java`](./Solution3163_StringCompressionIii.java) | [Open Problem](https://leetcode.com/problems/string-compression-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `word`, compress it using the following algorithm:

  * Begin with an empty string `comp`. While `word` is **not** empty, use the following operation: 
    * Remove a maximum length prefix of `word` made of a _single character_ `c` repeating **at most** 9 times.
    * Append the length of the prefix followed by `c` to `comp`.



Return the string `comp`.

**Example 1:**

**Input:** word = "abcde"

**Output:** "1a1b1c1d1e"

**Explanation:**

Initially, `comp = ""`. Apply the operation 5 times, choosing `"a"`, `"b"`, `"c"`, `"d"`, and `"e"` as the prefix in each operation.

For each prefix, append `"1"` followed by the character to `comp`.

**Example 2:**

**Input:** word = "aaaaaaaaaaaaaabb"

**Output:** "9a5a2b"

**Explanation:**

Initially, `comp = ""`. Apply the operation 3 times, choosing `"aaaaaaaaa"`, `"aaaaa"`, and `"bb"` as the prefix in each operation.

  * For prefix `"aaaaaaaaa"`, append `"9"` followed by `"a"` to `comp`.
  * For prefix `"aaaaa"`, append `"5"` followed by `"a"` to `comp`.
  * For prefix `"bb"`, append `"2"` followed by `"b"` to `comp`.



**Constraints:**

  * `1 <= word.length <= 2 * 10^5`
  * `word` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3163_StringCompressionIii.java`](./Solution3163_StringCompressionIii.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The goal is to compress a given string word such that each sequence of consecutive, identical characters is replaced by the count of that character (up to 9) followed by the character itself.
So we will just follow the steps given in the question.

**Approach**

1) Initialize Variables:
- Start with an empty string comp to hold the result.
- Set cnt (count) to 1, which will keep track of the current sequence of identical characters.
- ch is set to the first character in word to start tracking the first character sequence.

2) Loop Through the String:

- Traverse each character in the string word, starting from the second character.
- If the current character matches ch (indicating it is part of the current sequence of identical characters), increment cnt.
- If cnt reaches 9, reset it back to 1 for the next sequence, as we are limiting the maximum count per character to 9.
3)Update comp on Character Change:

- When the current character is different from ch, append the count cnt and the character ch to comp.
- Reset ch to the current character and cnt to 1 to start tracking the new sequence of characters.
4) Finalize the Result:

- After the loop, append the last sequence count and character to comp to capture the final sequence.

**Complexity**

- Time complexity:
O(n) -> for traversing the string

- Space complexity:
O(n) -> to store the "comp" string

_Explanation source: [original post](https://leetcode.com/problems/string-compression-iii/solutions/6004177/)_

```java
import java.util.*;

public class Solution3163_StringCompressionIii {

    public String compressedString(String word) {
        StringBuilder comp = new StringBuilder("");

        // pos tracks our position in the input string
        int pos = 0;

        // Process until we reach end of string
        while (pos < word.length()) {
            int consecutiveCount = 0;

            char currentChar = word.charAt(pos);

            // Count consecutive occurrences (maximum 9)
            while (
                pos < word.length() &&
                consecutiveCount < 9 &&
                word.charAt(pos) == currentChar
            ) {
                consecutiveCount++;
                pos++;
            }

            // Append count followed by character to result
            comp.append(consecutiveCount).append(currentChar);
        }

        return comp.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3163_StringCompressionIiiTest.java`](../../../../../../test/java/leetcode/strings/lc_3163_string_compression_iii/java/Solution3163_StringCompressionIiiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
