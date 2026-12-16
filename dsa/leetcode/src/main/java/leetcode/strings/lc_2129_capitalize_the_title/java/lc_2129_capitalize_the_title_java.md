<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2129 — Capitalize the Title

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2129** | 🟢 Easy | String | [`Solution2129_CapitalizeTheTitle.java`](./Solution2129_CapitalizeTheTitle.java) | [Open Problem](https://leetcode.com/problems/capitalize-the-title/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `title` consisting of one or more words separated by a single space, where each word consists of English letters. **Capitalize** the string by changing the capitalization of each word such that:

  * If the length of the word is `1` or `2` letters, change all letters to lowercase.
  * Otherwise, change the first letter to uppercase and the remaining letters to lowercase.



Return _the**capitalized** _`title`.

**Example 1:**
    
    
    **Input:** title = "capiTalIze tHe titLe"
    **Output:** "Capitalize The Title"
    **Explanation:**
    Since all the words have a length of at least 3, the first letter of each word is uppercase, and the remaining letters are lowercase.
    

**Example 2:**
    
    
    **Input:** title = "First leTTeR of EACH Word"
    **Output:** "First Letter of Each Word"
    **Explanation:**
    The word "of" has length 2, so it is all lowercase.
    The remaining words have a length of at least 3, so the first letter of each remaining word is uppercase, and the remaining letters are lowercase.
    

**Example 3:**
    
    
    **Input:** title = "i lOve leetcode"
    **Output:** "i Love Leetcode"
    **Explanation:**
    The word "i" has length 1, so it is lowercase.
    The remaining words have a length of at least 3, so the first letter of each remaining word is uppercase, and the remaining letters are lowercase.
    

**Constraints:**

  * `1 <= title.length <= 100`
  * `title` consists of words separated by a single space without any leading or trailing spaces.
  * Each word consists of uppercase and lowercase English letters and is **non-empty**.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple & Clean ✨ | Beats 💯% | Easy to Understand 📚 | Beginner-Friendly 👶 | Efficient ⚡ — [`Solution2129_CapitalizeTheTitle.java`](./Solution2129_CapitalizeTheTitle.java)

#### 📝 Explanation

**📚 Title Capitalizer | Length-Based Case Transformation**

**Intuition**

This problem asks us to capitalize a title string based on word length rules: words with 1-2 characters should be lowercase, while words with 3+ characters should be capitalized (first letter uppercase, rest lowercase). We need to process each word individually and apply the appropriate transformation based on its length.

**Approach**

We'll use a word-by-word transformation strategy:
1. **Text splitting**: Break the title into individual words using `split()`
2. **Length-based processing**: For each word, check its character count
3. **Short word handling**: Words with 1-2 characters get converted to all lowercase
4. **Long word handling**: Words with 3+ characters get capitalized (first letter upper, rest lower)
5. **In-place modification**: Update each word in the list with its transformed version
6. **Reconstruction**: Join all processed words back into a single string with spaces

This approach applies different capitalization rules based on word length to create properly formatted titles.

**Complexity**

- Time complexity: $$O(n)$$
  Where n is the total number of characters in the title, for splitting, processing, and joining operations.

- Space complexity: $$O(w)$$
  Where w is the number of words, for storing the split word list.

_Explanation source: [original post](https://leetcode.com/problems/capitalize-the-title/solutions/7194514/)_

```java
import java.util.*;

public class Solution2129_CapitalizeTheTitle {
    public String capitalizeTitle(String title) {
        String[] words = title.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() <= 2) {
                words[i] = words[i].toLowerCase();
            } else {
                words[i] = words[i].substring(0, 1).toUpperCase() + words[i].substring(1).toLowerCase();
            }
        }
        return String.join(" ", words);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2129_CapitalizeTheTitleTest.java`](../../../../../../test/java/leetcode/strings/lc_2129_capitalize_the_title/java/Solution2129_CapitalizeTheTitleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
