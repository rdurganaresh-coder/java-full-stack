<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #423 — Reconstruct Original Digits from English

### *Bit Manipulation & Math · Hash Table, Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#423** | 🟡 Medium | Hash Table, Math, String | [`Solution0423_ReconstructOriginalDigitsFromEnglish.java`](./Solution0423_ReconstructOriginalDigitsFromEnglish.java) | [Open Problem](https://leetcode.com/problems/reconstruct-original-digits-from-english/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` containing an out-of-order English representation of digits `0-9`, return _the digits in**ascending** order_.

**Example 1:**
    
    
    **Input:** s = "owoztneoer"
    **Output:** "012"
    

**Example 2:**
    
    
    **Input:** s = "fviefuro"
    **Output:** "45"
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is one of the characters `["e","g","f","i","h","o","n","s","r","u","t","w","v","x","z"]`.
  * `s` is **guaranteed** to be valid.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Beats ❌ You don't understand? You'll understand NOW! ✅ — [`Solution0423_ReconstructOriginalDigitsFromEnglish.java`](./Solution0423_ReconstructOriginalDigitsFromEnglish.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**Approach**

**THE ESSENCE OF THE PROBLEM**

We have a string with scrambled letters from English digit words (zero-nine). We need to reconstruct the original digits from this chaos.

**Key Insight:** Some letters appear only in specific digit words, allowing us to systematically identify and count digits by eliminating unique letter patterns.

---

**EXAMPLES OF WORK**

**Example 1**

**Analysis:**
- Contains letters from "zero", "one", "two"
- 'z' appears only in "zero" → digit 0 exists
- 'w' appears only in "two" → digit 2 exists
- Remaining letters form "one" → digit 1 exists
- **Answer:** "012"

**Example 2**

**Analysis:**
- Contains letters from "four", "five"
- 'u' appears only in "four" → digit 4 exists
- 'f' appears in both "four" and "five" → after removing "four", remaining 'f' gives "five"
- **Answer:** "45"

**Example 3**

**Analysis:**
- 'x' appears only in "six" → digit 6 exists
- 's' appears in both "six" and "seven" → after removing "six", remaining 's' gives "seven"
- 'i' appears in "nine" after removing others
- **Answer:** "679"

---

**WHY SIMPLE APPROACHES DON'T WORK**

**❌ Attempt 1: Brute force all combinations**

Would be factorial complexity for large inputs.

**❌ Attempt 2: Greedy matching**

Doesn't work because letters are completely mixed across different digit words.

**❌ Attempt 3: Frequency counting without strategy**

Without proper elimination order, you can't determine which digits are present.

---

**KEY OBSERVATION**

<span style="color:#2E86AB; font-weight:bold">🎯 Each digit has a UNIQUE LETTER that appears only in that specific digit word, or becomes unique after eliminating other digits.</span>

**The breakthrough:** By processing digits in a specific order based on unique letters, we can systematically determine counts without ambiguity.

<span style="color:yellow; font-weight:bold; font-size: 17px">❓ Why this specific order?</span>

The algorithm processes digits in three phases: first those with absolutely unique letters, then those that become unique after phase one, and finally the remaining digits.

---

**LETTER FREQUENCY STRATEGY**

We use **letter counting** to track character frequencies:
- Count all 26 letters in the input string
- **Unique letters** = letters that appear in only one digit word
- **Shared letters** = letters that appear in multiple digit words

**Real-world analogy:** Imagine you have mixed puzzle pieces from different puzzles. You first pick pieces with unique shapes that only fit one puzzle, then use that information to identify the remaining pieces.

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:red">STEP 1</span>**

**Count all letters:** Create frequency array for all 26 letters in the input string.

---

**<span style="color:red">STEP 2</span>**

**Initialize digit counter:** Array to store how many times each digit (0-9) appears.

---

**<span style="color:red">STEP 3 - PHASE 1: Absolutely unique letters**

**Digits with unique letters:**
- `z` appears ONLY in "zero" → all 'z' = digit 0
- `w` appears ONLY in "two" → all 'w' = digit 2
- `u` appears ONLY in "four" → all 'u' = digit 4
- `x` appears ONLY in "six" → all 'x' = digit 6
- `g` appears ONLY in "eight" → all 'g' = digit 8

**We search for numbers by **unique letters** that occur only in one digit, and then **subtract** those numbers that we have already found.**

**Specifically:**
- First, we find numbers with absolutely unique letters (z→0, w→2, u→4, x→6, g→8)
- Then we subtract the already found numbers from the common letters (h-8→3, f-4→5, s-6→7)
- At the end, we subtract all the numbers found from the remaining letters (o-0-2-4 →1, i-5-6-8 →9)

The whole point is in this sequential **"found → subtracted → found the following"**!

---

**<span style="color:red">STEP 4 - PHASE 2: Letters that become unique**

**Digits identified after phase 1:**
- `h` appears in "three" and "eight" → subtract "eight" count to get "three"
- `f` appears in "five" and "four" → subtract "four" count to get "five"
- `s` appears in "seven" and "six" → subtract "six" count to get "seven"

---

**<span style="color:red">STEP 5 - PHASE 3: Remaining digits**

**Final digits by elimination:**
- `o` appears in "one", "zero", "two", "four" → subtract known digits
- `i` appears in "nine", "five", "six", "eight" → subtract known digits

---

**<span style="color:red">STEP 6</span>**

**Build result string:** For each digit, append it as many times as it was counted, in ascending order.

---

**WORKING EXAMPLE ON "owoztneoer"**

**Letter counts**

o=2, w=1, z=1, t=1, n=1, e=2, r=1

**Phase 1 - Unique letters**

- `z`=1 → digitCount[0] = 1 ("zero")
- `w`=1 → digitCount[2] = 1 ("two")

**Phase 2 - After elimination**

- `h`=0 → digitCount[3] = 0
- `f`=0 → digitCount[5] = 0
- `s`=0 → digitCount[7] = 0

**Phase 3 - Remaining**

- `o`=2 - zero(1) - two(1) - four(0) = 0? Wait, recalculate:
  - After "zero" and "two": o=2-1-1=0, but we need "one"
  - Actually: 'n'=1 and 'e'=2 remain after accounting
  - The algorithm correctly finds digitCount[1] = 1

**Final result**

Digits found: 0, 1, 2 → "012"

---

---
**💡 *Want to go deeper?**

**In my Telegram, I cover**

 • System architecture and low-level concepts
 • Principles of security and cryptography
 • How to apply algorithms in real-world projects
 • Documenting the journey of creating a social network from scratch

**I am writing almost the entire system from scratch to ensure maximum security and complete control. I am creating a closed ecosystem without external dependencies.**

**♦️ I am writing DETAILED guides on various topics.**

**🔗 [Telegram](https://t.me/dima853_code)**

_Explanation source: [original post](https://leetcode.com/problems/reconstruct-original-digits-from-english/solutions/7292822/)_

```java
import java.util.*;

public class Solution0423_ReconstructOriginalDigitsFromEnglish {
    public String originalDigits(String s) {
        int[] charCount = new int[26];
        for (char c : s.toCharArray()) {
            charCount[c - 'a']++;
        }
        
        int[] digitCount = new int[10];
        
        digitCount[0] = charCount['z' - 'a'];
        digitCount[2] = charCount['w' - 'a'];
        digitCount[4] = charCount['u' - 'a'];
        digitCount[6] = charCount['x' - 'a'];
        digitCount[8] = charCount['g' - 'a'];
        
        digitCount[3] = charCount['h' - 'a'] - digitCount[8];
        digitCount[5] = charCount['f' - 'a'] - digitCount[4];
        digitCount[7] = charCount['s' - 'a'] - digitCount[6];
        
        digitCount[1] = charCount['o' - 'a'] - digitCount[0] - digitCount[2] - digitCount[4];
        digitCount[9] = charCount['i' - 'a'] - digitCount[5] - digitCount[6] - digitCount[8];
        
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < digitCount[i]; j++) {
                result.append(i);
            }
        }
        
        return result.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0423_ReconstructOriginalDigitsFromEnglishTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0423_reconstruct_original_digits_from_english/java/Solution0423_ReconstructOriginalDigitsFromEnglishTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
