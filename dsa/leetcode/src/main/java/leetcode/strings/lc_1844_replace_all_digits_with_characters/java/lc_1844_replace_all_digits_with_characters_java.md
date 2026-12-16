<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1844 — Replace All Digits with Characters

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1844** | 🟢 Easy | String | [`Solution1844_ReplaceAllDigitsWithCharacters_Approach1.java`](./Solution1844_ReplaceAllDigitsWithCharacters_Approach1.java) · [`Solution1844_ReplaceAllDigitsWithCharacters_Approach2.java`](./Solution1844_ReplaceAllDigitsWithCharacters_Approach2.java) · [`Solution1844_ReplaceAllDigitsWithCharacters_Approach3.java`](./Solution1844_ReplaceAllDigitsWithCharacters_Approach3.java) | [Open Problem](https://leetcode.com/problems/replace-all-digits-with-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `s` that has lowercase English letters in its **even** indices and digits in its **odd** indices.

You must perform an operation `shift(c, x)`, where `c` is a character and `x` is a digit, that returns the `x^th` character after `c`.

  * For example, `shift('a', 5) = 'f'` and `shift('x', 0) = 'x'`.



For every **odd** index `i`, you want to replace the digit `s[i]` with the result of the `shift(s[i-1], s[i])` operation.

Return `s` __ after replacing all digits. It is **guaranteed** that __`shift(s[i-1], s[i])`__ will never exceed __`'z'`.

**Note** that `shift(c, x)` is **not** a preloaded function, but an operation _to be implemented_ as part of the solution.

**Example 1:**
    
    
    **Input:** s = "a1c1e1"
    **Output:** "abcdef"
    **Explanation:** The digits are replaced as follows:
    - s[1] -> shift('a',1) = 'b'
    - s[3] -> shift('c',1) = 'd'
    - s[5] -> shift('e',1) = 'f'

**Example 2:**
    
    
    **Input:** s = "a1b2c3d4e"
    **Output:** "abbdcfdhe"
    **Explanation:** The digits are replaced as follows:
    - s[1] -> shift('a',1) = 'b'
    - s[3] -> shift('b',2) = 'd'
    - s[5] -> shift('c',3) = 'f'
    - s[7] -> shift('d',4) = 'h'

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists only of lowercase English letters and digits.
  * `shift(s[i-1], s[i]) <= 'z'` for all **odd** indices `i`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1844_ReplaceAllDigitsWithCharacters_Approach1.java`](./Solution1844_ReplaceAllDigitsWithCharacters_Approach1.java)

```java
import java.util.*;

public class Solution1844_ReplaceAllDigitsWithCharacters_Approach1 {

    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for (int i = 1; i < arr.length; i += 2) {
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }
        return new String(arr);
    }
}
```

### 💡 Approach 2: ✅ Shift Happens on Every Odd Index | Simple Loop | In Place — [`Solution1844_ReplaceAllDigitsWithCharacters_Approach2.java`](./Solution1844_ReplaceAllDigitsWithCharacters_Approach2.java)

#### 📝 Explanation

The problem is pretty straightforward: for every odd index, replace the digit with the letter before it, shifted by that digit.

**One detail**
The digit is stored as a character, and its code is  ( is ascii code for ). So adding the code of the previous letter and subtracting  gives exactly the code of the shifted letter.

**Complexity**

$$O(n)$$ Time and $$O(n)$$ Space

The loop itself works in place. The $$O(n)$$ space is only for copying the string into something mutable, which is needed in every language where strings are immutable. In C++ the string is mutable, so there it is $$O(1)$$ extra space.

_Explanation source: [original post](https://leetcode.com/problems/replace-all-digits-with-characters/solutions/8644916/)_

```java
import java.util.*;

public class Solution1844_ReplaceAllDigitsWithCharacters_Approach2 {
    public String replaceDigits(String s) {
        char[] a = s.toCharArray();
        for (int i = 1; i < a.length; i += 2)
            a[i] = (char) (a[i] + a[i - 1] - '0');
        return new String(a);
    }
}
```

### 💡 Approach 3: 🔤 Pair‑wise Shift: Turn Digits into Letters in One Pass 🚀 — [`Solution1844_ReplaceAllDigitsWithCharacters_Approach3.java`](./Solution1844_ReplaceAllDigitsWithCharacters_Approach3.java)

#### 📝 Explanation

**Intuition**

Every digit sits right after the letter it must move forward from. So we can treat the string as independent **(letter, digit)** blocks and handle each block in constant time.

**Key Observation: each digit uses the previous…**

Processing the string as independent \(letter, digit\) pairs.

> **Approach**
>
> Iterate `i` over the even positions (`i += 2`).
>
> Append `s[i]` to the answer, then, if a digit follows, compute `shift(s[i], s[i+1])` by adding `s[i+1] - '0'` to the character code and append the result.
>
> The loop builds the final string in one linear pass.

**Correctness** — For each odd index `i` the algorithm writes exactly `shift(s[i-1], s[i])`, and never changes any even‑index character, so the output matches the specification.

**Dry Run**

**Input:** `"a1b2c3d4e"`

- i=0 → pair (a,1) → result = **ab**
- i=2 → pair (b,2) → result = **abbd**
- i=4 → pair (c,3) → result = **abbdcf**
- i=6 → pair (d,4) → result = **abbdcfdh**
- i=8 → letter e → result = **abbdcfdhe**

**Output:** `"abbdcfdhe"`

**Dry‑run on a mixed example**

Step‑by‑step construction for "a1b2c3d4e".

**Resources**

- **Time:** $O(n)$. one pass over the n characters
- **Space:** $O(n)$. output string of size n

**Implementation**

**Takeaways**

When a digit’s meaning depends only on its immediate predecessor, scanning the string in steps of two gives a clean, O(n) solution.

_Explanation source: [original post](https://leetcode.com/problems/replace-all-digits-with-characters/solutions/8646533/)_

```java
import java.util.*;

public class Solution1844_ReplaceAllDigitsWithCharacters_Approach3 {
    public String replaceDigits(String s) {
        StringBuilder result = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i += 2) {
            char letter = s.charAt(i);
            result.append(letter);
            if (i + 1 < s.length()) {
                char digit = s.charAt(i + 1);
                char shifted = (char) (letter + (digit - '0'));
                result.append(shifted);
            }
        }
        return result.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1844_ReplaceAllDigitsWithCharacters_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1844_replace_all_digits_with_characters/java/Solution1844_ReplaceAllDigitsWithCharacters_Approach1Test.java)
- [`Solution1844_ReplaceAllDigitsWithCharacters_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1844_replace_all_digits_with_characters/java/Solution1844_ReplaceAllDigitsWithCharacters_Approach2Test.java)
- [`Solution1844_ReplaceAllDigitsWithCharacters_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1844_replace_all_digits_with_characters/java/Solution1844_ReplaceAllDigitsWithCharacters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
