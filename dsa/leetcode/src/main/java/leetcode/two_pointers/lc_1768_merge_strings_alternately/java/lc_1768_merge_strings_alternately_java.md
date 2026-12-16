<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1768 — Merge Strings Alternately

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1768** | 🟢 Easy | Two Pointers, String | [`Solution1768_MergeStringsAlternately_Approach1.java`](./Solution1768_MergeStringsAlternately_Approach1.java) · [`Solution1768_MergeStringsAlternately_Approach2.java`](./Solution1768_MergeStringsAlternately_Approach2.java) · [`Solution1768_MergeStringsAlternately_Approach3.java`](./Solution1768_MergeStringsAlternately_Approach3.java) | [Open Problem](https://leetcode.com/problems/merge-strings-alternately/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `word1` and `word2`. Merge the strings by adding letters in alternating order, starting with `word1`. If a string is longer than the other, append the additional letters onto the end of the merged string.

Return _the merged string._

**Example 1:**
    
    
    **Input:** word1 = "abc", word2 = "pqr"
    **Output:** "apbqcr"
    **Explanation:** The merged string will be merged as so:
    word1:  a   b   c
    word2:    p   q   r
    merged: a p b q c r
    

**Example 2:**
    
    
    **Input:** word1 = "ab", word2 = "pqrs"
    **Output:** "apbqrs"
    **Explanation:** Notice that as word2 is longer, "rs" is appended to the end.
    word1:  a   b 
    word2:    p   q   r   s
    merged: a p b q   r   s
    

**Example 3:**
    
    
    **Input:** word1 = "abcd", word2 = "pq"
    **Output:** "apbqcd"
    **Explanation:** Notice that as word1 is longer, "cd" is appended to the end.
    word1:  a   b   c   d
    word2:    p   q 
    merged: a p b q c   d
    

**Constraints:**

  * `1 <= word1.length, word2.length <= 100`
  * `word1` and `word2` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1768_MergeStringsAlternately_Approach1.java`](./Solution1768_MergeStringsAlternately_Approach1.java)

```java
import java.util.*;

public class Solution1768_MergeStringsAlternately_Approach1 {
    public String mergeAlternately(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        StringBuilder result = new StringBuilder();
        int i = 0, j = 0;

        while (i < m || j < n) {
            if (i < m) {
                result.append(word1.charAt(i++));
            }
            if (j < n) {
                result.append(word2.charAt(j++));
            }
        }

        return result.toString();
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1768_MergeStringsAlternately_Approach2.java`](./Solution1768_MergeStringsAlternately_Approach2.java)

```java
import java.util.*;

public class Solution1768_MergeStringsAlternately_Approach2 {
    public String mergeAlternately(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < Math.max(m, n); i++) {
            if (i < m) {
                result.append(word1.charAt(i));
            }
            if (i < n) {
                result.append(word2.charAt(i));
            }
        }

        return result.toString();
    }
}
```

### 💡 Approach 3: ✔️✔️Easy Solutions in Java ✔️✔️, Python ✔️, and C++ ✔️🧐Look at once 💻 with Exaplanation — [`Solution1768_MergeStringsAlternately_Approach3.java`](./Solution1768_MergeStringsAlternately_Approach3.java)

#### 📝 Explanation

**https://www.instagram.com/its_vik.p/**

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
>The problem asks to merge two strings alternately. Therefore, we can traverse both strings at the same time and pick each character alternately from both strings.

**Approach**

<!-- Describe your approach to solving the problem. -->
>1. Initialize an empty string to store the merged result.
>2. Traverse both input strings together, picking each character alternately from both strings and appending it to the merged result string.
>3. Continue the traversal until the end of the longer string is reached.
>4. Return the merged result string.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
>Since we traverse both strings once and pick each character alternately, the time complexity of this approach is O(n), where n is the length of the longer string.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
>We use a StringBuilder to store the merged string, so the space complexity of this approach is O(n), where n is the length of the longer string.

**Please Upvote👍👍**

**Please Comment👍👍**

_Explanation source: [original post](https://leetcode.com/problems/merge-strings-alternately/solutions/3429116/)_

```java
import java.util.*;

public class Solution1768_MergeStringsAlternately_Approach3 {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < word1.length() || i < word2.length()) {
            if (i < word1.length()) {
                result.append(word1.charAt(i));
            }
            if (i < word2.length()) {
                result.append(word2.charAt(i));
            }
            i++;
        }
        return result.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1768_MergeStringsAlternately_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1768_merge_strings_alternately/java/Solution1768_MergeStringsAlternately_Approach1Test.java)
- [`Solution1768_MergeStringsAlternately_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1768_merge_strings_alternately/java/Solution1768_MergeStringsAlternately_Approach2Test.java)
- [`Solution1768_MergeStringsAlternately_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1768_merge_strings_alternately/java/Solution1768_MergeStringsAlternately_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
