<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2207 — Maximize Number of Subsequences in a String

### *Strings · String, Greedy, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2207** | 🟡 Medium | String, Greedy, Prefix Sum | [`Solution2207_MaximizeNumberOfSubsequencesInAString.java`](./Solution2207_MaximizeNumberOfSubsequencesInAString.java) | [Open Problem](https://leetcode.com/problems/maximize-number-of-subsequences-in-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `text` and another **0-indexed** string `pattern` of length `2`, both of which consist of only lowercase English letters.

You can add **either** `pattern[0]` **or** `pattern[1]` anywhere in `text` **exactly once**. Note that the character can be added even at the beginning or at the end of `text`.

Return _the**maximum** number of times_ `pattern` _can occur as a**subsequence** of the modified _`text`.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.

**Example 1:**
    
    
    **Input:** text = "abdcdbc", pattern = "ac"
    **Output:** 4
    **Explanation:**
    If we add pattern[0] = 'a' in between text[1] and text[2], we get "ab _**a**_ dcdbc". Now, the number of times "ac" occurs as a subsequence is 4.
    Some other strings which have 4 subsequences "ac" after adding a character to text are "_**a**_ abdcdbc" and "abd _**a**_ cdbc".
    However, strings such as "abdc _**a**_ dbc", "abd _**c**_ cdbc", and "abdcdbc _**c**_ ", although obtainable, have only 3 subsequences "ac" and are thus suboptimal.
    It can be shown that it is not possible to get more than 4 subsequences "ac" by adding only one character.
    

**Example 2:**
    
    
    **Input:** text = "aabb", pattern = "ab"
    **Output:** 6
    **Explanation:**
    Some of the strings which can be obtained from text and have 6 subsequences "ab" are "_**a**_ aabb", "aa _**a**_ bb", and "aab _**b**_ b".
    

**Constraints:**

  * `1 <= text.length <= 10^5`
  * `pattern.length == 2`
  * `text` and `pattern` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Java Solution!!! — [`Solution2207_MaximizeNumberOfSubsequencesInAString.java`](./Solution2207_MaximizeNumberOfSubsequencesInAString.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-number-of-subsequences-in-a-string/solutions/8453306/)_

```java
import java.util.*;

public class Solution2207_MaximizeNumberOfSubsequencesInAString {
    public long maximumSubsequenceCount(String text, String pattern) {
        int n = text.length();
        
        int arr[]=new int[n+1];
        int arr2[]=new int[n+1];
        for(int i=1;i<=n;i++)
            {
                arr[i]=arr[i-1];
                char ch = text.charAt(i-1);
                if(ch==pattern.charAt(0))
                {
                    arr[i]++;
                }
            }
        for(int i=n-1;i>=0;i--)
            {
                arr2[i]=arr2[i+1];
                char ch = text.charAt(i);
                if(ch==pattern.charAt(1))
                {
                    arr2[i]++;
                }
            }
        long count=arr2[0];
        for(int i=0;i<n;i++)
            {
                if(text.charAt(i)==pattern.charAt(0))
                {
                    count+=arr2[i+1];
                }
            }
        long count2=arr[n];
        for(int i=0;i<n;i++)
            {
                if(text.charAt(i)==pattern.charAt(1))
                {
                    count2+=arr[i];
                }
            }
        return Math.max(count,count2);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2207_MaximizeNumberOfSubsequencesInAStringTest.java`](../../../../../../test/java/leetcode/strings/lc_2207_maximize_number_of_subsequences_in_a_string/java/Solution2207_MaximizeNumberOfSubsequencesInAStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
