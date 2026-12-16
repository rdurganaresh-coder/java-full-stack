<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #392 — Is Subsequence

### *Dynamic Programming · Two Pointers, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#392** | 🟢 Easy | Two Pointers, String, Dynamic Programming | [`Solution0392_IsSubsequence_Approach1.java`](./Solution0392_IsSubsequence_Approach1.java) · [`Solution0392_IsSubsequence_Approach2.java`](./Solution0392_IsSubsequence_Approach2.java) | [Open Problem](https://leetcode.com/problems/is-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `t`, return `true` _if_`s` _is a**subsequence** of _`t` _, or_`false` _otherwise_.

A **subsequence** of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., `"ace"` is a subsequence of `"_a_ b _c_ d _e_ "` while `"aec"` is not).

**Example 1:**
    
    
    **Input:** s = "abc", t = "ahbgdc"
    **Output:** true
    

**Example 2:**
    
    
    **Input:** s = "axc", t = "ahbgdc"
    **Output:** false
    

**Constraints:**

  * `0 <= s.length <= 100`
  * `0 <= t.length <= 10^4`
  * `s` and `t` consist only of lowercase English letters.



**Follow up:** Suppose there are lots of incoming `s`, say `s_1, s_2, ..., s_k` where `k >= 10^9`, and you want to check one by one to see if `t` has its subsequence. In this scenario, how would you change your code?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Two Pointer Solution — [`Solution0392_IsSubsequence_Approach1.java`](./Solution0392_IsSubsequence_Approach1.java)

#### 📝 Explanation

**Intuition**

Check both strings one by one.

---

**Solution Video**

In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!

**[⭐️ Is Subsequence video is available from here](https://youtu.be/2FYJxatZnxE)**

■ Timeline
`0:00` Read the question of Is Subsequence
`1:26` Explain a basic idea to solve Is Subsequence
`4:04` Coding
`5:28` Time Complexity & Space Complexity

Thank you for your support!

---

**Approach**

**How I think about a solution:**

Simply, all we have to do is just to count characters for each string `s` and `t` and check if `t` has all characters of `s`, but problem is there is an order to find the characters.

In this case, we need to find `a` in `t` at first. The next character we must find is `b` at the position after `a`, the last character is `c` at the position after `b`. That is kind of a challenging part of this question. It might be tough to use simple `HashMap` or `Set` because they don't have order of data.

That's why I just started thinking it with a very simple example like this.

In this case, if we check each character one by one in the both strings from beginning, we can return `true` and this simple example gave me a hint to solve this question.

I realized that if I have the same index number as length of `s` after I iterate though all characters, I can prove that I have subsequence in `t`.

To prove that, I also check a simple `false` case like this.

In this case, when I iterate thorugh both strings from beginning, I stopped at index `2` in `s` which means I didn't find the last character `c` in `t`, so this is a `false` case because `index number for s(2)` is not equal to `length of s(3)`. I couldn't get to `the last position of s`.

`The last position` means `the last index number + 1` because index usually starts from `0` and counting length of string starts from `1`.

From my thought process above, I tried to iterate thorough both strings from beginning at the same time.

Let's recap what I said with this example.

The first target is `a`. Luckily, the first character of `t` is also `a`.

Then, the next target is `b` but the next character of `t` is `h`, so now

The next character of `t` is `b`, I found `b` in `t`.

The next and next next character in `t` are `g` and `d`, so just increment `t index` from `3` to `5`.

Finally, I reached the last character in `t` and found `c`

After the process, all I have to do is just to check if `s index(3)` is equal to `length of s(3)`.

That's how I think about my solution. Let's see a real algorithm below.

**Algorithm Overview:**

1. Initialize two pointers, `sp` and `tp`, to 0 to represent the starting positions of the strings `s` and `t` respectively.
2. Iterate through the characters of both strings `s` and `t`, comparing characters at the corresponding positions.
3. If a matching character is found, move the pointer in `s` forward.
4. Always move the pointer in `t` forward.
5. Check if all characters in `s` have been matched in `t`.
6. Return `True` if `s` is a subsequence of `t`, `False` otherwise.

**Detailed Explanation:**

1. Set `sp` and `tp` to 0, indicating the starting positions of `s` and `t` respectively.

2. Iterate through the characters of `s` and `t` using a while loop until either all characters in `s` have been matched or we reach the end of `t`.

   a. Check if the characters at `sp` in `s` and `tp` in `t` are equal.

   b. If they are equal, increment `sp` to move to the next character in `s`.

   c. Always increment `tp` to move forward in `t`.

3. After the loop, check if all characters in `s` have been matched. If `sp` is equal to the length of `s`, then `s` is a subsequence of `t`.

   a. Return `True` if `s` is a subsequence of `t`.

   b. Return `False` if `s` is not a subsequence of `t`.

---

**Complexity**

- Time complexity: O(n)
`n` is longer length of input string (`s` or `t`).

- Space complexity: O(1)

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

_Explanation source: [original post](https://leetcode.com/problems/is-subsequence/solutions/6743977/)_

```java
import java.util.*;

public class Solution0392_IsSubsequence_Approach1 {
    public boolean isSubsequence(String s, String t) {
        int sp = 0;
        int tp = 0;

        while (sp < s.length() && tp < t.length()) {
            if (s.charAt(sp) == t.charAt(tp)) {
                sp++;
            }
            tp++;
        }

        return sp == s.length();        
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0392_IsSubsequence_Approach2.java`](./Solution0392_IsSubsequence_Approach2.java)

```java
import java.util.*;

public class Solution0392_IsSubsequence_Approach2 {
    public boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i += 1;
            }
            j += 1;
        }
        if (i == s.length()) {
            return true; 
        } else {
            return false;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0392_IsSubsequence_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0392_is_subsequence/java/Solution0392_IsSubsequence_Approach1Test.java)
- [`Solution0392_IsSubsequence_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0392_is_subsequence/java/Solution0392_IsSubsequence_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
