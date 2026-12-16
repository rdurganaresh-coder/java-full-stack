<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3136 — Valid Word

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3136** | 🟢 Easy | String | [`Solution3136_ValidWord_Approach1.java`](./Solution3136_ValidWord_Approach1.java) · [`Solution3136_ValidWord_Approach2.java`](./Solution3136_ValidWord_Approach2.java) · [`Solution3136_ValidWord_Approach3.java`](./Solution3136_ValidWord_Approach3.java) | [Open Problem](https://leetcode.com/problems/valid-word/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A word is considered **valid** if:

  * It contains a **minimum** of 3 characters.
  * It contains only digits (0-9), and English letters (uppercase and lowercase).
  * It includes **at least** one **vowel**.
  * It includes **at least** one **consonant**.



You are given a string `word`.

Return `true` if `word` is valid, otherwise, return `false`.

**Notes:**

  * `'a'`, `'e'`, `'i'`, `'o'`, `'u'`, and their uppercases are **vowels**.
  * A **consonant** is an English letter that is not a vowel.



**Example 1:**

**Input:** word = "234Adas"

**Output:** true

**Explanation:**

This word satisfies the conditions.

**Example 2:**

**Input:** word = "b3"

**Output:** false

**Explanation:**

The length of this word is fewer than 3, and does not have a vowel.

**Example 3:**

**Input:** word = "a3$e"

**Output:** false

**Explanation:**

This word contains a `'$'` character and does not have a consonant.

**Constraints:**

  * `1 <= word.length <= 20`
  * `word` consists of English uppercase and lowercase letters, digits, `'@'`, `'#'`, and `'$'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3136_ValidWord_Approach1.java`](./Solution3136_ValidWord_Approach1.java)

```java
import java.util.*;

public class Solution3136_ValidWord_Approach1 {

    public boolean isValid(String word) {
        if (word.length() < 3) {
            return false;
        }
        boolean hasVowel = false;
        boolean hasConsonant = false;
        for (char c : word.toCharArray()) {
            if (Character.isLetter(c)) {
                char ch = Character.toLowerCase(c);
                if (
                    ch == 'a' ||
                    ch == 'e' ||
                    ch == 'i' ||
                    ch == 'o' ||
                    ch == 'u'
                ) {
                    hasVowel = true;
                } else {
                    hasConsonant = true;
                }
            } else if (!Character.isDigit(c)) {
                return false;
            }
        }
        return hasVowel && hasConsonant;
    }
}
```

### 💡 Approach 2: Regular Expressions  || Beats 100% — [`Solution3136_ValidWord_Approach2.java`](./Solution3136_ValidWord_Approach2.java)

#### 📝 Explanation

Regular Expressions || NO REGEX  || INPUT VALIDATION FULL EXPLANATION || Beats 100%

The Problem asks us to $\color{PINK}\textbf{VALIDATE}$ the given string $\color{orange}\textbf{IF}$:
- It's an $\color{violet}\text{ALPHANUMERIC}.$
- Contains at least $\color{lightgreen}\text{one (1) VOWEL}$ and $\color{orange}\text{one (1) CONSONANT}$.
-  and the whole string is least $\color{cyan}\text{three (3) characters}$

**Let's examine the solution:**

Input validation is one of the $\color{violet}\text{MAIN USE CASES}$ of Regex.

$\color{cyan}\textbf{REGEX EXPLANATION}$

<div align='center'>

</div>

Many websites uses input validation, so it's no surprise JavaScript can utilize regex natively, and write in a single elegant line:

For Android and iOS:

---

$\text{Time Complexity:}~O(n)$
$\text{Space Complexity:}~O(1)~for~most~languages$

---

$\color{cyan}\textbf{NON-REGEX SOLUTION}$

>This is actually pretty straight forward, we literally just simulate exactly what the problem asks.

---

LET'S MAKE IT A ***BIT*** FASTER using BITMASKING:

---

$\text{Time Complexity:}~O(n)$
$\text{Space Complexity:}~O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/valid-word/solutions/6955054/)_

```java
import java.util.*;

public class Solution3136_ValidWord_Approach2 {
    public boolean isValid(String word) {
		return word.matches("(?i)(?=^.*[b-df-hj-np-tv-z])(?=.*[aieou])^[a-z0-9]{3,}$");
    }
}
```

### 💡 Approach 3: Easiest Solution  — [`Solution3136_ValidWord_Approach3.java`](./Solution3136_ValidWord_Approach3.java)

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

_Explanation source: [original post](https://leetcode.com/problems/valid-word/solutions/6961680/)_

```java
import java.util.*;

public class Solution3136_ValidWord_Approach3 {
    public boolean isValid(String s) {
        int n = s.length();
        if (n < 3) {
            return false;
        }

        int vowels = 0;
        int consonants = 0;

        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                if ("aeiouAEIOU".indexOf(c) != -1) {
                    vowels++;
                } else {
                    consonants++;
                }
            } else if (!Character.isDigit(c)) {
                return false;
            }
        }
        return vowels >= 1 && consonants >= 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3136_ValidWord_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_3136_valid_word/java/Solution3136_ValidWord_Approach1Test.java)
- [`Solution3136_ValidWord_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_3136_valid_word/java/Solution3136_ValidWord_Approach2Test.java)
- [`Solution3136_ValidWord_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_3136_valid_word/java/Solution3136_ValidWord_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
