<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1255 — Maximum Score Words Formed by Letters

### *Dynamic Programming · Array, Hash Table, String, Dynamic Programming, Backtracking, Bit Manipulation, Counting, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1255** | 🔴 Hard | Array, Hash Table, String, Dynamic Programming, Backtracking, Bit Manipulation, Counting, Bitmask | [`Solution1255_MaximumScoreWordsFormedByLetters_Approach1.java`](./Solution1255_MaximumScoreWordsFormedByLetters_Approach1.java) · [`Solution1255_MaximumScoreWordsFormedByLetters_Approach2.java`](./Solution1255_MaximumScoreWordsFormedByLetters_Approach2.java) · [`Solution1255_MaximumScoreWordsFormedByLetters_Approach3.java`](./Solution1255_MaximumScoreWordsFormedByLetters_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-score-words-formed-by-letters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a list of `words`, list of single `letters` (might be repeating) and `score` of every character.

Return the maximum score of **any** valid set of words formed by using the given letters (`words[i]` cannot be used two or more times).

It is not necessary to use all characters in `letters` and each letter can only be used once. Score of letters `'a'`, `'b'`, `'c'`, ... ,`'z'` is given by `score[0]`, `score[1]`, ... , `score[25]` respectively.

**Example 1:**
    
    
    **Input:** words = ["dog","cat","dad","good"], letters = ["a","a","c","d","d","d","g","o","o"], score = [1,0,9,5,0,0,3,0,0,0,0,0,0,0,2,0,0,0,0,0,0,0,0,0,0,0]
    **Output:** 23
    **Explanation:**
    Score  a=1, c=9, d=5, g=3, o=2
    Given letters, we can form the words "dad" (5+1+5) and "good" (3+2+2+5) with a score of 23.
    Words "dad" and "dog" only get a score of 21.

**Example 2:**
    
    
    **Input:** words = ["xxxz","ax","bx","cx"], letters = ["z","a","b","c","x","x","x"], score = [4,4,4,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,5,0,10]
    **Output:** 27
    **Explanation:**
    Score  a=4, b=4, c=4, x=5, z=10
    Given letters, we can form the words "ax" (4+5), "bx" (4+5) and "cx" (4+5) with a score of 27.
    Word "xxxz" only get a score of 25.

**Example 3:**
    
    
    **Input:** words = ["leetcode"], letters = ["l","e","t","c","o","d"], score = [0,0,1,1,1,0,0,0,0,0,0,1,0,0,1,0,0,0,0,1,0,0,0,0,0,0]
    **Output:** 0
    **Explanation:**
    Letter "e" can only be used once.

**Constraints:**

  * `1 <= words.length <= 14`
  * `1 <= words[i].length <= 15`
  * `1 <= letters.length <= 100`
  * `letters[i].length == 1`
  * `score.length == 26`
  * `0 <= score[i] <= 10`
  * `words[i]`, `letters[i]` contains only lower case English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1255_MaximumScoreWordsFormedByLetters_Approach1.java`](./Solution1255_MaximumScoreWordsFormedByLetters_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Similar to 78. Subsets, use backtrack to solve the problem.

_Explanation source: [original post](https://leetcode.com/problems/maximum-score-words-formed-by-letters/solutions/425129/)_

```java
import java.util.*;

public class Solution1255_MaximumScoreWordsFormedByLetters_Approach1 {

    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int W = words.length;
        // Count how many times each letter occurs
        int[] freq = new int[26];
        for (char c : letters) {
            freq[c - 'a']++;
        }
        int maxScore = 0;
        // Iterate over every subset of words
        int[] subsetLetters = new int[26];
        for (int mask = 0; mask < 1 << W; mask++) {
            // Reset the subsetLetters array
            Arrays.fill(subsetLetters, 0);
            for (int i = 0; i < W; i++) {
                if ((mask & (1 << i)) > 0) {
                    // Count the letters in this word
                    int L = words[i].length();
                    for (int j = 0; j < L; j++) {
                        subsetLetters[words[i].charAt(j) - 'a']++;
                    }
                }
            }
            maxScore = Math.max(
                maxScore,
                subsetScore(subsetLetters, score, freq)
            );
        }
        return maxScore;
    }

    private int subsetScore(int[] subsetLetters, int[] score, int[] freq) {
        int totalScore = 0;
        // Calculate score of subset
        for (int c = 0; c < 26; c++) {
            totalScore += subsetLetters[c] * score[c];
            // Check if we have enough of each letter to build this subset of words
            if (subsetLetters[c] > freq[c]) {
                return 0;
            }
        }
        return totalScore;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1255_MaximumScoreWordsFormedByLetters_Approach2.java`](./Solution1255_MaximumScoreWordsFormedByLetters_Approach2.java)

```java
import java.util.*;

public class Solution1255_MaximumScoreWordsFormedByLetters_Approach2 {

    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int W = words.length;
        // Count how many times each letter occurs
        freq = new int[26];
        for (char c : letters) {
            freq[c - 'a']++;
        }
        maxScore = 0;
        check(W - 1, words, score, new int[26], 0);
        return maxScore;
    }

    // Check if adding this word exceeds the frequency of any letter
    private boolean isValidWord(int[] subsetLetters) {
        for (int c = 0; c < 26; c++) {
            if (freq[c] < subsetLetters[c]) {
                return false;
            }
        }
        return true;
    }

    private int maxScore;
    private int[] freq;

    private void check(
        int w,
        String[] words,
        int[] score,
        int[] subsetLetters,
        int totalScore
    ) {
        if (w == -1) {
            // If all words have been iterated, check the score of this subset
            maxScore = Math.max(maxScore, totalScore);
            return;
        }
        // Not adding words[w] to the current subset
        check(w - 1, words, score, subsetLetters, totalScore);
        // Adding words[w] to the current subset
        int L = words[w].length();
        for (int i = 0; i < L; i++) {
            int c = words[w].charAt(i) - 'a';
            subsetLetters[c]++;
            totalScore += score[c];
        }

        if (isValidWord(subsetLetters)) {
            // Consider the next word if this subset is still valid
            check(w - 1, words, score, subsetLetters, totalScore);
        }
        // Rollback effects of this word
        for (int i = 0; i < L; i++) {
            int c = words[w].charAt(i) - 'a';
            subsetLetters[c]--;
            totalScore -= score[c];
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1255_MaximumScoreWordsFormedByLetters_Approach3.java`](./Solution1255_MaximumScoreWordsFormedByLetters_Approach3.java)

```java
import java.util.*;

public class Solution1255_MaximumScoreWordsFormedByLetters_Approach3 {
    public int maxScoreWords(String[] words, char[] letters, int[] score) {
        int[] letterCount = new int[26];
        for (char letter : letters) {
            letterCount[letter - 'a'] += 1;
        }
        return backtrack(0, words, score, letterCount);
    }

    private int backtrack(int i, String[] words, int[] score, int[] letterCount) {
        if (i == words.length) {
            return 0;
        }
        int res = backtrack(i + 1, words, score, letterCount);
        String word = words[i];
        if (canFormWord(word, letterCount)) {
            for (char ch : word.toCharArray()) {
                letterCount[ch - 'a'] -= 1;
            }
            res = Math.max(res, getScore(word, score) + backtrack(i + 1, words, score, letterCount));
            for (char ch : word.toCharArray()) {
                letterCount[ch - 'a'] += 1;
            }
        }
        return res;
    }

    private boolean canFormWord(String word, int[] letterCount) {
        int[] wordCount = new int[26];
        for (char ch : word.toCharArray()) {
            wordCount[ch - 'a'] += 1;
        }
        for (int i = 0; i < 26; i++) {
            if (wordCount[i] > letterCount[i]) {
                return false;
            }
        }
        return true;
    }

    private int getScore(String word, int[] score) {
        int total = 0;
        for (char ch : word.toCharArray()) {
            total += score[ch - 'a'];
        }
        return total;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1255_MaximumScoreWordsFormedByLetters_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1255_maximum_score_words_formed_by_letters/java/Solution1255_MaximumScoreWordsFormedByLetters_Approach1Test.java)
- [`Solution1255_MaximumScoreWordsFormedByLetters_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1255_maximum_score_words_formed_by_letters/java/Solution1255_MaximumScoreWordsFormedByLetters_Approach2Test.java)
- [`Solution1255_MaximumScoreWordsFormedByLetters_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1255_maximum_score_words_formed_by_letters/java/Solution1255_MaximumScoreWordsFormedByLetters_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
