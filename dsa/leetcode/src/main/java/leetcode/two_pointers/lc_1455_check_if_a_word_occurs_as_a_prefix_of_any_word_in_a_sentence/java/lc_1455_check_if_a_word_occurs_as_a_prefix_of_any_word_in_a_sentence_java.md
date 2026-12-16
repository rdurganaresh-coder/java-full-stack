<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1455 — Check If a Word Occurs As a Prefix of Any Word in a Sentence

### *Sliding Window & Two Pointers · Two Pointers, String, String Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1455** | 🟢 Easy | Two Pointers, String, String Matching | [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1.java`](./Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1.java) · [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2.java`](./Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2.java) · [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3.java`](./Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `sentence` that consists of some words separated by a **single space** , and a `searchWord`, check if `searchWord` is a prefix of any word in `sentence`.

Return _the index of the word in_`sentence` _(**1-indexed**) where _`searchWord` _is a prefix of this word_. If `searchWord` is a prefix of more than one word, return the index of the first word **(minimum index)**. If there is no such word return `-1`.

A **prefix** of a string `s` is any leading contiguous substring of `s`.

**Example 1:**
    
    
    **Input:** sentence = "i love eating burger", searchWord = "burg"
    **Output:** 4
    **Explanation:** "burg" is prefix of "burger" which is the 4th word in the sentence.
    

**Example 2:**
    
    
    **Input:** sentence = "this problem is an easy problem", searchWord = "pro"
    **Output:** 2
    **Explanation:** "pro" is prefix of "problem" which is the 2nd and the 6th word in the sentence, but we return 2 as it's the minimal index.
    

**Example 3:**
    
    
    **Input:** sentence = "i am tired", searchWord = "you"
    **Output:** -1
    **Explanation:** "you" is not a prefix of any word in the sentence.
    

**Constraints:**

  * `1 <= sentence.length <= 100`
  * `1 <= searchWord.length <= 10`
  * `sentence` consists of lowercase English letters and spaces.
  * `searchWord` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1.java`](./Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires finding the first word in a sentence that starts with a given prefix (searchWord). A straightforward approach is to split the sentence into words and check each word from the beginning.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Split the sentence into an array of words using the space character as a delimiter.
2. Iterate through the array of words.
3. For each word, check if it starts with the searchWord using the startsWith() method.
4. If a match is found, return the 1-based index of the word.
5. If no match is found after checking all words, return -1.

**Complexity**

- Time complexity: O(n) [ ~ O(n*10) ]
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/solutions/6102262/)_

```java
import java.util.*;

public class Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1 {

    public int isPrefixOfWord(String sentence, String searchWord) {
        // List to store the words from the sentence
        List<String> wordsList = new ArrayList<>();
        // StringBuilder to build the current word
        StringBuilder currentWord = new StringBuilder();

        // Iterate through each character in the sentence
        for (char character : sentence.toCharArray()) {
            if (character != ' ') {
                // Append the character to the current word
                currentWord.append(character);
            } else {
                // If we encounter a space, add the current word to the list
                if (currentWord.length() > 0) {
                    wordsList.add(currentWord.toString());
                    currentWord.setLength(0); // Reset the StringBuilder
                }
            }
        }
        // Add the last word if the sentence doesn't end with a space
        if (currentWord.length() > 0) {
            wordsList.add(currentWord.toString());
        }

        // Iterate through the list of words to find the prefix match
        for (int wordIndex = 0; wordIndex < wordsList.size(); ++wordIndex) {
            String word = wordsList.get(wordIndex);
            if (word.length() >= searchWord.length()) {
                boolean isMatch = true;
                for (
                    int charIndex = 0;
                    charIndex < searchWord.length();
                    ++charIndex
                ) {
                    if (
                        word.charAt(charIndex) != searchWord.charAt(charIndex)
                    ) {
                        isMatch = false;
                        break;
                    }
                }
                if (isMatch) {
                    return wordIndex + 1; // Return 1-based index
                }
            }
        }
        return -1; // Return -1 if no match is found
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2.java`](./Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2.java)

```java
import java.util.*;

public class Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2 {

    public int isPrefixOfWord(String sentence, String searchWord) {
        // Check for invalid input
        if (
            sentence == null ||
            searchWord == null ||
            searchWord.length() > sentence.length()
        ) {
            return -1;
        }

        // Initialize the word position counter
        int currentWordPosition = 1;
        // Initialize the current index in the sentence
        int currentIndex = 0;
        // Get the length of the sentence
        int sentenceLength = sentence.length();

        // Loop through the sentence
        while (currentIndex < sentenceLength) {
            // Skip leading spaces
            while (
                currentIndex < sentenceLength &&
                sentence.charAt(currentIndex) == ' '
            ) {
                currentWordPosition++;
                while (
                    currentIndex < sentenceLength &&
                    sentence.charAt(currentIndex) == ' '
                ) {
                    currentIndex++;
                }
            }

            // Check if the current word starts with searchWord
            int matchCount = 0;
            while (
                currentIndex < sentenceLength &&
                matchCount < searchWord.length() &&
                sentence.charAt(currentIndex) == searchWord.charAt(matchCount)
            ) {
                currentIndex++;
                matchCount++;
            }

            // If the entire searchWord matches, return the current word position
            if (matchCount == searchWord.length()) {
                return currentWordPosition;
            }

            // Move to the end of the current word
            while (
                currentIndex < sentenceLength &&
                sentence.charAt(currentIndex) != ' '
            ) {
                currentIndex++;
            }
        }

        // If no match is found, return -1
        return -1;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3.java`](./Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3.java)

```java
import java.util.*;

public class Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3 {

    public int isPrefixOfWord(String sentence, String searchWord) {
        // Split the sentence into words
        String[] words = sentence.split(" ");
        // Iterate over the words with their positions
        for (int i = 0; i < words.length; i++) {
            // Check if the current word is long enough to contain the searchWord as a prefix
            // and if the prefix matches the searchWord
            if (
                words[i].length() >= searchWord.length() &&
                words[i].substring(0, searchWord.length()).equals(searchWord)
            ) {
                // If a match is found, return the current word position (adjusted to 1-based index)
                return i + 1;
            }
        }
        // If no match is found, return -1
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1455_check_if_a_word_occurs_as_a_prefix_of_any_word_in_a_sentence/java/Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach1Test.java)
- [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1455_check_if_a_word_occurs_as_a_prefix_of_any_word_in_a_sentence/java/Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach2Test.java)
- [`Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1455_check_if_a_word_occurs_as_a_prefix_of_any_word_in_a_sentence/java/Solution1455_CheckIfAWordOccursAsAPrefixOfAnyWordInASentence_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
