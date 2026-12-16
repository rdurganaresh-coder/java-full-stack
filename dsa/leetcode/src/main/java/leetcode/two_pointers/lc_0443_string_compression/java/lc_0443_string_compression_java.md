<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #443 — String Compression

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#443** | 🟡 Medium | Two Pointers, String | [`Solution0443_StringCompression.java`](./Solution0443_StringCompression.java) | [Open Problem](https://leetcode.com/problems/string-compression/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of characters `chars`, compress it using the following algorithm:

Begin with an empty string `s`. For each group of **consecutive repeating characters** in `chars`:

  * If the group's length is `1`, append the character to `s`.
  * Otherwise, append the character followed by the group's length.



The compressed string `s` **should not be returned separately** , but instead, be stored **in the input character array`chars`**. Note that group lengths that are `10` or longer will be split into multiple characters in `chars`.

After you are done **modifying the input array,** return _the new length of the array_.

You must write an algorithm that uses only constant extra space.

**Note:** The characters in the array beyond the returned length do not matter and should be ignored.

**Example 1:**
    
    
    **Input:** chars = ["a","a","b","b","c","c","c"]
    **Output:** 6
    **Explanation:** The groups are "aa", "bb", and "ccc". This compresses to "a2b2c3".
    After modifying the input array in-place, the first 6 characters of chars should be ["a","2","b","2","c","3"].
    

**Example 2:**
    
    
    **Input:** chars = ["a"]
    **Output:** 1
    **Explanation:** The only group is "a", which remains uncompressed since it is a single character.
    After modifying the input array in-place, the first character of chars should be ["a"].
    

**Example 3:**
    
    
    **Input:** chars = ["a","b","b","b","b","b","b","b","b","b","b","b","b"]
    **Output:** 4
    **Explanation:** The groups are "a" and "bbbbbbbbbbbb". This compresses to "ab12".
    After modifying the input array in-place, the first 4 characters of chars should be ["a","b","1","2"].
    

**Constraints:**

  * `1 <= chars.length <= 2000`
  * `chars[i]` is a lowercase English letter, uppercase English letter, digit, or symbol.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0443_StringCompression.java`](./Solution0443_StringCompression.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- Given an array of characters, compress it in-place. The length after compression must always be smaller than or equal to the original array. Every element of the array should be a character (not int) of length 1.
- Example:

<!-- Describe your first thoughts on how to solve this problem. -->

**Detail Explanation to Approach**

- Here we are using two pointers, one for iterating through the original character array and one for keeping track of the current position in the compressed array. The two pointer variables used are `i` and `ans`.
- Now also use a variable to keep track of the count of consecutive characters.
- First set the current letter to the first character in the array and initializes the count to 0.
- Then iterate through the array until you find a different character or reach the end of the array.
- For each iteration, increment the count and the index i.

- When you find a different character or reach the end of the array, write the current letter to the compressed array and, if the count is greater than 1, write the count as a string to the compressed array.
- Then reset the count to 0 and set the current letter to the new letter.

- Finally, return the length of the compressed array, which is equal to the position of the last character in the compressed array plus one.

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity : O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity : O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Please Upvote\uD83D\uDC4D\uD83D\uDC4D**

*Let\'s Code it Up .
There may be minor syntax difference in C++ and Python*

**Codes [C++ |Java |Python3] : With Comments**

**Please Upvote\uD83D\uDC4D\uD83D\uDC4D**

_Explanation source: [original post](https://leetcode.com/problems/string-compression/solutions/3245804/)_

```java
import java.util.*;

public class Solution0443_StringCompression {
    public int compress(char[] chars) {
        int i = 0, res = 0;
        while (i < chars.length) {
            int groupLength = 1;
            while (i + groupLength < chars.length && chars[i + groupLength] == chars[i]) {
                groupLength++;
            }
            chars[res++] = chars[i];
            if (groupLength > 1) {
                for (char c : Integer.toString(groupLength).toCharArray()) {
                    chars[res++] = c;
                }
            }
            i += groupLength;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0443_StringCompressionTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0443_string_compression/java/Solution0443_StringCompressionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
