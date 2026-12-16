<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3137 — Minimum Number of Operations to Make Word K-Periodic

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3137** | 🟡 Medium | Hash Table, String, Counting | [`Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic.java`](./Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-make-word-k-periodic/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `word` of size `n`, and an integer `k` such that `k` divides `n`.

In one operation, you can pick any two indices `i` and `j`, that are divisible by `k`, then replace the substring of length `k` starting at `i` with the substring of length `k` starting at `j`. That is, replace the substring `word[i..i + k - 1]` with the substring `word[j..j + k - 1]`.

Return _the**minimum** number of operations required to make_ `word` _**k-periodic**_.

We say that `word` is **k-periodic** if there is some string `s` of length `k` such that `word` can be obtained by concatenating `s` an arbitrary number of times. For example, if `word == “ababab”`, then `word` is 2-periodic for `s = "ab"`.

**Example 1:**

**Input:** word = "leetcodeleet", k = 4

**Output:** 1

**Explanation:**

We can obtain a 4-periodic string by picking i = 4 and j = 0. After this operation, word becomes equal to "leetleetleet".

**Example 2:**

**Input:** word = "leetcoleet", k = 2

**Output:** 3

**Explanation:**

We can obtain a 2-periodic string by applying the operations in the table below.

i | j | word  
---|---|---  
0 | 2 | etetcoleet  
4 | 0 | etetetleet  
6 | 0 | etetetetet  
  
**Constraints:**

  * `1 <= n == word.length <= 10^5`
  * `1 <= k <= word.length`
  * `k` divides `word.length`.
  * `word` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic.java`](./Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Let\'s understand the algorithm with examples.**

**Example 1: word = "leetcodeleet", k = 4**

word = "leet" + "code" + "leet"
totalSubstrings = 3

Following is the map of substrings with their corresponding frequencies
Substring --> Frequency
leet                 2
code               1

maxOfAllFrequencies = 2
Answer = totalSubstrings - maxOfAllFrequencies = 3 - 2 = 1

**Example 2:  word = "leetcoleet", k = 2**

word ="le" + "et" + "co" + "le" + "et"
totalSubstrings = 5

Following is the map of substrings with their corresponding frequencies
Substring --> Frequency
le                     2
et                     2
co                    1

maxOfAllFrequencies = 2
Answer = totalSubstrings - maxOfAllFrequencies = 5 - 2 = 3

**Intuition**

*The idea is to leave the substring with the maximum frequency unchanged and modify the remaining substrings to match it. In the first example, we decided to keep \u2018leet\u2019 as it is and change the other substrings to \u2018leet,\u2019 requiring only one operation. In the second example, we can select either \u2018le\u2019 or \u2018et,\u2019 and regardless of our choice, we must change all other substrings to match the selected one.*

**Algorithm**

1.  Map all the consequtive substrings of length k with their frequencies.
2.  Iterate over the map to find the maximum value of frequency.
3.  Return totalSubstrings - maxOfAllFrequencies = word.length() / k -  maxOfAllFrequencies

**C++ Code**

**Java Code**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-make-word-k-periodic/solutions/5114551/)_

```java
import java.util.*;

public class Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodic {
    public int minimumOperationsToMakeKPeriodic(String word, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodicTest.java`](../../../../../../test/java/leetcode/strings/lc_3137_minimum_number_of_operations_to_make_word_k_periodic/java/Solution3137_MinimumNumberOfOperationsToMakeWordKPeriodicTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
