<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2325 — Decode the Message

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2325** | 🟢 Easy | Hash Table, String | [`Solution2325_DecodeTheMessage.java`](./Solution2325_DecodeTheMessage.java) | [Open Problem](https://leetcode.com/problems/decode-the-message/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the strings `key` and `message`, which represent a cipher key and a secret message, respectively. The steps to decode `message` are as follows:

  1. Use the **first** appearance of all 26 lowercase English letters in `key` as the **order** of the substitution table.
  2. Align the substitution table with the regular English alphabet.
  3. Each letter in `message` is then **substituted** using the table.
  4. Spaces `' '` are transformed to themselves.


  * For example, given `key = "_**hap**_ p _**y**_ _**bo**_ y"` (actual key would have **at least one** instance of each letter in the alphabet), we have the partial substitution table of (`'h' -> 'a'`, `'a' -> 'b'`, `'p' -> 'c'`, `'y' -> 'd'`, `'b' -> 'e'`, `'o' -> 'f'`).



Return _the decoded message_.

**Example 1:**

![](./images/lc_2325_decode_the_message_img1.jpg)
    
    
    **Input:** key = "the quick brown fox jumps over the lazy dog", message = "vkbs bs t suepuv"
    **Output:** "this is a secret"
    **Explanation:** The diagram above shows the substitution table.
    It is obtained by taking the first appearance of each letter in "_**the**_ _**quick**_ _**brown**_ _**f**_ o _**x**_ _**j**_ u _**mps**_ o _**v**_ er the _**lazy**_ _**d**_ o _**g**_ ".
    

**Example 2:**

![](./images/lc_2325_decode_the_message_img2.jpg)
    
    
    **Input:** key = "eljuxhpwnyrdgtqkviszcfmabo", message = "zwx hnfx lqantp mnoeius ycgk vcnjrdb"
    **Output:** "the five boxing wizards jump quickly"
    **Explanation:** The diagram above shows the substitution table.
    It is obtained by taking the first appearance of each letter in "_**eljuxhpwnyrdgtqkviszcfmabo**_ ".
    

**Constraints:**

  * `26 <= key.length <= 2000`
  * `key` consists of lowercase English letters and `' '`.
  * `key` contains every letter in the English alphabet (`'a'` to `'z'`) **at least once**.
  * `1 <= message.length <= 2000`
  * `message` consists of lowercase English letters and `' '`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2325_DecodeTheMessage.java`](./Solution2325_DecodeTheMessage.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Comment if there is any doubt.
Thankyou!!

_Explanation source: [original post](https://leetcode.com/problems/decode-the-message/solutions/2230056/)_

```java
import java.util.*;

public class Solution2325_DecodeTheMessage {
    public String decodeMessage(String key, String message) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2325_DecodeTheMessageTest.java`](../../../../../../test/java/leetcode/strings/lc_2325_decode_the_message/java/Solution2325_DecodeTheMessageTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
