<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1759 — Count Number of Homogenous Substrings

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1759** | 🟡 Medium | Math, String | [`Solution1759_CountNumberOfHomogenousSubstrings.java`](./Solution1759_CountNumberOfHomogenousSubstrings.java) | [Open Problem](https://leetcode.com/problems/count-number-of-homogenous-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return _the number of**homogenous** substrings of _`s` _._ Since the answer may be too large, return it **modulo** `10^9 + 7`.

A string is **homogenous** if all the characters of the string are the same.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "abbcccaa"
    **Output:** 13
    **Explanation:** The homogenous substrings are listed as below:
    "a"   appears 3 times.
    "aa"  appears 1 time.
    "b"   appears 2 times.
    "bb"  appears 1 time.
    "c"   appears 3 times.
    "cc"  appears 2 times.
    "ccc" appears 1 time.
    3 + 1 + 2 + 1 + 3 + 2 + 1 = 13.

**Example 2:**
    
    
    **Input:** s = "xy"
    **Output:** 2
    **Explanation:** The homogenous substrings are "x" and "y".

**Example 3:**
    
    
    **Input:** s = "zzzzz"
    **Output:** 15
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1759_CountNumberOfHomogenousSubstrings.java`](./Solution1759_CountNumberOfHomogenousSubstrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Use two pointers to get length of substring

---

**Solution Video**

\u25A0 Timeline of the video

`0:04` Let\'s find a solution pattern
`1:38` A key point to solve Count Number of Homogenous Substrings
`2:20` Demonstrate how it works with all the same characters
`4:55` What if we find different characters
`7:13` Coding
`8:21` Time Complexity and Space Complexity

**\u2B50\uFE0F\u2B50\uFE0F Don\'t forget to subscribe to my channel! \u2B50\uFE0F\u2B50\uFE0F**

My first goal is 10,000 (It\'s far from done \uD83D\uDE05)
Thank you for your support!

\u3010Updated\u3011

---

**Approach**

**How we think about a solution**

Seems like we have a lot of patterns, so when I feel that, I usually think about output with small input.

Seems like we have a solution pattern.

---

\u2B50\uFE0F Points

Every time we find the same character, we can accumulate `current length of substring` to `ouput`. We will add the numbers from bottom to top (1 + 2 + 3 + 4 + 5) because when we iterate through the input string, length of substring start from minimum to maximum. We use two pointers for length of subtring. Let\'s say `left` and `right`

They are the same output.

- How can you calculate length of substring?

Simply

Why + 1?

That\'s because `left` and `right` are index number, when both indices are `0`, they are pointing `a`.

That\'s wrong. We find single `a`. That\'s why we need to add `+1`.

**How it works**

**What if we find a different character?**

When we find the different character, we know that the differnt character is the first new character.

In that case,

---

\u2B50\uFE0F Points

- We cannot accumulate previous length of subtring anymore, so update `left` with `right`, then we can make a new start from current place

- Add `+1` to current output before we go to the next iteration, because the character is the first character, we know that when we have only one character, output should be `1`.

---

**How it works**

Then we find a different character. `a` vs `b`

We will make a new start from index `2`, so update `left` with `right`.

Easy! \uD83D\uDE04
Let\'s see a real algorithm!

---

**Algorithm Overview**

Use two pointers to get length of substring, then we will accumulate the length if we find the same characters. If not, we can make a new start.

Let\'s break it down into more detailed steps:

**Detailed Explanation**

1. Initialize `left` and `res` to 0.

2. Start a loop that iterates through each character in the input string `s`.

3. Check if the character at index `left` is equal to the character at index `right`.

4. If the characters are the same:
   - Increment the result `res` by the length of the current substring, which is `right - left + 1`. This accounts for substrings where all characters are the same.

5. If the characters are different:
   - Increment the result `res` by 1 to account for the single character substring.
   - Update the `left` index to the `right` index to start a new substring.

6. Repeat steps 3 to 5 for all characters in the input string.

7. After the loop is completed, return the result `res` modulo `(10^9 + 7)`.

This algorithm essentially counts the length of consecutive substrings with the same characters within the input string and returns the result modulo `(10^9 + 7)`.

---

**Complexity**

- Time complexity: $$O(n)$$
We iterate through all characters one by one.

- Space complexity: $$O(1)$$
We don\'t use extra data structure.

---

Thank you for reading my post.

\u25A0 Twitter
https://twitter.com/CodingNinjaAZ

**My next daily coding challenge post and video.**

post
https://leetcode.com/problems/restore-the-array-from-adjacent-pairs/solutions/4271506/video-give-me-5-minutes-on-time-and-space-how-we-think-about-a-solution/

video

\u25A0 Timeline of the video

`0:04` A key point to solve this question
`1:09` How do you know adjacent number of each number?
`2:33` Demonstrate how it works
`6:07` Coding
`9:07` Time Complexity and Space Complexity

**My previous daily coding challenge post and video.**

post
https://leetcode.com/problems/eliminate-maximum-number-of-monsters/solutions/4259212/video-give-me-10-minutes-on-solution-how-we-think-about-a-solution/

video

\u25A0 Timeline of the video

`0:04` How we can calculate x and y distances
`0:55` We need to consider 2 cases and explain what if start and finish cell are the same position
`2:20` Explain case 2, what if start and finish cell are different positions
`4:53` Coding
`6:18` Time Complexity and Space Complexity

_Explanation source: [original post](https://leetcode.com/problems/count-number-of-homogenous-substrings/solutions/4266765/)_

```java
import java.util.*;

public class Solution1759_CountNumberOfHomogenousSubstrings {
    public int countHomogenous(String s) {
        int ans = 0;
        int currStreak = 0;
        int MOD = (int) 1e9 + 7;
        
        for (int i = 0; i < s.length(); i++) {
            if (i == 0 || s.charAt(i) == s.charAt(i - 1)) {
                currStreak++;
            } else {
                currStreak = 1;
            }
            
            ans = (ans + currStreak) % MOD;
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1759_CountNumberOfHomogenousSubstringsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1759_count_number_of_homogenous_substrings/java/Solution1759_CountNumberOfHomogenousSubstringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
