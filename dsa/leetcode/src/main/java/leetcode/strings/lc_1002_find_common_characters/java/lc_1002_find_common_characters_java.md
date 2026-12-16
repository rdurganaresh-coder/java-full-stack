<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1002 — Find Common Characters

### *Strings · Array, Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1002** | 🟢 Easy | Array, Hash Table, String | [`Solution1002_FindCommonCharacters.java`](./Solution1002_FindCommonCharacters.java) | [Open Problem](https://leetcode.com/problems/find-common-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string array `words`, return _an array of all characters that show up in all strings within the_`words` _(including duplicates)_. You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** words = ["bella","label","roller"]
    **Output:** ["e","l","l"]
    

**Example 2:**
    
    
    **Input:** words = ["cool","lock","cook"]
    **Output:** ["c","o"]
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 100`
  * `words[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1002_FindCommonCharacters.java`](./Solution1002_FindCommonCharacters.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires finding common characters that appear in all strings within the array, including duplicates. The approach leverages frequency counting for each character in the alphabet (from \'a\' to \'z\'). By comparing the character frequencies across all words, we can identify which characters appear in all the words and how many times they appear.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Initialize Frequency Array:**
   - Start by counting the frequency of each character in the first word. This will be our reference frequency array.

2. **Update Frequency Array:**
   - For each subsequent word, count the frequency of each character.
   - Update the reference frequency array to keep only the minimum frequency of each character seen so far. This ensures that the reference frequency array will ultimately represent the characters that are common to all words and the minimum number of times they appear in any word.

3. **Build Result:**
   - Iterate through the reference frequency array.
   - For each character that has a non-zero frequency, add it to the result list the number of times it appears in the reference frequency array.

**Step-by-Step Explanation**

Let\'s use the example input: `words = ["bella", "label", "roller"]`

**Step 1: Initialize Frequency Array**

First, count the frequency of each character in the first word `"bella"`.

| Character | Frequency |
|-----------|-----------|
| a         | 1         |
| b         | 1         |
| e         | 1         |
| l         | 2         |
| -         | 0         | (other characters)

**Step 2: Update Frequency Array with Each Subsequent Word**

**Word 2: `"label"`**

Count the frequency of each character in `"label"`:

| Character | Frequency |
|-----------|-----------|
| a         | 1         |
| b         | 1         |
| e         | 1         |
| l         | 2         |
| -         | 0         | (other characters)

Take the minimum frequency of each character between `"bella"` and `"label"`:

| Character | Frequency in "bella" | Frequency in "label" | Updated Frequency |
|-----------|-----------------------|----------------------|-------------------|
| a         | 1                     | 1                    | 1                 |
| b         | 1                     | 1                    | 1                 |
| e         | 1                     | 1                    | 1                 |
| l         | 2                     | 2                    | 2                 |
| -         | 0                     | 0                    | 0                 | (other characters)

**Word 3: `"roller"`**

Count the frequency of each character in `"roller"`:

| Character | Frequency |
|-----------|-----------|
| e         | 1         |
| l         | 2         |
| o         | 1         |
| r         | 2         |
| -         | 0         | (other characters)

Update the frequency array again by taking the minimum:

| Character | Frequency in "label" | Frequency in "roller" | Updated Frequency |
|-----------|-----------------------|-----------------------|-------------------|
| a         | 1                     | 0                     | 0                 |
| b         | 1                     | 0                     | 0                 |
| e         | 1                     | 1                     | 1                 |
| l         | 2                     | 2                     | 2                 |
| -         | 0                     | 0                     | 0                 | (other characters)

**Step 3: Build Result**

From the final frequency array, build the result list:

| Character | Frequency | Result List        |
|-----------|-----------|--------------------|
| e         | 1         | ["e"]              |
| l         | 2         | ["e", "l", "l"]    |
| -         | 0         |                    | (other characters)

**Final Result**

The common characters that show up in all strings within the array are `["e", "l", "l"]`.

**Summary Table**

Here\u2019s a summary of the frequency count after processing each word:

| Character | Initial ("bella") | After "label" | After "roller" |
|-----------|--------------------|---------------|----------------|
| a         | 1                  | 1             | 0              |
| b         | 1                  | 1             | 0              |
| e         | 1                  | 1             | 1              |
| l         | 2                  | 2             | 2              |
| o         | 0                  | 0             | 0              |
| r         | 0                  | 0             | 0              |
| -         | 0                  | 0             | 0              |

**Complexity**

- **Time Complexity:**
  - Counting characters in each word: O(n * m), where `n` is the number of words and `m` is the average length of the words.
  - Updating the reference frequency array: O(n * 26), since we compare 26 possible characters for each word.
  - Constructing the result list: O(26), iterating through the frequency array to build the result.
  - Overall, the time complexity is O(n * m), where `n` is the number of words and `m` is the length of the longest word.

- **Space Complexity:**
  - The space required for the frequency arrays is O(26) for each word.
  - Additional space for the result list depends on the number of common characters, which is O(m) in the worst case (though typically much smaller).
  - Overall, the space complexity is O(26) + O(m) = O(m).

_Explanation source: [original post](https://leetcode.com/problems/find-common-characters/solutions/5260842/)_

```java
import java.util.*;

public class Solution1002_FindCommonCharacters {

    public List<String> commonChars(String[] words) {
        int wordsSize = words.length;
        int[] commonCharacterCounts = new int[26];
        int[] currentCharacterCounts = new int[26];
        List<String> result = new ArrayList<>();

        // Initialize commonCharacterCounts with the characters from the first
        // word
        for (char ch : words[0].toCharArray()) {
            commonCharacterCounts[ch - 'a']++;
        }

        for (int i = 1; i < wordsSize; i++) {
            Arrays.fill(currentCharacterCounts, 0);

            // Count characters in the current word
            for (char ch : words[i].toCharArray()) {
                currentCharacterCounts[ch - 'a']++;
            }

            // Update the common character counts to keep the minimum counts
            for (int letter = 0; letter < 26; letter++) {
                commonCharacterCounts[letter] = Math.min(
                    commonCharacterCounts[letter],
                    currentCharacterCounts[letter]
                );
            }
        }

        // Collect the common characters based on the final counts
        for (int letter = 0; letter < 26; letter++) {
            for (
                int commonCount = 0;
                commonCount < commonCharacterCounts[letter];
                commonCount++
            ) {
                result.add(String.valueOf((char) (letter + 'a')));
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1002_FindCommonCharactersTest.java`](../../../../../../test/java/leetcode/strings/lc_1002_find_common_characters/java/Solution1002_FindCommonCharactersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
