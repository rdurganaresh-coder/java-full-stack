<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #345 — Reverse Vowels of a String

### *Sliding Window & Two Pointers · Two Pointers, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#345** | 🟢 Easy | Two Pointers, String | [`Solution0345_ReverseVowelsOfAString.java`](./Solution0345_ReverseVowelsOfAString.java) | [Open Problem](https://leetcode.com/problems/reverse-vowels-of-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, reverse only all the vowels in the string and return it.

The vowels are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`, and they can appear in both lower and upper cases, more than once.

**Example 1:**

**Input:** s = "IceCreAm"

**Output:** "AceCreIm"

**Explanation:**

The vowels in `s` are `['I', 'e', 'e', 'A']`. On reversing the vowels, s becomes `"AceCreIm"`.

**Example 2:**

**Input:** s = "leetcode"

**Output:** "leotcede"

**Constraints:**

  * `1 <= s.length <= 3 * 10^5`
  * `s` consist of **printable ASCII** characters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0345_ReverseVowelsOfAString.java`](./Solution0345_ReverseVowelsOfAString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please Upvote my solution, if you find it helpful ;)**

**Intuition**

The goal of the problem is to reverse the order of vowels in a given string while keeping the non-vowel characters in their original positions. To achieve this, we can use two pointers technique: one pointer starting from the beginning of the string and another starting from the end. We will move these pointers towards each other, swapping the vowels they point to until they meet in the middle of the string.

**Approach**

1. Convert the input string s to an array of characters word. This step is necessary because strings are immutable in Java, and we need to modify the vowels\' positions.

1. Initialize two pointers, start and end, to the first and last characters of the string, respectively.

1. Create a String variable vowels containing all the vowel characters (both lowercase and uppercase).

1. Use a while loop to iterate until start is no longer less than end. This loop ensures that the pointers will not cross each other, and we process the characters in the middle of the string only once.

**Inside the loop:**
1. Move the start pointer towards the end of the string until it points to a vowel character. We do this by using the indexOf method to find the index of the character in the vowels string. If the character is not a vowel, we keep moving the start pointer.

1. Similarly, move the end pointer towards the beginning of the string until it points to a vowel character. Again, we use the indexOf method to check if the character is a vowel and keep moving the end pointer if it is not.

1. Swap the vowels found at the start and end positions in the word array.

1. Move the start pointer one step ahead and the end pointer one step back to continue searching for more vowels.

After the loop finishes, the word array will contain the string with the reversed vowels. Convert the character array back to a String and return the result.

**Complexity**

- Time complexity:
The time complexity of this solution is $$O(n)$$, where n is the length of the input string s. The two pointers start and end move towards each other, and each character is processed once.

- Space complexity:
The space complexity of this solution is $$O(n)$$ because we create a character array word to store the characters of the input string. The space used is proportional to the length of the input string. Other than that, we use a constant amount of extra space for the vowels string and a few integer variables, which doesn\'t depend on the input size.

**Please Upvote my solution, if you find it helpful ;)**

_Explanation source: [original post](https://leetcode.com/problems/reverse-vowels-of-a-string/solutions/3723102/)_

```java
import java.util.*;

public class Solution0345_ReverseVowelsOfAString {
    public String reverseVowels(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0345_ReverseVowelsOfAStringTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_0345_reverse_vowels_of_a_string/java/Solution0345_ReverseVowelsOfAStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
