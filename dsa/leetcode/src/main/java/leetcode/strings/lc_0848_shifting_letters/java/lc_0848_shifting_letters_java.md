<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #848 — Shifting Letters

### *Strings · Array, String, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#848** | 🟡 Medium | Array, String, Prefix Sum | [`Solution0848_ShiftingLetters_Approach1.java`](./Solution0848_ShiftingLetters_Approach1.java) · [`Solution0848_ShiftingLetters_Approach2.java`](./Solution0848_ShiftingLetters_Approach2.java) · [`Solution0848_ShiftingLetters_Approach3.java`](./Solution0848_ShiftingLetters_Approach3.java) | [Open Problem](https://leetcode.com/problems/shifting-letters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` of lowercase English letters and an integer array `shifts` of the same length.

Call the `shift()` of a letter, the next letter in the alphabet, (wrapping around so that `'z'` becomes `'a'`).

  * For example, `shift('a') = 'b'`, `shift('t') = 'u'`, and `shift('z') = 'a'`.



Now for each `shifts[i] = x`, we want to shift the first `i + 1` letters of `s`, `x` times.

Return _the final string after all such shifts to s are applied_.

**Example 1:**
    
    
    **Input:** s = "abc", shifts = [3,5,9]
    **Output:** "rpl"
    **Explanation:** We start with "abc".
    After shifting the first 1 letters of s by 3, we have "dbc".
    After shifting the first 2 letters of s by 5, we have "igc".
    After shifting the first 3 letters of s by 9, we have "rpl", the answer.
    

**Example 2:**
    
    
    **Input:** s = "aaa", shifts = [1,2,3]
    **Output:** "gfd"
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of lowercase English letters.
  * `shifts.length == s.length`
  * `0 <= shifts[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0848_ShiftingLetters_Approach1.java`](./Solution0848_ShiftingLetters_Approach1.java)

```java
import java.util.*;

public class Solution0848_ShiftingLetters_Approach1 {
    public String shiftingLetters(String S, int[] shifts) {
        StringBuilder ans = new StringBuilder();
        int X = 0;
        for (int shift: shifts)
            X = (X + shift) % 26;

        for (int i = 0; i < S.length(); ++i) {
            int index = S.charAt(i) - 'a';
            ans.append((char) ((index + X) % 26 + 97));
            X = Math.floorMod(X - shifts[i], 26);
        }

        return ans.toString();
    }
}
```

### 💡 Approach 2: ✅[2-lines Single loop]✅ SUPER SIMPLE CODE🗝️| BEATS 100%⚡🍨(all💯) w EXPLANATION — [`Solution0848_ShiftingLetters_Approach2.java`](./Solution0848_ShiftingLetters_Approach2.java)

#### 📝 Explanation

**Intuition**

We are given a string `s` and a vector `shifts`. The goal is to shift each character of the string `s` by a cumulative sum of the corresponding shifts, starting from the rightmost character. The sum of shifts for each character is accumulated and then applied to the character, ensuring that the result stays within the bounds of lowercase letters.

**Approach**

1. Initialize a variable `maxi` to store the cumulative shift sum.
2. Iterate through the `shifts` vector from the last index to the first.
    - For each character at index `i` in `s`, add `shifts[i]` to `maxi`.
    - Modify `s[i]` by shifting it by `maxi` positions, ensuring the result stays within the lowercase letters (`'a'` to `'z'`) using modulo 26.
3. Return the modified string `s`.

**Complexity**

- **Time Complexity**:
  - Iterating through the `shifts` vector takes O(n) time, where `n` is the size of the `shifts` vector.
  - For each iteration, applying the shift to the character involves constant-time operations.
  - Overall: **O(n)**.

- **Space Complexity**:
  - We only use a few extra variables (`maxi`), and no additional space is used beyond modifying the string `s` in place.
  - Overall: **O(1)**.

**Code**:

**Example**

Imagine we’re shifting `'b'` with a cumulative shift of 28:
1. `'b' - 'a' = 1` (numeric position of `'b'`).
2. Add the shift: `1 + 28 = 29`.
3. Wrap around the alphabet: `29 % 26 = 3`.
4. Convert back to a character: `'a' + 3 = 'd'`.

Result: `'b'` shifts to `'d'`. This process handles all edge cases, like wrapping past `'z'`.

---
(HAVEN'T GIVEN SOLUTION EXACTLY THIS WAY FOR OTHER LANGUAGES, THIS TIME , anyway ill share code thats almost 100% efficient)
OTHER LANGUAGES HAVE DIFFERENT WAY OF HANDLING ASCII , SO KEEP THAT IN MIND WHILE YOU IMPLEMENT THIS CODE IN YOUR LANGUAGE <3

```

_Explanation source: [original post](https://leetcode.com/problems/shifting-letters/solutions/6313868/)_

```java
import java.util.*;

public class Solution0848_ShiftingLetters_Approach2 {
    public String shiftingLetters(String s, int[] shifts) {
        long maxi = 0;
        char[] chars = s.toCharArray();
        for (int i = shifts.length - 1; i >= 0; i--) {
            maxi += shifts[i];
            chars[i] = (char) ('a' + (chars[i] - 'a' + maxi) % 26);
        }
        return new String(chars);
    }
}
```

### 💡 Approach 3: Beats 98.71% — [`Solution0848_ShiftingLetters_Approach3.java`](./Solution0848_ShiftingLetters_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/shifting-letters/solutions/6234409/)_

```java
import java.util.*;

public class Solution0848_ShiftingLetters_Approach3 {
    public String shiftingLetters(String s, int[] shifts) {
        char[] c=s.toCharArray();
        int sum=0;
       
        for(int i=c.length-1;i>=0;i--){
            sum=(sum+shifts[i])%26;
             c[i]=(char)('a'+((sum+c[i]-'a')%26));
        }
        return new String(c);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0848_ShiftingLetters_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0848_shifting_letters/java/Solution0848_ShiftingLetters_Approach1Test.java)
- [`Solution0848_ShiftingLetters_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0848_shifting_letters/java/Solution0848_ShiftingLetters_Approach2Test.java)
- [`Solution0848_ShiftingLetters_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0848_shifting_letters/java/Solution0848_ShiftingLetters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
