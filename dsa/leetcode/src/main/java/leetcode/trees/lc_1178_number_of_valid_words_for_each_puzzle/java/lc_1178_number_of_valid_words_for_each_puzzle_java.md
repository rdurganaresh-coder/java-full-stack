<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #1178 — Number of Valid Words for Each Puzzle

### *Trees & Tries · Array, Hash Table, String, Bit Manipulation, Trie*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1178** | 🔴 Hard | Array, Hash Table, String, Bit Manipulation, Trie | [`Solution1178_NumberOfValidWordsForEachPuzzle.java`](./Solution1178_NumberOfValidWordsForEachPuzzle.java) | [Open Problem](https://leetcode.com/problems/number-of-valid-words-for-each-puzzle/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

With respect to a given `puzzle` string, a `word` is _valid_ if both the following conditions are satisfied: 

  * `word` contains the first letter of `puzzle`.
  * For each letter in `word`, that letter is in `puzzle`. 
    * For example, if the puzzle is `"abcdefg"`, then valid words are `"faced"`, `"cabbage"`, and `"baggage"`, while
    * invalid words are `"beefed"` (does not include `'a'`) and `"based"` (includes `'s'` which is not in the puzzle).

Return _an array_`answer` _, where_`answer[i]`_is the number of words in the given word list_`words` _that is valid with respect to the puzzle_`puzzles[i]`. 

**Example 1:**
    
    
    **Input:** words = ["aaaa","asas","able","ability","actt","actor","access"], puzzles = ["aboveyz","abrodyz","abslute","absoryz","actresz","gaswxyz"]
    **Output:** [1,1,3,2,4,0]
    **Explanation:** 
    1 valid word for "aboveyz" : "aaaa" 
    1 valid word for "abrodyz" : "aaaa"
    3 valid words for "abslute" : "aaaa", "asas", "able"
    2 valid words for "absoryz" : "aaaa", "asas"
    4 valid words for "actresz" : "aaaa", "asas", "actt", "access"
    There are no valid words for "gaswxyz" cause none of the words in the list contains letter 'g'.
    

**Example 2:**
    
    
    **Input:** words = ["apple","pleas","please"], puzzles = ["aelwxyz","aelpxyz","aelpsxy","saelpxy","xaelpsy"]
    **Output:** [0,1,3,2,0]
    

**Constraints:**

  * `1 <= words.length <= 10^5`
  * `4 <= words[i].length <= 50`
  * `1 <= puzzles.length <= 10^4`
  * `puzzles[i].length == 7`
  * `words[i]` and `puzzles[i]` consist of lowercase English letters.
  * Each `puzzles[i] `does not contain repeated characters.

---

## ☕ Java Solutions

### 💡 Approach 1: Create bitmask of each word and store in map. Create bitmask of each puzzle and compare — [`Solution1178_NumberOfValidWordsForEachPuzzle.java`](./Solution1178_NumberOfValidWordsForEachPuzzle.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-valid-words-for-each-puzzle/solutions/7279935/)_

```java
import java.util.*;

public class Solution1178_NumberOfValidWordsForEachPuzzle {
    public List<Integer> findNumOfValidWords(String[] words, String[] puzzles) {
        Map<Integer, Integer> wordsBitMask = new HashMap();
        for(String word: words){
            int wordMaskBit = 0;
            for(char ch : word.toCharArray()){
                int charIndex = ch - 'a'; // get char index
                int charBit = 1 << charIndex; // git bit value of each charIndex
                wordMaskBit = wordMaskBit | charBit; // Append Bit to mask
            }
            wordsBitMask.put(wordMaskBit, wordsBitMask.getOrDefault(wordMaskBit, 0) + 1);
        }

        List<Integer> result = new ArrayList();

        for(String puzzle:puzzles){
            char firstChar = puzzle.charAt(0);
            int firstCharIndex = firstChar - 'a';
            int firstCharBit = 1 << firstCharIndex;

            int puzzleMaskBit = 0;
            for(char ch : puzzle.toCharArray()){
                int charIndex = ch - 'a'; // get char index
                int charBit = 1 << charIndex; // git bit value of each charIndex
                puzzleMaskBit = puzzleMaskBit | charBit; // Append charBit to puzzleMaskBit
            }

            int validWordsCount = 0;
            for(int wordMaskBit:wordsBitMask.keySet()){
                // Bitwise AND to check if first char bit is present in wordMaskBit
                // It is keeping common values between the two.
                // If first char exists, the return value will be firstCharBit
                boolean containsFirstChar = (wordMaskBit & firstCharBit) == firstCharBit;

                // Bitwise AND to check if all chars from puzzle are present in wordMaskBit
                // if all chars from puzzle are present, the number produced by the Bitwise AND will be same as the wordMaskBit
                // it is keeping all the common values between the two.
                boolean containsAllCharsFromPuzzle = (wordMaskBit & puzzleMaskBit) == wordMaskBit;

                if(containsFirstChar && containsAllCharsFromPuzzle){
                    validWordsCount = validWordsCount + wordsBitMask.get(wordMaskBit);
                }
            }

            result.add(validWordsCount);
        }

        return result;

    }

    // Too Slow
    // public List<Integer> findNumOfValidWords(String[] words, String[] puzzles) {
    //     List<Integer> result = new ArrayList();

    //     for(String puzzle : puzzles){
    //         int validWordCountForPuzzle = 0;
    //         Character firstChar = puzzle.charAt(0);
    //         for(String word:words){
    //             // Condition 1
    //             if(word.contains(String.valueOf(firstChar))){
    //                 boolean validWord = false;
    //                 for(char ch : word.toCharArray()){
    //                     if(puzzle.contains(String.valueOf(ch))){
    //                        validWord = true;
    //                     } else {
    //                         validWord = false;
    //                         break;
    //                     }
    //                 }
    //                 if(validWord){
    //                     validWordCountForPuzzle++;
    //                 }
    //             }
    //         }
    //         result.add(validWordCountForPuzzle);
    //     }
    //     return result;
    // }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1178_NumberOfValidWordsForEachPuzzleTest.java`](../../../../../../test/java/leetcode/trees/lc_1178_number_of_valid_words_for_each_puzzle/java/Solution1178_NumberOfValidWordsForEachPuzzleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
