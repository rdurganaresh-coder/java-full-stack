<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1592 — Rearrange Spaces Between Words

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1592** | 🟢 Easy | String | [`Solution1592_RearrangeSpacesBetweenWords.java`](./Solution1592_RearrangeSpacesBetweenWords.java) | [Open Problem](https://leetcode.com/problems/rearrange-spaces-between-words/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `text` of words that are placed among some number of spaces. Each word consists of one or more lowercase English letters and are separated by at least one space. It's guaranteed that `text` **contains at least one word**.

Rearrange the spaces so that there is an **equal** number of spaces between every pair of adjacent words and that number is **maximized**. If you cannot redistribute all the spaces equally, place the **extra spaces at the end** , meaning the returned string should be the same length as `text`.

Return _the string after rearranging the spaces_.

**Example 1:**
    
    
    **Input:** text = "  this   is  a sentence "
    **Output:** "this   is   a   sentence"
    **Explanation:** There are a total of 9 spaces and 4 words. We can evenly divide the 9 spaces between the words: 9 / (4-1) = 3 spaces.
    

**Example 2:**
    
    
    **Input:** text = " practice   makes   perfect"
    **Output:** "practice   makes   perfect "
    **Explanation:** There are a total of 7 spaces and 3 words. 7 / (3-1) = 3 spaces plus 1 extra space. We place this extra space at the end of the string.
    

**Constraints:**

  * `1 <= text.length <= 100`
  * `text` consists of lowercase English letters and `' '`.
  * `text` contains at least one word.

---

## ☕ Java Solutions

### 💡 Approach 1: Rearranging Spaces Between Words (Greedy & String Parsing) O(N) — [`Solution1592_RearrangeSpacesBetweenWords.java`](./Solution1592_RearrangeSpacesBetweenWords.java)

#### 📝 Explanation

**🧠 Intuition**

The problem states that we need to **rearrange the words** in the string so that:

* The **number of spaces in the input and output remain the same**.
* The **spaces between all adjacent words are equal**.
* Any **remaining spaces** (that cannot be evenly distributed) should be **appended at the end**.

**✏️ Example**

There are a total of 9 spaces and 5 words in the input string.

To make spacing between words equal:

* We need spaces between 4 word-pairs (`number_of_words - 1 = 4`)
* Each pair gets to `(total_spaces/number_of_words-1)`=`9 / 4 = 2` spaces
* The remaining `total_spaces%(number_of_words-1)`=`9 % 4 = 1` space is placed at the end

---

**🚀 Approach**

We follow these steps:

1. **Count the total number of spaces** (`total_spaces`)
2. **Extract all words** into a array of string in c++`vector<string> words`
3. Calculate:

   * `gap = total_spaces / (number_of_words - 1)`
   * `last_spaces = total_spaces % (number_of_words - 1)`
4. **Edge Case**:

   * If there's only one word like testcase no 73 `input: "  hello"` we assign all the spaces to the end of the output `output: "hello  "`
5. **Build the output string**:

   * Join the words using the calculated `gap` number of spaces
   * Append `last_spaces` spaces at the end to ensure the final string has the same length as the original

**🔍 How to Identify Words**

A **word**:

* May appear at the beginning, middle, or end
* Can be surrounded by spaces on either side
* So, while looping:

  * If we encounter a space, we increase `total_spaces` and store the built word (if not empty)
  * If it’s a character, we build the `current_word`

---

**⏱️ Complexity**

* **Time Complexity:** O(N), where N is the length of the input string
* **Space Complexity:** O(N), for storing words and the output string

---

**✅ Code**

---

_Explanation source: [original post](https://leetcode.com/problems/rearrange-spaces-between-words/solutions/7005864/)_

```java
import java.util.*;

// From Krishna, for Krishna, to Krishna
public class Solution1592_RearrangeSpacesBetweenWords {
    public String reorderSpaces(String text) {
        List<String> words = new ArrayList<>();
        String curr = "";
        int spaces = 0;
        int size = text.length();

        // Step 1: Extract words and count total spaces
        for (int i = 0; i < size; i++) {
            char ch = text.charAt(i);
            if (ch == ' ') {
                spaces++;
                if (!curr.isEmpty()) {
                    words.add(curr);
                    curr = "";
                }
            } else {
                curr += ch;
            }
        }

        // Add the last word if present
        if (!curr.isEmpty()) {
            words.add(curr);
        }

        //  Calculate number of words, spaces between them (gap), and extra spaces (last)
        int totalWords = words.size();
        int gap, last;

        // Step 2: If more than one word, divide spaces equally and compute remainder
        if (totalWords > 1) {
            gap = spaces / (totalWords - 1); 
            last = spaces % (totalWords - 1); 
        } else {
            gap = 0;
            last = spaces;
        }

        // Step 3: Build the final output string
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < totalWords; i++) {
            ans.append(words.get(i));

            if (i != totalWords - 1) {
                ans.append(" ".repeat(gap));
            }
        }

        // Step 4: Append leftover spaces at the end
        ans.append(" ".repeat(last));
        return ans.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1592_RearrangeSpacesBetweenWordsTest.java`](../../../../../../test/java/leetcode/strings/lc_1592_rearrange_spaces_between_words/java/Solution1592_RearrangeSpacesBetweenWordsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
