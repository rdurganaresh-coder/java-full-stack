<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #557 — Reverse Words in a String III

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#557** | 🟢 Easy | Two Pointers, String | [`Solution0557_ReverseWordsInAStringIii_Approach1.java`](./Solution0557_ReverseWordsInAStringIii_Approach1.java) · [`Solution0557_ReverseWordsInAStringIii_Approach2.java`](./Solution0557_ReverseWordsInAStringIii_Approach2.java) · [`Solution0557_ReverseWordsInAStringIii_Approach3.java`](./Solution0557_ReverseWordsInAStringIii_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-words-in-a-string-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, reverse the order of characters in each word within a sentence while still preserving whitespace and initial word order.

**Example 1:**
    
    
    **Input:** s = "Let's take LeetCode contest"
    **Output:** "s'teL ekat edoCteeL tsetnoc"
    

**Example 2:**
    
    
    **Input:** s = "Mr Ding"
    **Output:** "rM gniD"
    

**Constraints:**

  * `1 <= s.length <= 5 * 10^4`
  * `s` contains printable **ASCII** characters.
  * `s` does not contain any leading or trailing spaces.
  * There is **at least one** word in `s`.
  * All the words in `s` are separated by a single space.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0557_ReverseWordsInAStringIii_Approach1.java`](./Solution0557_ReverseWordsInAStringIii_Approach1.java)

```java
import java.util.*;

public class Solution0557_ReverseWordsInAStringIii_Approach1 {

    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder();
        int lastSpaceIndex = -1;
        for (int strIndex = 0; strIndex < s.length(); strIndex++) {
            if ((strIndex == s.length() - 1) || s.charAt(strIndex) == ' ') {
                int reverseStrIndex = (strIndex == s.length() - 1) ? strIndex : strIndex - 1;
                for (; reverseStrIndex > lastSpaceIndex; reverseStrIndex--) {
                    result.append(s.charAt(reverseStrIndex));
                }
                if (strIndex != s.length() - 1) {
                    result.append(' ');
                }
                lastSpaceIndex = strIndex;
            }
        }
        return new String(result);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0557_ReverseWordsInAStringIii_Approach2.java`](./Solution0557_ReverseWordsInAStringIii_Approach2.java)

```java
import java.util.*;

public class Solution0557_ReverseWordsInAStringIii_Approach2 {

    public String reverseWords(String s) {
        int lastSpaceIndex = -1;
        char[] chArray = s.toCharArray();
        int len = s.length();
        for (int strIndex = 0; strIndex <= len; strIndex++) {
            if (strIndex == len || chArray[strIndex] == ' ') {
                int startIndex = lastSpaceIndex + 1;
                int endIndex = strIndex - 1;
                while (startIndex < endIndex) {
                    char temp = chArray[startIndex];
                    chArray[startIndex] = chArray[endIndex];
                    chArray[endIndex] = temp;
                    startIndex++;
                    endIndex--;
                }
                lastSpaceIndex = strIndex;
            }
        }
        return new String(chArray);
    }

}
```

### 💡 Approach 3: 【Video】How we think about a solution - Python, JavaScript, Java, C++ — [`Solution0557_ReverseWordsInAStringIii_Approach3.java`](./Solution0557_ReverseWordsInAStringIii_Approach3.java)

#### 📝 Explanation

Welcome to my post! This post starts with "How we think about a solution". In other words, that is my thought process to solve the question. This post explains how I get to my solution instead of just posting solution codes or out of blue algorithms. I hope it is helpful for someone.

**Intuition**

Split input string and then reverse each word.

---

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

My initial goal is 10,000
Thank you for your support!

---

**Approach**

**How we think about a solution**

To be honest, Intuition is almost answer.

First of all,

---
⭐️ Points

As far as I know, in many language such as Python, Java, strings have the property of immutability which means they cannot be mutated or changed. You can assign strings to variables, and reassign new strings to the same variable, but individual characters within a string cannot be reassigned.

---

So, we need to convert input string to something then manipulate it.

My idea is to convert the string to array of each word then reserve each word and concatenate all words.

At first, We use `split` to create array of each word.

Then reserve each word

At last, concatenate all the reserved words with `space`.

This is easy! Let's see a real algorithm!

Algorithm Overview:
1. Split the input string into words.
2. Reverse each word.
3. Join the reversed words to form the final result.

Detailed Explanation:
1. Splitting the input string into words:
   - The input string `s` is split into words using the `split()` method, which separates the string based on whitespace, creating a list of words.
   - `words = s.split()`

2. Reversing each word:
   - For each word in the list of words, a list comprehension is used to reverse the characters of each word using slicing (`word[::-1]`).
   - `reversed_words = [word[::-1] for word in words]`

3. Joining the reversed words to form the final result:
   - The reversed words are joined using the `join()` method, with a space as the separator, to create a single string with reversed words separated by spaces.
   - The resulting string is returned as the output.
   - `return ' '.join(reversed_words)`

---

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/reverse-words-in-a-string-iii/solutions/6280088/)_

```java
import java.util.*;

public class Solution0557_ReverseWordsInAStringIii_Approach3 {
    public String reverseWords(String s) {
        // Split the input string into words and reverse each word
        String[] words = s.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            StringBuilder reversedWord = new StringBuilder(word).reverse();
            result.append(reversedWord).append(" ");
        }
        result.deleteCharAt(result.length() - 1);  // Remove the extra space at the end
        
        // Convert StringBuilder to String
        return result.toString();        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0557_ReverseWordsInAStringIii_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0557_reverse_words_in_a_string_iii/java/Solution0557_ReverseWordsInAStringIii_Approach1Test.java)
- [`Solution0557_ReverseWordsInAStringIii_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0557_reverse_words_in_a_string_iii/java/Solution0557_ReverseWordsInAStringIii_Approach2Test.java)
- [`Solution0557_ReverseWordsInAStringIii_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_0557_reverse_words_in_a_string_iii/java/Solution0557_ReverseWordsInAStringIii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
