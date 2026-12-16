<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2223 — Sum of Scores of Built Strings

### *Binary Search · String, Binary Search, Rolling Hash, Suffix Array, String Matching, Hash Function, Z Algorithm, Knuth–Morris–Pratt Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2223** | 🔴 Hard | String, Binary Search, Rolling Hash, Suffix Array, String Matching, Hash Function, Z Algorithm, Knuth–Morris–Pratt Algorithm | [`Solution2223_SumOfScoresOfBuiltStrings_Approach1.java`](./Solution2223_SumOfScoresOfBuiltStrings_Approach1.java) · [`Solution2223_SumOfScoresOfBuiltStrings_Approach2.java`](./Solution2223_SumOfScoresOfBuiltStrings_Approach2.java) | [Open Problem](https://leetcode.com/problems/sum-of-scores-of-built-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are **building** a string `s` of length `n` **one** character at a time, **prepending** each new character to the **front** of the string. The strings are labeled from `1` to `n`, where the string with length `i` is labeled `s_i`.

  * For example, for `s = "abaca"`, `s_1 == "a"`, `s_2 == "ca"`, `s_3 == "aca"`, etc.



The **score** of `s_i` is the length of the **longest common prefix** between `s_i` and `s_n` (Note that `s == s_n`).

Given the final string `s`, return _the**sum** of the **score** of every _`s_i`.

**Example 1:**
    
    
    **Input:** s = "babab"
    **Output:** 9
    **Explanation:**
    For s_1 == "b", the longest common prefix is "b" which has a score of 1.
    For s_2 == "ab", there is no common prefix so the score is 0.
    For s_3 == "bab", the longest common prefix is "bab" which has a score of 3.
    For s_4 == "abab", there is no common prefix so the score is 0.
    For s_5 == "babab", the longest common prefix is "babab" which has a score of 5.
    The sum of the scores is 1 + 0 + 3 + 0 + 5 = 9, so we return 9.

**Example 2:**
    
    
    **Input:** s = "azbazbzaz"
    **Output:** 14
    **Explanation:** 
    For s_2 == "az", the longest common prefix is "az" which has a score of 2.
    For s_6 == "azbzaz", the longest common prefix is "azb" which has a score of 3.
    For s_9 == "azbazbzaz", the longest common prefix is "azbazbzaz" which has a score of 9.
    For all other s_i, the score is 0.
    The sum of the scores is 2 + 3 + 9 = 14, so we return 14.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: KMP-based solution O(n) time/space with detailed explanation — [`Solution2223_SumOfScoresOfBuiltStrings_Approach1.java`](./Solution2223_SumOfScoresOfBuiltStrings_Approach1.java)

#### 📝 Explanation

**Intuition**

Basically we can re-phrase the task to count sum length of all prefixes that are also suffixes. KMP algorithm computes longest suffix-prefix table and is often used for searching a pattern in the text.

**Approach**

Building the table is standart, I will not focus on how to do it. Let's examine how we can use computed table to get the sum of all suffixes:

how to read the table:
here, lets say at index 4 (character 'b') `lps(4) = 3`. This means that text ending at position 4 has a prefix of length 3 that is also a suffix (first 3 characters and last 3 characters = "bab").

How can this be used?
If `lps(i) > 0` this means that prefix at position `i` should be counted into the result, but how many times?
For example `lps(3) = 2` whoch means "ba" is a prefix and a suffix of text "baba" but it is not a prefix of the whole text "babab", so we cant just take the sum of `lps` values.

Instead, let `dp` note how many times each character will be in "matching" prefix. For example: `text[4]` is 'b' which is part of matching prefix "bab" and also "b". Since we add length of all prefixes we basically need to count how many times each character in a matching prefix is "encountered". In our example 'b' will be counted twice.
Let's look at `lps(i) = val` - this means that last time we saw a character `text[i]` at position `val-1` (`val` is length of prefix, take minus one to get to the actual index in text). In our example `lps(4) = 3` => last time we saw `text[i]` ('b') was at `text[2]`.
How do we calculate `dp[i]`? If `lps(i)` is 0 - there is no match at `i`, so `dp[i]` is also 0. What if `lps[i] = val` ? This means we need to look at the previous position where we encountered the same character, check how many times it was counted and add one more time. Why? because if `dp[lps[i] - 1] == X` it means we already had X prefix matches and now we got a new one. So we have `dp[i] = lps[i] == 0 ? 0: dp[lps[i] - 1] + 1`.

Example:
 `text(4) == b`
last time `b` was part of the prefix at index `2`. `dp[2] == 1` which means that it was already counted as part of `bab` (last 3 characters). Now it should also be counted as prefix `b` (last character only).

Note: I start building `dp` with index `1` because the string will always be match to itself (suffix == prefix == text). This is the reason why i initially set `long res = s.length()`. You can set `res=0` and start counting with `0` index, but then you need to use `dp[i] = lps[i] == 1 ? 1: dp[lps[i] - 1] + 1` to make sure the "full text" match is also acounted for.

**Complexity**

 O(n) time/space: time is linear because we do 2 iterations 0 to len: to build `lps` table and to build `dp`. Space linear because we use 2 extra arrays of len.

_Explanation source: [original post](https://leetcode.com/problems/sum-of-scores-of-built-strings/solutions/7557049/)_

```java
import java.util.*;

public class Solution2223_SumOfScoresOfBuiltStrings_Approach1 {

    public long sumScores(String s) {
        int n = s.length();
        long res = n;
        int[] lps = computeLPSArray(s);
        //System.out.println(Arrays.toString(lps));
        int[] dp = new int[n];
        for (int i = 1; i < n; i++) {
            dp[i] = lps[i] == 0 ? 0: dp[lps[i] - 1] + 1;
            res += dp[i];
        }
        //System.out.println(Arrays.toString(dp));
        return res;
    }

    // look KMP algorithm for text searching
    private int[] computeLPSArray(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0)
                    len = lps[len - 1];
                else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }
}
```

### 💡 Approach 2: Sum of Scores of Built Strings — [`Solution2223_SumOfScoresOfBuiltStrings_Approach2.java`](./Solution2223_SumOfScoresOfBuiltStrings_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/sum-of-scores-of-built-strings/solutions/8432246/)_

```java
import java.util.*;

public class Solution2223_SumOfScoresOfBuiltStrings_Approach2 {
    public long sumScores(String s) {
        int n = s.length();
        int[] z = new int[n];

        int left = 0, right = 0;

        for (int i = 1; i < n; i++) {
            if (i <= right) {
                z[i] = Math.min(right - i + 1, z[i - left]);
            }

            while (i + z[i] < n && s.charAt(z[i]) == s.charAt(i + z[i])) {
                z[i]++;
            }

            if (i + z[i] - 1 > right) {
                left = i;
                right = i + z[i] - 1;
            }
        }

        long result = n; // for full string
        for (int val : z) {
            result += val;
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2223_SumOfScoresOfBuiltStrings_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2223_sum_of_scores_of_built_strings/java/Solution2223_SumOfScoresOfBuiltStrings_Approach1Test.java)
- [`Solution2223_SumOfScoresOfBuiltStrings_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2223_sum_of_scores_of_built_strings/java/Solution2223_SumOfScoresOfBuiltStrings_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
