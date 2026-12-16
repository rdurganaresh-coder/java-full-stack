<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2430 — Maximum Deletions on a String

### *Dynamic Programming · String, Dynamic Programming, Rolling Hash, String Matching, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2430** | 🔴 Hard | String, Dynamic Programming, Rolling Hash, String Matching, Hash Function | [`Solution2430_MaximumDeletionsOnAString.java`](./Solution2430_MaximumDeletionsOnAString.java) | [Open Problem](https://leetcode.com/problems/maximum-deletions-on-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of only lowercase English letters. In one operation, you can:

  * Delete **the entire string** `s`, or
  * Delete the **first** `i` letters of `s` if the first `i` letters of `s` are **equal** to the following `i` letters in `s`, for any `i` in the range `1 <= i <= s.length / 2`.



For example, if `s = "ababc"`, then in one operation, you could delete the first two letters of `s` to get `"abc"`, since the first two letters of `s` and the following two letters of `s` are both equal to `"ab"`.

Return _the**maximum** number of operations needed to delete all of _`s`.

**Example 1:**
    
    
    **Input:** s = "abcabcdabc"
    **Output:** 2
    **Explanation:**
    - Delete the first 3 letters ("abc") since the next 3 letters are equal. Now, s = "abcdabc".
    - Delete all the letters.
    We used 2 operations so return 2. It can be proven that 2 is the maximum number of operations needed.
    Note that in the second operation we cannot delete "abc" again because the next occurrence of "abc" does not happen in the next 3 letters.
    

**Example 2:**
    
    
    **Input:** s = "aaabaab"
    **Output:** 4
    **Explanation:**
    - Delete the first letter ("a") since the next letter is equal. Now, s = "aabaab".
    - Delete the first 3 letters ("aab") since the next 3 letters are equal. Now, s = "aab".
    - Delete the first letter ("a") since the next letter is equal. Now, s = "ab".
    - Delete all the letters.
    We used 4 operations so return 4. It can be proven that 4 is the maximum number of operations needed.
    

**Example 3:**
    
    
    **Input:** s = "aaaaa"
    **Output:** 5
    **Explanation:** In each operation, we can delete the first letter of s.
    

**Constraints:**

  * `1 <= s.length <= 4000`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2430_MaximumDeletionsOnAString.java`](./Solution2430_MaximumDeletionsOnAString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

`lcs[i][j]` means the length of the longest common substring.
If `lcs[i][j] = k`,
then `s.substring(i, i + k) == s.substring(j, j + k)`
and `s.substring(i, i + k + 1) != s.substring(j, j + k + 1)`.
This can be done in `O(n^2)`.

`dp[i]` mean the the maximum number of operations to delete
the substring starting at `s[i]`.

If `lcs[i][j] >= j - i`,
`s.substring(i, j) == s.substring(j, j + j - i)`
this means we can delete the prefix `s.substring(i, j)` from `s.substring(i)`,
and it changes to `s.substring(j)`.
And we update `dp[i] = max(dp[i], dp[j] + 1)`
<br>

**Complexity**

Time `O(n^2)`
Space `O(n^2)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/maximum-deletions-on-a-string/solutions/2648900/)_

```java
import java.util.*;

public class Solution2430_MaximumDeletionsOnAString {
    public int deleteString(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2430_MaximumDeletionsOnAStringTest.java`](../../../../../../test/java/leetcode/dp/lc_2430_maximum_deletions_on_a_string/java/Solution2430_MaximumDeletionsOnAStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
