<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #880 — Decoded String at Index

### *Stacks & Queues · String, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#880** | 🟡 Medium | String, Stack | [`Solution0880_DecodedStringAtIndex.java`](./Solution0880_DecodedStringAtIndex.java) | [Open Problem](https://leetcode.com/problems/decoded-string-at-index/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an encoded string `s`. To decode the string to a tape, the encoded string is read one character at a time and the following steps are taken:

  * If the character read is a letter, that letter is written onto the tape.
  * If the character read is a digit `d`, the entire current tape is repeatedly written `d - 1` more times in total.



Given an integer `k`, return _the_`k^th` _letter (**1-indexed)** in the decoded string_.

**Example 1:**
    
    
    **Input:** s = "leet2code3", k = 10
    **Output:** "o"
    **Explanation:** The decoded string is "leetleetcodeleetleetcodeleetleetcode".
    The 10^th letter in the string is "o".
    

**Example 2:**
    
    
    **Input:** s = "ha22", k = 5
    **Output:** "h"
    **Explanation:** The decoded string is "hahahaha".
    The 5^th letter is "h".
    

**Example 3:**
    
    
    **Input:** s = "a2345678999999999999999", k = 1
    **Output:** "a"
    **Explanation:** The decoded string is "a" repeated 8301530446056247680 times.
    The 1^st letter is "a".
    

**Constraints:**

  * `2 <= s.length <= 100`
  * `s` consists of lowercase English letters and digits `2` through `9`.
  * `s` starts with a letter.
  * `1 <= k <= 10^9`
  * It is guaranteed that `k` is less than or equal to the length of the decoded string.
  * The decoded string is guaranteed to have less than `2^63` letters.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0880_DecodedStringAtIndex.java`](./Solution0880_DecodedStringAtIndex.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Description**

The tasked is **decoding** an encoded string following specific **rules**.
- The encoded string is read character by character, and actions are taken accordingly:
    - letters are directly written to a tape,
    - digits determine how many times the current content of the tape is repeated.

Given an encoded string and an integer `k`, you need to determine the `kth` letter (1-indexed) in the decoded string.

**Example:**
For a given encoded string `leet2code3` and `k = 10`.
 the decoded string is `leetleetcodeleetleetcodeleetleetcode`
the `10th` letter in the decoded string is `o`.

---

**Intuition**

Hello There\uD83D\uDE00
Let\'s take a look on our today\'s unique problem\uD83D\uDE80

In our problem, we have an **encoded** string and we have to **decode** it then to find the `kth` character.
Seems Interesting.\uD83E\uDD29
The naive solution that can come in mind that we **first** encode the string by appending the **repeated** characters and then return the `kth` character.
like `leet2code3` and `k` = `10`.
we can intialize another vairable and construct the decoded string into it which will be `leetleetcodeleetleetcodeleetleetcode` then return `kth` character which is `o`.

This approach is **correct** but has one problem that it has **high** time complexity and will give you **time limit**.\uD83D\uDE14
Then how can we think out of box for this problem.\uD83D\uDCE6

The **valid** thing to think of is can we get the `kth` character without **storing** the **encoded** string?\uD83E\uDD14
Let\'s observe `leet2code3` and `k` = `10` example and see what happen to lengths when we traverse it.

I think that we all **observed** something.\uD83E\uDD2F
The total encoded string is `leetleetcode-leetleetcode-leetleetcode`can be divided into three parts since the last character in the **decoded** string is `3`.
and because of that we have kind of **cycle** (this cycle feature is important in our problem).

asssume that we have different k.

The main **observation** to solve this problem is that we **multiply** string by some digit and `k` will always land in the **original** string

HOW TO GET K IF WE DON\'T WANT TO ENCODE OUR STRING ?\uD83D\uDE20
if we have our string `leetleetcode` and number of multiplication `3` why don\'t we use **modulus** ?

Did you noticed how we always our final `k = (k % length of decoded string)`
this is the way to get the `kth` char without **encode** our string, only see the length of encoded string and take mod out of it.\uD83E\uDD2F

- and to do that we have two steps
    - **traverse** the whole string and get the **total length** of encoded string
    - **reverse traversing** the string and apply the two operations, **division** and **mod** to the length until we get `k`

let\'s take an example ?
string = `prob3slve4` , `k` = `31`

now let\'s reverse traverse
string = `prob3slve4`

- this solution can be done using **two** approaches
  - **first** one by doint like the **intuition** exactly
  - **second** one by using a **stack**

The **stack** solution can be little **tricky** but it is totally **like** the first one except for each char we traverse we are storing the size of the encoded string we have reached so far.
and when emptying the **stack** we are doing the **reverse travers**e and actually we won\'t need the division operation here since we have the **correct** lengths for all chars.

And this is the solution for our today problem I hope that you understood it\uD83D\uDE80\uD83D\uDE80

---

**Proposed Solutions**

**1. Reverse**

- Initialize `decodedLength` to `0`, representing the **total length** of the decoded string.
- **Iterate** through each character in the input string.
    - If the character is a **digit**, update `decodedLength` by **multiplying** it with the digit.
    - If the character is a **letter**, **increment** `decodedLength`.
- **Traverse** the input string in **reverse** order.
- For each character:
    - If it\'s a **digit** adjust `decodedLength` and `k` accordingly.
    - If it\'s a **letter** Check if it\'s the `kth` character or if `k` is `0`.
        - If **yes**, **return** the character as a string.
        - If **not**, **decrement** decodedLength.

**Complexity**

- **Time complexity:** $$O(N)$$
Since we are iterating over the string twice, one time to calculate lengths for each character in the encoded string and another time to get `kth` character then time complexity is `2*N` which is `O(N)`.
- **Space complexity:** $$O(1)$$
Since we are only storing couple of constant variables.
---

**2. Stack**

- Initialize a **stack** to store the lengths of characters in the decoded string.
- **Iterate** through each character in the encoded string.
    - If the character is a **digit**, **update** the length in the stack based on the digit.
    - If the character is a **letter**, **increment** the length in the stack.
- Traverse the character lengths in **reverse** order.
- For each character length:
    - Adjust `k` based on the current character length.
    - If `k` is `0` and the character is an alphabet letter, **return** it.
Move to the **previous** character length.

**Complexity**

- **Time complexity:** $$O(N)$$
Since we are iterating over the string twice, one time to calculate `decodedLength` and another time to get `kth` character then time complexity is `2*N` which is `O(N)`.
- **Space complexity:** $$O(N)$$
Since we are storing the lengths if each character in a `stack` then the space complexity is `O(N)`

---

**1. Reverse**

---

**2. Stack**

_Explanation source: [original post](https://leetcode.com/problems/decoded-string-at-index/solutions/4094710/)_

```java
import java.util.*;

/*
-----------------------
  Time Complexity : O(n)
  Space Complexity = O(1)
-----------------------
*/

public class Solution0880_DecodedStringAtIndex {
    public String decodeAtIndex(String s, int k) {
        long wordLength = 0;
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                wordLength += 1;
            } else {
                wordLength *= Character.getNumericValue(c);
            }
        }

        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            k %= wordLength;
            if (Character.isLetter(c)) {
                if (k == 0) {
                    return String.valueOf(c);
                } else {
                    wordLength -= 1;
                }
            } else {
                wordLength /= Character.getNumericValue(c);
            }
        }
        return ""; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0880_DecodedStringAtIndexTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0880_decoded_string_at_index/java/Solution0880_DecodedStringAtIndexTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
