<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1451 — Rearrange Words in a Sentence

### *Strings · String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1451** | 🟡 Medium | String, Sorting | [`Solution1451_RearrangeWordsInASentence.java`](./Solution1451_RearrangeWordsInASentence.java) | [Open Problem](https://leetcode.com/problems/rearrange-words-in-a-sentence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a sentence `text` (A  _sentence_ is a string of space-separated words) in the following format:

  * First letter is in upper case.
  * Each word in `text` are separated by a single space.



Your task is to rearrange the words in text such that all words are rearranged in an increasing order of their lengths. If two words have the same length, arrange them in their original order.

Return the new text following the format shown above.

**Example 1:**
    
    
    **Input:** text = "Leetcode is cool"
    **Output:** "Is cool leetcode"
    **Explanation:** There are 3 words, "Leetcode" of length 8, "is" of length 2 and "cool" of length 4.
    Output is ordered by length and the new first word starts with capital letter.
    

**Example 2:**
    
    
    **Input:** text = "Keep calm and code on"
    **Output:** "On and keep calm code"
    **Explanation:** Output is ordered as follows:
    "On" 2 letters.
    "and" 3 letters.
    "keep" 4 letters in case of tie order by position in original text.
    "calm" 4 letters.
    "code" 4 letters.
    

**Example 3:**
    
    
    **Input:** text = "To be or not to be"
    **Output:** "To be or to be not"
    

**Constraints:**

  * `text` begins with a capital letter and then contains lowercase letters and single space between words.
  * `1 <= text.length <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: 🔥Beats 90%🔥||✨Rearrange Words Using Sorting + Lambda✨ || 🧠Clean & Easy Solution — [`Solution1451_RearrangeWordsInASentence.java`](./Solution1451_RearrangeWordsInASentence.java)

#### 📝 Explanation

**💡Intuition**

The problem asks us to:
- Rearrange words in increasing order of length.
- Maintain original relative order if lengths are equal (stable ordering).
- Ensure the final sentence:
   - Starts with a capital letter.
   - Rest of the letters are lowercase.

Key Observations:
- Since input starts with a capital letter, converting the entire string to lowercase simplifies processing.
- Java’s Arrays.sort() for objects is stable, so words with equal length will automatically maintain order.
- After sorting, we just need to rebuild the sentence and capitalize the first character.

**⚙️Approach**

- Convert the entire string to lowercase.
- Split the string into words using " " delimiter.
- Sort the array of words based on:
   - word.length() using a custom comparator.
- Use a StringBuilder to:
    - Append each word followed by a space.
    - Remove the last extra space.
- Capitalize the first character of the result.
- Return the final string.

**📊Complexity**

**⏳Time complexity: O(n log n)**

- Converting to lowercase → O(n)
- Splitting into words → O(n)
- Sorting words →
    - Let number of words = k
    - Sorting takes O(k log k)
- Building final string → O(n)
- Overall Time Complexity : O(n + k log k) ~ O(n log n)

**📦Space complexity: O(n)**

- Storing split words array → O(n)
- StringBuilder → O(n)

_Explanation source: [original post](https://leetcode.com/problems/rearrange-words-in-a-sentence/solutions/7623200/)_

```java
import java.util.*;

public class Solution1451_RearrangeWordsInASentence {
    public String arrangeWords(String text) {
        // Convert the string into lower case
        text = text.toLowerCase();

        // Convert the whole string into String array of word where each element 
        // is a string seperated by a space and the relative order is maintained
        String[] word = text.split(" ");

        // Sort the array based on size of string 
        Arrays.sort(word , (a,b) -> a.length() - b.length());

        // Create a StringBuilder and append each word along with the space
        StringBuilder sb = new StringBuilder();
        for(String s : word){
            sb.append(s).append(" ");
        }
        // delete the last added space
        sb.deleteCharAt(sb.length()-1);

        // Set the first char to Upper Case
        sb.setCharAt(0 , Character.toUpperCase(sb.charAt(0)));
        // return final String
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1451_RearrangeWordsInASentenceTest.java`](../../../../../../test/java/leetcode/strings/lc_1451_rearrange_words_in_a_sentence/java/Solution1451_RearrangeWordsInASentenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
