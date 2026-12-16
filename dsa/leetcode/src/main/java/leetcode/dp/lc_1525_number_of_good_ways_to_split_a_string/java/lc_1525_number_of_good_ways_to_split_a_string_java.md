<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1525 — Number of Good Ways to Split a String

### *Dynamic Programming · Hash Table, String, Dynamic Programming, Bit Manipulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1525** | 🟡 Medium | Hash Table, String, Dynamic Programming, Bit Manipulation, Prefix Sum | [`Solution1525_NumberOfGoodWaysToSplitAString.java`](./Solution1525_NumberOfGoodWaysToSplitAString.java) | [Open Problem](https://leetcode.com/problems/number-of-good-ways-to-split-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`.

A split is called **good** if you can split `s` into two non-empty strings `s_left` and `s_right` where their concatenation is equal to `s` (i.e., `s_left + s_right = s`) and the number of distinct letters in `s_left` and `s_right` is the same.

Return _the number of**good splits** you can make in `s`_.

**Example 1:**
    
    
    **Input:** s = "aacaba"
    **Output:** 2
    **Explanation:** There are 5 ways to split "aacaba" and 2 of them are good. 
    ("a", "acaba") Left string and right string contains 1 and 3 different letters respectively.
    ("aa", "caba") Left string and right string contains 1 and 3 different letters respectively.
    ("aac", "aba") Left string and right string contains 2 and 2 different letters respectively (good split).
    ("aaca", "ba") Left string and right string contains 2 and 2 different letters respectively (good split).
    ("aacab", "a") Left string and right string contains 3 and 1 different letters respectively.
    

**Example 2:**
    
    
    **Input:** s = "abcd"
    **Output:** 1
    **Explanation:** Split the string as follows ("ab", "cd").
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Most Simple & Beginner Friendly Java Solution — [`Solution1525_NumberOfGoodWaysToSplitAString.java`](./Solution1525_NumberOfGoodWaysToSplitAString.java)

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

_Explanation source: [original post](https://leetcode.com/problems/number-of-good-ways-to-split-a-string/solutions/7126471/)_

```java
import java.util.*;

public class Solution1525_NumberOfGoodWaysToSplitAString {
    public int numSplits(String s) {
        int result=0;
        int distint=0;
        int distinct2=0;
        int[] arr=new int[26];
        int[] arr2=new int[26];

        for(int i=0;i<s.length();i++){
            int c=s.charAt(i)-'a';
            if(arr[c]++ == 0) distint++;
        }

        for(int i=0;i<s.length();i++){
            int c=s.charAt(i)-'a';
            if(arr2[c]++ ==0) distinct2++;
            if(arr2[c] == arr[c]) distint--;

            if(distint == distinct2) result++;
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1525_NumberOfGoodWaysToSplitAStringTest.java`](../../../../../../test/java/leetcode/dp/lc_1525_number_of_good_ways_to_split_a_string/java/Solution1525_NumberOfGoodWaysToSplitAStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
