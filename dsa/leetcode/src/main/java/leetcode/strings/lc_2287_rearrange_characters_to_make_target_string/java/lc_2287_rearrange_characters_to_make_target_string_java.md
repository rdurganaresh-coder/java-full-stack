<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2287 — Rearrange Characters to Make Target String

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2287** | 🟢 Easy | Hash Table, String, Counting | [`Solution2287_RearrangeCharactersToMakeTargetString.java`](./Solution2287_RearrangeCharactersToMakeTargetString.java) | [Open Problem](https://leetcode.com/problems/rearrange-characters-to-make-target-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** strings `s` and `target`. You can take some letters from `s` and rearrange them to form new strings.

Return _the**maximum** number of copies of _`target` _that can be formed by taking letters from_`s` _and rearranging them._

**Example 1:**
    
    
    **Input:** s = "ilovecodingonleetcode", target = "code"
    **Output:** 2
    **Explanation:**
    For the first copy of "code", take the letters at indices 4, 5, 6, and 7.
    For the second copy of "code", take the letters at indices 17, 18, 19, and 20.
    The strings that are formed are "ecod" and "code" which can both be rearranged into "code".
    We can make at most two copies of "code", so we return 2.
    

**Example 2:**
    
    
    **Input:** s = "abcba", target = "abc"
    **Output:** 1
    **Explanation:**
    We can make one copy of "abc" by taking the letters at indices 0, 1, and 2.
    We can make at most one copy of "abc", so we return 1.
    Note that while there is an extra 'a' and 'b' at indices 3 and 4, we cannot reuse the letter 'c' at index 2, so we cannot make a second copy of "abc".
    

**Example 3:**
    
    
    **Input:** s = "abbaccaddaeea", target = "aaaaa"
    **Output:** 1
    **Explanation:**
    We can make one copy of "aaaaa" by taking the letters at indices 0, 3, 6, 9, and 12.
    We can make at most one copy of "aaaaa", so we return 1.
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `1 <= target.length <= 10`
  * `s` and `target` consist of lowercase English letters.



**Note:** This question is the same as [ 1189: Maximum Number of Balloons.](https://leetcode.com/problems/maximum-number-of-balloons/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: Rearrange Characters To Make Target String | O(n + m) Time | 💯% Efficient C++/Java Solution — [`Solution2287_RearrangeCharactersToMakeTargetString.java`](./Solution2287_RearrangeCharactersToMakeTargetString.java)

#### 📝 Explanation

**🧠 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
**To determine how many **times** the **target** string can be formed using characters from **s**, we need to **count** the **frequency** of each character in **both** strings and compare them. The **limiting** factor is the character that **appears** the **least number of times** relative to its **requirement** in **target**.**

**🚀 Approach**

<!-- Describe your approach to solving the problem. -->
1. Use **two fixed-size arrays f1[26] and f2[26]** to store character frequencies for **target** and **s**, respectively.
2. For each character required in **target**, compute how many full **copies** of target can be formed using **s** by dividing **f2[i] / f1[i]**.
3. Track the **minimum** of these values across all required characters.
4. Early **exit** if any required character is **missing** **(cnt == 0)**.

**🕛 Complexity**

- Time complexity: **O(n + m)**
**n = size of f1
m = size of f2**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(1)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**If you understood my code & the approach, please give an upvote as it will really motivate me:)**

_Explanation source: [original post](https://leetcode.com/problems/rearrange-characters-to-make-target-string/solutions/7226448/)_

```java
import java.util.*;

public class Solution2287_RearrangeCharactersToMakeTargetString {
    public int rearrangeCharacters(String s, String target) {
        int[] f1 = new int[26];
        int[] f2 = new int[26];

        for (char ch : target.toCharArray()) f1[ch - 'a']++;
        for (char ch : s.toCharArray()) f2[ch - 'a']++;

        int cnt = Integer.MAX_VALUE;
        for (int i = 0; i < 26; i++) {
            if (f1[i] > 0) {
                cnt = Math.min(cnt , f2[i] / f1[i]);
                if (cnt == 0) break;
            }
        }
        return cnt;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2287_RearrangeCharactersToMakeTargetStringTest.java`](../../../../../../test/java/leetcode/strings/lc_2287_rearrange_characters_to_make_target_string/java/Solution2287_RearrangeCharactersToMakeTargetStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
