<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3029 — Minimum Time to Revert Word to Initial State I

### *Strings · String, Rolling Hash, String Matching, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3029** | 🟡 Medium | String, Rolling Hash, String Matching, Hash Function | [`Solution3029_MinimumTimeToRevertWordToInitialStateI.java`](./Solution3029_MinimumTimeToRevertWordToInitialStateI.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-revert-word-to-initial-state-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `word` and an integer `k`.

At every second, you must perform the following operations:

  * Remove the first `k` characters of `word`.
  * Add any `k` characters to the end of `word`.



**Note** that you do not necessarily need to add the same characters that you removed. However, you must perform **both** operations at every second.

Return _the**minimum** time greater than zero required for_ `word` _to revert to its**initial** state_.

**Example 1:**
    
    
    **Input:** word = "abacaba", k = 3
    **Output:** 2
    **Explanation:** At the 1st second, we remove characters "aba" from the prefix of word, and add characters "bac" to the end of word. Thus, word becomes equal to "cababac".
    At the 2nd second, we remove characters "cab" from the prefix of word, and add "aba" to the end of word. Thus, word becomes equal to "abacaba" and reverts to its initial state.
    It can be shown that 2 seconds is the minimum time greater than zero required for word to revert to its initial state.
    

**Example 2:**
    
    
    **Input:** word = "abacaba", k = 4
    **Output:** 1
    **Explanation:** At the 1st second, we remove characters "abac" from the prefix of word, and add characters "caba" to the end of word. Thus, word becomes equal to "abacaba" and reverts to its initial state.
    It can be shown that 1 second is the minimum time greater than zero required for word to revert to its initial state.
    

**Example 3:**
    
    
    **Input:** word = "abcbabcd", k = 2
    **Output:** 4
    **Explanation:** At every second, we will remove the first 2 characters of word, and add the same characters to the end of word.
    After 4 seconds, word becomes equal to "abcbabcd" and reverts to its initial state.
    It can be shown that 4 seconds is the minimum time greater than zero required for word to revert to its initial state.
    

**Constraints:**

  * `1 <= word.length <= 50 `
  * `1 <= k <= word.length`
  * `word` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3029_MinimumTimeToRevertWordToInitialStateI.java`](./Solution3029_MinimumTimeToRevertWordToInitialStateI.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Use [KMP](https://www.google.com/search?q=kmp),
to find out all the prefix string ending at `s[n - 1]`.
<br>

**Explanation**

We want to find the the minimum time to revert word,
so we check with the longest prefix ending at `s[n - 1]`.

Assume the length is `v`,
we check if `(n - v) % k == 0`,
if so it means we can meet this case after some operation.

For example `s = "abcdxxxxabcd", k = 4`
`v = 4` for "abcd".
If `k = 4` we can make abcd + xxxx + xxxx.
If `k = 3` we can\'t, and it will be xxabcd + xxx + xxx, then bcd + xxx + xxx + xxx.

If `(n - v) % k > 0`,
we continue to check next longest prefix `v = kmp[v]` based on kmp algo.
We continue doing this process until `(n - v) % k == 0` or `v = 0`.

Finally we return upper rounded integer of `(n - v) / k`
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

**Python 1-line**
Time `O(n^2)`

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-revert-word-to-initial-state-i/solutions/4674068/)_

```java
import java.util.*;

public class Solution3029_MinimumTimeToRevertWordToInitialStateI {
    public int minimumTimeToInitialState(String word, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3029_MinimumTimeToRevertWordToInitialStateITest.java`](../../../../../../test/java/leetcode/strings/lc_3029_minimum_time_to_revert_word_to_initial_state_i/java/Solution3029_MinimumTimeToRevertWordToInitialStateITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
