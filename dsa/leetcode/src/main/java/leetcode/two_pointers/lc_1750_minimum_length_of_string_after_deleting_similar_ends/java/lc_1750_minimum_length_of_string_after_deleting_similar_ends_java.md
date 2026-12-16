<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1750 — Minimum Length of String After Deleting Similar Ends

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1750** | 🟡 Medium | Two Pointers, String | [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1.java`](./Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1.java) · [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2.java`](./Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2.java) · [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3.java`](./Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-length-of-string-after-deleting-similar-ends/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` consisting only of characters `'a'`, `'b'`, and `'c'`. You are asked to apply the following algorithm on the string any number of times:

  1. Pick a **non-empty** prefix from the string `s` where all the characters in the prefix are equal.
  2. Pick a **non-empty** suffix from the string `s` where all the characters in this suffix are equal.
  3. The prefix and the suffix should not intersect at any index.
  4. The characters from the prefix and suffix must be the same.
  5. Delete both the prefix and the suffix.



Return _the**minimum length** of _`s` _after performing the above operation any number of times (possibly zero times)_.

**Example 1:**
    
    
    **Input:** s = "ca"
    **Output:** 2
    **Explanation:** You can't remove any characters, so the string stays as is.
    

**Example 2:**
    
    
    **Input:** s = "cabaabac"
    **Output:** 0
    **Explanation:** An optimal sequence of operations is:
    - Take prefix = "c" and suffix = "c" and remove them, s = "abaaba".
    - Take prefix = "a" and suffix = "a" and remove them, s = "baab".
    - Take prefix = "b" and suffix = "b" and remove them, s = "aa".
    - Take prefix = "a" and suffix = "a" and remove them, s = "".

**Example 3:**
    
    
    **Input:** s = "aabccabba"
    **Output:** 3
    **Explanation:** An optimal sequence of operations is:
    - Take prefix = "aa" and suffix = "a" and remove them, s = "bccabb".
    - Take prefix = "b" and suffix = "bb" and remove them, s = "cca".
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` only consists of characters `'a'`, `'b'`, and `'c'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1.java`](./Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

kotlin is very good language beacuse in this language i beat 100% people
\u26A1\uFE0F\u26A1\uFE0F\u26A1\uFE0F
if you want me to add code in any other language. feel free to comment.
                                                \u26A1\uFE0F\u26A1\uFE0F\u26A1\uFE0F
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize two pointers, start at the beginning and end at the end of the string.
2. While start is less than end:
a. Shrink the common prefix and suffix by moving start and end towards each other while characters are equal.
b. Move start one step forward and end one step backward.
3. Calculate the remaining string length as end - start + 1.
4. Return the minimum length of the remaining string.
**Complexity**

- Time complexity:O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-length-of-string-after-deleting-similar-ends/solutions/4824247/)_

```java
import java.util.*;

public class Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1 {
    public int minimumLength(String s) {
        int begin = 0;
        int end = s.length() - 1;

        // Delete similar ends until the ends differ or they meet in the middle
        while (begin < end && s.charAt(begin) == s.charAt(end)) {
            char c = s.charAt(begin);

            // Delete consecutive occurrences of c from prefix
            while (begin <= end && s.charAt(begin) == c) {
                begin++;
            }

            // Delete consecutive occurrences of c from suffix
            while (end > begin && s.charAt(end) == c) {
                end--;
            }
        }

        // Return the number of remaining characters
        return end - begin + 1;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2.java`](./Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2.java)

```java
import java.util.*;

public class Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2 {
    public int minimumLength(String s) {
        return deleteSimilarEnds(s, 0, s.length() - 1);
    }

    // Deletes similar ends and returns remaining length
    private int deleteSimilarEnds(String s, int begin, int end) {
        // The ends differ or meet in the middle
        if (begin >= end || s.charAt(begin) != s.charAt(end)) {
            return end - begin + 1;
        } else {
            char c = s.charAt(begin);

            // Delete consecutive occurrences of c from prefix
            while (begin <= end && s.charAt(begin) == c) {
                begin++;
            }

            // Delete consecutive occurrences of c from suffix
            while (end > begin && s.charAt(end) == c) {
                end--;
            }

            return deleteSimilarEnds(s, begin, end);
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3.java`](./Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3.java)

```java
import java.util.*;

public class Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3 {
    public int minimumLength(String s) {
        int l = 0;
        int r = s.length() - 1;

        while (l < r && s.charAt(l) == s.charAt(r)) {
            char temp = s.charAt(l);
            while (l <= r && s.charAt(l) == temp)
                l++;
            while (l <= r && s.charAt(r) == temp)
                r--;
        }

        return (r - l + 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1750_minimum_length_of_string_after_deleting_similar_ends/java/Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach1Test.java)
- [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1750_minimum_length_of_string_after_deleting_similar_ends/java/Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach2Test.java)
- [`Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1750_minimum_length_of_string_after_deleting_similar_ends/java/Solution1750_MinimumLengthOfStringAfterDeletingSimilarEnds_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
