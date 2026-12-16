<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1880 — Check if Word Equals Summation of Two Words

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1880** | 🟢 Easy | String | [`Solution1880_CheckIfWordEqualsSummationOfTwoWords.java`](./Solution1880_CheckIfWordEqualsSummationOfTwoWords.java) | [Open Problem](https://leetcode.com/problems/check-if-word-equals-summation-of-two-words/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **letter value** of a letter is its position in the alphabet **starting from 0** (i.e. `'a' -> 0`, `'b' -> 1`, `'c' -> 2`, etc.).

The **numerical value** of some string of lowercase English letters `s` is the **concatenation** of the **letter values** of each letter in `s`, which is then **converted** into an integer.

  * For example, if `s = "acb"`, we concatenate each letter's letter value, resulting in `"021"`. After converting it, we get `21`.



You are given three strings `firstWord`, `secondWord`, and `targetWord`, each consisting of lowercase English letters `'a'` through `'j'` **inclusive**.

Return `true` _if the**summation** of the **numerical values** of _`firstWord` _and_`secondWord` _equals the**numerical value** of _`targetWord` _, or_`false` _otherwise._

**Example 1:**
    
    
    **Input:** firstWord = "acb", secondWord = "cba", targetWord = "cdb"
    **Output:** true
    **Explanation:**
    The numerical value of firstWord is "acb" -> "021" -> 21.
    The numerical value of secondWord is "cba" -> "210" -> 210.
    The numerical value of targetWord is "cdb" -> "231" -> 231.
    We return true because 21 + 210 == 231.
    

**Example 2:**
    
    
    **Input:** firstWord = "aaa", secondWord = "a", targetWord = "aab"
    **Output:** false
    **Explanation:** 
    The numerical value of firstWord is "aaa" -> "000" -> 0.
    The numerical value of secondWord is "a" -> "0" -> 0.
    The numerical value of targetWord is "aab" -> "001" -> 1.
    We return false because 0 + 0 != 1.
    

**Example 3:**
    
    
    **Input:** firstWord = "aaa", secondWord = "a", targetWord = "aaaa"
    **Output:** true
    **Explanation:** 
    The numerical value of firstWord is "aaa" -> "000" -> 0.
    The numerical value of secondWord is "a" -> "0" -> 0.
    The numerical value of targetWord is "aaaa" -> "0000" -> 0.
    We return true because 0 + 0 == 0.
    

**Constraints:**

  * `1 <= firstWord.length, ``secondWord.length, ``targetWord.length <= 8`
  * `firstWord`, `secondWord`, and `targetWord` consist of lowercase English letters from `'a'` to `'j'` **inclusive**.

---

## ☕ Java Solutions

### 💡 Approach 1: Check If Word Sum Equals Target | String to Number Conversion | O(n) Time | O(1) Space — [`Solution1880_CheckIfWordEqualsSummationOfTwoWords.java`](./Solution1880_CheckIfWordEqualsSummationOfTwoWords.java)

#### 📝 Explanation

**Intuition**

Each character is converted into a number using:

`a = 0, b = 1, c = 2, ..., j = 9`

We convert each word into a number and then check whether:

`firstWord + secondWord == targetWord`

**Approach**

For each character:

* `c - 'a'` gives its numerical value.
* `n = n * 10 + value` builds the complete number.
* Convert all three words into numbers.
* Return whether `n1 + n2 == n3`.

**Worked Example**

Consider:

Character values:

So:

Now:

Therefore, the answer is:

**Complexity**

* **Time:** `O(n + m + k)`, where `n`, `m`, and `k` are the lengths of the three words.
* **Space:** `O(1)` because only three integer variables are used.

_Explanation source: [original post](https://leetcode.com/problems/check-if-word-equals-summation-of-two-words/solutions/8542284/)_

```java
import java.util.*;

public class Solution1880_CheckIfWordEqualsSummationOfTwoWords {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        int n1 = 0, n2 = 0, n3 = 0;

        for (char c : firstWord.toCharArray())
            n1 = n1 * 10 + (c - 'a');

        for (char c : secondWord.toCharArray())
            n2 = n2 * 10 + (c - 'a');

        for (char c : targetWord.toCharArray())
            n3 = n3 * 10 + (c - 'a');

        return n1 + n2 == n3;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1880_CheckIfWordEqualsSummationOfTwoWordsTest.java`](../../../../../../test/java/leetcode/strings/lc_1880_check_if_word_equals_summation_of_two_words/java/Solution1880_CheckIfWordEqualsSummationOfTwoWordsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
