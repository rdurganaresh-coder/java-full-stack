<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1408 — String Matching in an Array

### *Strings · Array, String, String Matching*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1408** | 🟢 Easy | Array, String, String Matching | [`Solution1408_StringMatchingInAnArray_Approach1.java`](./Solution1408_StringMatchingInAnArray_Approach1.java) · [`Solution1408_StringMatchingInAnArray_Approach2.java`](./Solution1408_StringMatchingInAnArray_Approach2.java) · [`Solution1408_StringMatchingInAnArray_Approach3.java`](./Solution1408_StringMatchingInAnArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/string-matching-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of string `words`, return all strings in __`words` __ that are a substring of another word. You can return the answer in **any order**.

**Example 1:**
    
    
    **Input:** words = ["mass","as","hero","superhero"]
    **Output:** ["as","hero"]
    **Explanation:** "as" is substring of "mass" and "hero" is substring of "superhero".
    ["hero","as"] is also a valid answer.
    

**Example 2:**
    
    
    **Input:** words = ["leetcode","et","code"]
    **Output:** ["et","code"]
    **Explanation:** "et", "code" are substring of "leetcode".
    

**Example 3:**
    
    
    **Input:** words = ["blue","green","bu"]
    **Output:** []
    **Explanation:** No string of words is substring of another string.
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 30`
  * `words[i]` contains only lowercase English letters.
  * All the strings of `words` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1408_StringMatchingInAnArray_Approach1.java`](./Solution1408_StringMatchingInAnArray_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**🧠 Intuition**

The task is to identify words in a list that are substrings of other words. The key insight is that shorter words are more likely to appear as substrings in longer words. By sorting the list by word length (in descending order), we can prioritize checking longer words first, reducing redundant comparisons.

---
**Telegram for resource**

https://t.me/leetmath
**8 jan solution**

https://shorturl.at/htaPb

**🔍 Approach**

**Step-by-Step Process**

1. **Sort Words by Length**:
   - Start by sorting the words in descending order of length. This ensures longer words are processed before shorter ones.
   - **Example**: Given `["mass", "as", "hero", "superhero"]`, after sorting:
     `["superhero", "hero", "mass", "as"]`.

2. **Nested Comparison**:
   - For each word, compare it with all shorter words in the list. Check if the shorter word is a substring of the current word.
   - **Example**: Compare `"superhero"` with `"hero"`, `"mass"` `"as"` and  `"hero"` with `"mass"` ans `as` ans so on.

3. **Collect Results**:
   - Add any matching shorter words to a result list.

4. **Remove Duplicates**:
   - Since a word may appear as a substring in multiple longer words, deduplicate the result list using sorting and the `unique` function.
- or we can directly break from ineer loop like shown in method 1.
---

**Working Example**

**Input**

`["mass", "as", "hero", "superhero"]`

**Execution Steps**

1. **Sort Words**:
   Sorted order: `["superhero", "hero", "mass", "as"]`.

2. **Nested Comparison**:
   - Compare `"superhero"` with:
     - `"hero"`: Match! Add `"hero"` to results.
     - `"mass"`: No match.
     - `"as"`: No Match.
   - Compare `"hero"` with:
     - `"mass"`: No match.
     - `"as"`: No match.
   - Compare `"mass"` with:
     - `"as"`: Match! Add `"as"` to results.
   - `"as"` has no shorter words to compare.

3. **Results Before Deduplication**:
   `["hero", "as"]`.

4. **Remove Duplicates**:
   After deduplication: `["as", "hero"]`.

**Output**

`["as", "hero"]`

---

**📊 Complexity**

- **Time Complexity**:
  1. Sorting words by length: $$O(n \log n)$$
  2. Nested comparison: $$O(n^2 \cdot m)$$, where $$n$$ is the number of words and $$m$$ is the average length of words.
  3. Deduplication: $$O(r \log r)$$, where $$r$$ is the size of the result vector.
  **Overall**: $$O(n^2 \cdot m)$$ in the worst case.

- **Space Complexity**:
  - Result vector requires $$O(r)$$ space.
  **Overall**: $$O(r)$$.

---

**💻 Code**

**Using KMP**

_Explanation source: [original post](https://leetcode.com/problems/string-matching-in-an-array/solutions/6241804/)_

```java
import java.util.*;

public class Solution1408_StringMatchingInAnArray_Approach1 {

    public List<String> stringMatching(String[] words) {
        List<String> matchingWords = new ArrayList<>();

        // Iterate through each word in the input array.
        for (
            int currentWordIndex = 0;
            currentWordIndex < words.length;
            currentWordIndex++
        ) {
            // Compare the current word with all other words.
            for (
                int otherWordIndex = 0;
                otherWordIndex < words.length;
                otherWordIndex++
            ) {
                if (currentWordIndex == otherWordIndex) continue; // Skip comparing the word with itself.

                // Check if the current word is a substring of another word.
                if (
                    isSubstringOf(
                        words[currentWordIndex],
                        words[otherWordIndex]
                    )
                ) {
                    matchingWords.add(words[currentWordIndex]); // Add it to the result list if true.
                    break; // No need to check further for this word.
                }
            }
        }

        return matchingWords;
    }

    // Helper function to check if `sub` is a substring of `main`.
    private boolean isSubstringOf(String sub, String main) {
        // Loop through possible starting indices in `main`.
        for (int startIndex = 0; startIndex < main.length(); startIndex++) {
            boolean subFits = true;

            // Check if the substring matches from the current start index.
            for (int subIndex = 0; subIndex < sub.length(); subIndex++) {
                if (
                    startIndex + subIndex >= main.length() ||
                    main.charAt(startIndex + subIndex) != sub.charAt(subIndex)
                ) {
                    subFits = false; // The substring doesn't match.
                    break; // No need to continue further for this start index.
                }
            }

            if (subFits) {
                return true; // Found a match, return true.
            }
        }

        return false; // No match found.
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1408_StringMatchingInAnArray_Approach2.java`](./Solution1408_StringMatchingInAnArray_Approach2.java)

```java
import java.util.*;

public class Solution1408_StringMatchingInAnArray_Approach2 {

    public List<String> stringMatching(String[] words) {
        List<String> matchingWords = new ArrayList<>();

        // Iterate through each word in the input array.
        for (
            int currentWordIndex = 0;
            currentWordIndex < words.length;
            currentWordIndex++
        ) {
            int[] lps = computeLPSArray(words[currentWordIndex]);
            // Compare the current word with all other words.
            for (
                int otherWordIndex = 0;
                otherWordIndex < words.length;
                otherWordIndex++
            ) {
                if (currentWordIndex == otherWordIndex) continue; // Skip comparing the word with itself.

                // Check if the current word is a substring of another word.
                if (
                    isSubstringOf(
                        words[currentWordIndex],
                        words[otherWordIndex],
                        lps
                    )
                ) {
                    matchingWords.add(words[currentWordIndex]); // Add it to the result list if true.
                    break; // No need to check further for this word.
                }
            }
        }

        return matchingWords;
    }

    // Function to compute the LPS (Longest Prefix Suffix) array for the substring 'sub'.
    private int[] computeLPSArray(String sub) {
        int[] lps = new int[sub.length()];
        int currentIndex = 1;
        int len = 0;

        while (currentIndex < sub.length()) {
            if (sub.charAt(currentIndex) == sub.charAt(len)) {
                len++;
                lps[currentIndex] = len;
                currentIndex++;
            } else {
                if (len > 0) {
                    len = lps[len - 1]; // Backtrack using LPS array to find a shorter match.
                } else {
                    currentIndex++;
                }
            }
        }
        return lps;
    }

    // Function to check if 'sub' is a substring of 'main' using the KMP algorithm.
    private boolean isSubstringOf(String sub, String main, int[] lps) {
        int mainIndex = 0;
        int subIndex = 0;

        while (mainIndex < main.length()) {
            if (main.charAt(mainIndex) == sub.charAt(subIndex)) {
                mainIndex++;
                subIndex++;
                if (subIndex == sub.length()) return true; // Found a match.
            } else {
                if (subIndex > 0) {
                    subIndex = lps[subIndex - 1]; // Use the LPS to skip unnecessary comparisons.
                } else {
                    mainIndex++;
                }
            }
        }
        return false; // No match found.
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1408_StringMatchingInAnArray_Approach3.java`](./Solution1408_StringMatchingInAnArray_Approach3.java)

```java
import java.util.*;

public class Solution1408_StringMatchingInAnArray_Approach3 {

    class TrieNode {

        // Tracks how many times this substring appears in the Trie.
        int frequency;
        // Maps characters to their respective child nodes.
        Map<Character, TrieNode> childNodes;

        TrieNode() {
            frequency = 0;
            childNodes = new HashMap<>();
        }
    }

    public List<String> stringMatching(String[] words) {
        List<String> matchingWords = new ArrayList<>();
        TrieNode root = new TrieNode(); // Initialize the root of the Trie.

        // Insert all suffixes of each word into the Trie.
        for (String word : words) {
            for (int startIndex = 0; startIndex < word.length(); startIndex++) {
                // Insert each suffix starting from index startIndex.
                insertWord(root, word.substring(startIndex));
            }
        }

        // Check each word to see if it exists as a substring in the Trie.
        for (String word : words) {
            if (isSubstring(root, word)) {
                matchingWords.add(word);
            }
        }

        return matchingWords;
    }

    private void insertWord(TrieNode root, String word) {
        TrieNode currentNode = root;
        for (char c : word.toCharArray()) {
            // If the character already exists as a child node, move to it.
            currentNode.childNodes.putIfAbsent(c, new TrieNode());
            currentNode = currentNode.childNodes.get(c);
            currentNode.frequency++; // Increment the frequency of the node.
        }
    }

    private boolean isSubstring(TrieNode root, String word) {
        TrieNode currentNode = root;
        for (char c : word.toCharArray()) {
            // Traverse the Trie following the characters of the word.
            currentNode = currentNode.childNodes.get(c);
        }
        // A word is a substring if its frequency in the Trie is greater than 1.
        return currentNode.frequency > 1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1408_StringMatchingInAnArray_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_1408_string_matching_in_an_array/java/Solution1408_StringMatchingInAnArray_Approach1Test.java)
- [`Solution1408_StringMatchingInAnArray_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_1408_string_matching_in_an_array/java/Solution1408_StringMatchingInAnArray_Approach2Test.java)
- [`Solution1408_StringMatchingInAnArray_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_1408_string_matching_in_an_array/java/Solution1408_StringMatchingInAnArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
