<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1616 — Split Two Strings to Make Palindrome

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1616** | 🟡 Medium | Two Pointers, String | [`Solution1616_SplitTwoStringsToMakePalindrome.java`](./Solution1616_SplitTwoStringsToMakePalindrome.java) | [Open Problem](https://leetcode.com/problems/split-two-strings-to-make-palindrome/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `a` and `b` of the same length. Choose an index and split both strings **at the same index** , splitting `a` into two strings: `a_prefix` and `a_suffix` where `a = a_prefix + a_suffix`, and splitting `b` into two strings: `b_prefix` and `b_suffix` where `b = b_prefix + b_suffix`. Check if `a_prefix + b_suffix` or `b_prefix + a_suffix` forms a palindrome.

When you split a string `s` into `s_prefix` and `s_suffix`, either `s_suffix` or `s_prefix` is allowed to be empty. For example, if `s = "abc"`, then `"" + "abc"`, `"a" + "bc"`, `"ab" + "c"` , and `"abc" + ""` are valid splits.

Return `true` _if it is possible to form_ _a palindrome string, otherwise return_`false`.

**Notice** that `x + y` denotes the concatenation of strings `x` and `y`.

**Example 1:**
    
    
    **Input:** a = "x", b = "y"
    **Output:** true
    **Explaination:** If either a or b are palindromes the answer is true since you can split in the following way:
    a_prefix = "", a_suffix = "x"
    b_prefix = "", b_suffix = "y"
    Then, a_prefix + b_suffix = "" + "y" = "y", which is a palindrome.
    

**Example 2:**
    
    
    **Input:** a = "xbdef", b = "xecab"
    **Output:** false
    

**Example 3:**
    
    
    **Input:** a = "ulacfd", b = "jizalu"
    **Output:** true
    **Explaination:** Split them at index 3:
    a_prefix = "ula", a_suffix = "cfd"
    b_prefix = "jiz", b_suffix = "alu"
    Then, a_prefix + b_suffix = "ula" + "alu" = "ulaalu", which is a palindrome.
    

**Constraints:**

  * `1 <= a.length, b.length <= 10^5`
  * `a.length == b.length`
  * `a` and `b` consist of lowercase English letters

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1616_SplitTwoStringsToMakePalindrome.java`](./Solution1616_SplitTwoStringsToMakePalindrome.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Intution says find out a prefix string that matches with postfix part of the second string. But thats not enough, after that we check for a palindrome within a string...why we are doing that , below images helps us to understand that.

Question Summary

So Intution says , start from 0 from string A, and from the end of String B and keep on comparing till the match is there ,

By doing this we find out **substring_of_A(0,left) == reverse_of( substring_of_B( right, B.length() ) -----(1)**, Below code find outs that

Since split is done at only one end , if done at left then that means we need to find out **A(0,left)  + B(left,B.length() )** is paindrome, we can also break it down to **A(0,left) + B(left,right)  + B(right,B.length())------(2)**, from (1) we know A(0,left) and B(right,B.length()) are palindrome for **(2)** to be palindrome **B(left,right) also needs to be palindrome**( reason for checking palindrome within the string ,yellow arrow in image indicates the string which we need to check for palindrome)

we can also take **A(0,left) + A ( left,right) + B(right,B.length())** , for this we need to check whether A(left,right) is palindrome or not.

Similary other scenarios are generated if we split at the **right** index.

Following code does that

Final Solution which cover  all scenarios -

_Explanation source: [original post](https://leetcode.com/problems/split-two-strings-to-make-palindrome/solutions/891646/)_

```java
import java.util.*;

public class Solution1616_SplitTwoStringsToMakePalindrome {
    public boolean checkPalindromeFormation(String a, String b) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1616_SplitTwoStringsToMakePalindromeTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_1616_split_two_strings_to_make_palindrome/java/Solution1616_SplitTwoStringsToMakePalindromeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
