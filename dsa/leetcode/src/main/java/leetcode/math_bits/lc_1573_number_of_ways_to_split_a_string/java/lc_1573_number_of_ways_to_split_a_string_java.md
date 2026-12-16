<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1573 — Number of Ways to Split a String

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1573** | 🟡 Medium | Math, String | [`Solution1573_NumberOfWaysToSplitAString.java`](./Solution1573_NumberOfWaysToSplitAString.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-split-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary string `s`, you can split `s` into 3 **non-empty** strings `s1`, `s2`, and `s3` where `s1 + s2 + s3 = s`.

Return the number of ways `s` can be split such that the number of ones is the same in `s1`, `s2`, and `s3`. Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**
    
    
    **Input:** s = "10101"
    **Output:** 4
    **Explanation:** There are four ways to split s in 3 parts where each part contain the same number of letters '1'.
    "1|010|1"
    "1|01|01"
    "10|10|1"
    "10|1|01"
    

**Example 2:**
    
    
    **Input:** s = "1001"
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** s = "0000"
    **Output:** 3
    **Explanation:** There are three ways to split s in 3 parts.
    "0|0|00"
    "0|00|0"
    "00|0|0"
    

**Constraints:**

  * `3 <= s.length <= 10^5`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1573_NumberOfWaysToSplitAString.java`](./Solution1573_NumberOfWaysToSplitAString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

----

We have three different scenarios.

`scenarios_1:` If the total number of ones in the input string is not the multiple of three, there is no way we can cut the string into three blocks with an equal number of ones. `=> Count the total number of the 1s, if not divisible by 3, then return 0;`

`scenarios_2:` If give input string are all zeros, it doesn\'t matter how you want to cut, and each block will have the same number of ones. In other words, the number of ones equals zero in each block. Therefore, the total number of ways to cut the input string is `(n - 2) + (n - 3) + ... + 2 + 1 = (n - 2) * (n - 1) / 2`. (Please reference the proof from @rock explanation).

`scenarios_3:` This is a more general situation. First, think about it, in order to cut the input string to three parts, we need only two cuts, so we can get three blocks. Let\'s say these three blocks are `b1, b2, b3`. Now, we want the number of ones to be equal for all three blocks and the number of ones we need for each block is `total number of ones / 3`. The questions now become where we need to do our cut, remember we need to only two cuts to make three blocks, so we need to decide where we need to do our first cut, and where we can do our second cut, with all of these we can know our final answer.

Starts from begin of the input string, we can not cut until the number of ones in the substring is less than `total number of ones / 3`. If the number of ones in the substring is equal to `total number of ones / 3`, then that is our place to do the first cut. For example, we have an input string 100100010100110. The number of ones for each block will be `total number of ones / 3 = 6 / 3 = 2`. The first cut place can be either after index `3,4,5 and 6` because of those substrings `( substring(0, 4), substring(0, 5), substring(0, 6), substring(0, 7)` will have the same number of ones, which is `2` and the number of ways to cut at first place is `4` (see diagram below).

**Our first block (b1) could be either one of them below:**

After, we know about our first places to cut the input string, we need to know the second place to cut. When it comes to the second block, the number of ones we want are `the number of ones in the first block + the number of ones in the second block = 1s in b1 + 1s in b2.` Based on the example above, `1s in b1 + 1s in b2 = 2 + 2 = 4`, since the ones between blocks are equal, we can also simply do `2 * (number of ones each block) = 2 * 2 = 4`. Therefore, we need to find the substring with the total number of ones is equal to `4`. Those substrings are `substring(0, 10), substring(0, 11), substring(0, 12)` and our second cut places can be either after index `9, 10, 11` and the number of ways to cut at second place is `3`. (see diagram below)

Finally, after two cuts, we got our `3 blocks` and we have known all the places we can do these two cuts, so we can calculate the total ways of cutting are `number of ways to cut at first place x number of ways to cut at second place = 4 x 3 = 12`.

**Follow up question**
`Return number of ways split input string s into N non-empty strings, each string has an equal number of ones. (2 < N < length of input string)`

Thinking:
In order to have `N` substrings, we need to cut input string `N - 1` times, so we will have `N - 1` blocks. Then, we have `b1, b2, b3, b4, ... ...b(n-1)`. Each of the blocks needs to have `number of ones = total number of ones / N`. And let\'s assume the number of ways to split string for each cut is `Wi`, so the total number of ways to cut will be `W1 x W2 x W3 x ... ...x Wn-1`. I didn\'t code this yet. I think you guys are smart enough to get an answer.

----

1. Count the total number of the  `1`s, if not divisible by `3`, then return `0`;
2. If the count is `0`, then we can choose 1st `0` as our 1st cut, correspondingly, the 2nd cut between the other `2` non-empty subarrays will have `n - 2` options, where `n = s.length()`; Similarly, we can also choose  2nd `0` as 1st cut, then we have `n - 3` options for the 2nd cut, ..., etc, totally, the result is `(n - 2) + (n - 3) + ... + 2 + 1 = (n - 2) * (n - 1) / 2`;
3. Otherwise, traverse the input array: count the `1`s again, if the count reaches the `1 / 3` of the totoal number of `1`s, we begin to accumulate the number of the ways of the 1st cut, until the count is greater than `1 / 3 * total ones`; when the count reaches the `2 / 3` of the total number of the `1`s, start to accumulate the number of the ways of the 2nd cut, until the count is greater than `2 / 3 * total ones`;
4. Multification of the numbers of the ways of 1st and 2nd cuts is the result..

**Analysis:**

Two Pass.

Time: O(n), space: O(1), where n = s.length().

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-split-a-string/solutions/830455/)_

```java
import java.util.*;

public class Solution1573_NumberOfWaysToSplitAString {
    public int numWays(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1573_NumberOfWaysToSplitAStringTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1573_number_of_ways_to_split_a_string/java/Solution1573_NumberOfWaysToSplitAStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
