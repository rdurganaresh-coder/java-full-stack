<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1754 — Largest Merge Of Two Strings

### *Sliding Window & Two Pointers · Two Pointers, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1754** | 🟡 Medium | Two Pointers, String, Greedy | [`Solution1754_LargestMergeOfTwoStrings_Approach1.java`](./Solution1754_LargestMergeOfTwoStrings_Approach1.java) · [`Solution1754_LargestMergeOfTwoStrings_Approach2.java`](./Solution1754_LargestMergeOfTwoStrings_Approach2.java) | [Open Problem](https://leetcode.com/problems/largest-merge-of-two-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `word1` and `word2`. You want to construct a string `merge` in the following way: while either `word1` or `word2` are non-empty, choose **one** of the following options:

  * If `word1` is non-empty, append the **first** character in `word1` to `merge` and delete it from `word1`. 
    * For example, if `word1 = "abc" `and `merge = "dv"`, then after choosing this operation, `word1 = "bc"` and `merge = "dva"`.
  * If `word2` is non-empty, append the **first** character in `word2` to `merge` and delete it from `word2`. 
    * For example, if `word2 = "abc" `and `merge = ""`, then after choosing this operation, `word2 = "bc"` and `merge = "a"`.



Return _the lexicographically**largest** _`merge` _you can construct_.

A string `a` is lexicographically larger than a string `b` (of the same length) if in the first position where `a` and `b` differ, `a` has a character strictly larger than the corresponding character in `b`. For example, `"abcd"` is lexicographically larger than `"abcc"` because the first position they differ is at the fourth character, and `d` is greater than `c`.

**Example 1:**
    
    
    **Input:** word1 = "cabaa", word2 = "bcaaa"
    **Output:** "cbcabaaaaa"
    **Explanation:** One way to get the lexicographically largest merge is:
    - Take from word1: merge = "c", word1 = "abaa", word2 = "bcaaa"
    - Take from word2: merge = "cb", word1 = "abaa", word2 = "caaa"
    - Take from word2: merge = "cbc", word1 = "abaa", word2 = "aaa"
    - Take from word1: merge = "cbca", word1 = "baa", word2 = "aaa"
    - Take from word1: merge = "cbcab", word1 = "aa", word2 = "aaa"
    - Append the remaining 5 a's from word1 and word2 at the end of merge.
    

**Example 2:**
    
    
    **Input:** word1 = "abcabc", word2 = "abdcaba"
    **Output:** "abdcabcabcaba"
    

**Constraints:**

  * `1 <= word1.length, word2.length <= 3000`
  * `word1` and `word2` consist only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest Solution You Ever Seen. — [`Solution1754_LargestMergeOfTwoStrings_Approach1.java`](./Solution1754_LargestMergeOfTwoStrings_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/largest-merge-of-two-strings/solutions/7693622/)_

```java
import java.util.*;

public class Solution1754_LargestMergeOfTwoStrings_Approach1 {
    public String largestMerge(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int j = 0;

        while (i < word1.length() && j < word2.length()) {
            if (word1.substring(i).compareTo(word2.substring(j)) > 0) {
                sb.append(word1.charAt(i));
                i++;
            } else {
                sb.append(word2.charAt(j));
                j++;
            }
        }

        if (i < word1.length()) {
            sb.append(word1.substring(i));
        }

        if (j < word2.length()) {
            sb.append(word2.substring(j));
        }

        return sb.toString();
    }
}
```

### 💡 Approach 2: Easy & Simple JAVA Solution — [`Solution1754_LargestMergeOfTwoStrings_Approach2.java`](./Solution1754_LargestMergeOfTwoStrings_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity:$$O(n*m)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/largest-merge-of-two-strings/solutions/7506809/)_

```java
import java.util.*;

public class Solution1754_LargestMergeOfTwoStrings_Approach2 {
    public String largestMerge(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int i=0;
        int j=0;

        while(i<word1.length() && j<word2.length()){
            if(word1.substring(i).compareTo(word2.substring(j))>0){
                sb.append(word1.charAt(i));
                i++;
            }
            else{
                sb.append(word2.charAt(j));
                j++;
            }
        }

        while(i<word1.length()){
            sb.append(word1.charAt(i));
            i++;
        }

        while(j<word2.length()){
            sb.append(word2.charAt(j));
            j++;
        }

        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1754_LargestMergeOfTwoStrings_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1754_largest_merge_of_two_strings/java/Solution1754_LargestMergeOfTwoStrings_Approach1Test.java)
- [`Solution1754_LargestMergeOfTwoStrings_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1754_largest_merge_of_two_strings/java/Solution1754_LargestMergeOfTwoStrings_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
