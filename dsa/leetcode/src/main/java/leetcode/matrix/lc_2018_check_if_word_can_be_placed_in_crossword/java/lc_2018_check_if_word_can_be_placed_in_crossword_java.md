<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2018 — Check if Word Can Be Placed In Crossword

### *Matrices & Grids · Array, Matrix, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2018** | 🟡 Medium | Array, Matrix, Enumeration | [`Solution2018_CheckIfWordCanBePlacedInCrossword.java`](./Solution2018_CheckIfWordCanBePlacedInCrossword.java) | [Open Problem](https://leetcode.com/problems/check-if-word-can-be-placed-in-crossword/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix `board`, representing the**current** state of a crossword puzzle. The crossword contains lowercase English letters (from solved words), `' '` to represent any **empty** cells, and `'#'` to represent any **blocked** cells.

A word can be placed**horizontally** (left to right **or** right to left) or **vertically** (top to bottom **or** bottom to top) in the board if:

  * It does not occupy a cell containing the character `'#'`.
  * The cell each letter is placed in must either be `' '` (empty) or **match** the letter already on the `board`.
  * There must not be any empty cells `' '` or other lowercase letters **directly left or right****** of the word if the word was placed **horizontally**.
  * There must not be any empty cells `' '` or other lowercase letters **directly above or below** the word if the word was placed **vertically**.



Given a string `word`, return `true` _if_`word` _can be placed in_`board` _, or_`false` _**otherwise**_.

**Example 1:**

![](./images/lc_2018_check_if_word_can_be_placed_in_crossword_img1.png)
    
    
    **Input:** board = [["#", " ", "#"], [" ", " ", "#"], ["#", "c", " "]], word = "abc"
    **Output:** true
    **Explanation:** The word "abc" can be placed as shown above (top to bottom).
    

**Example 2:**

![](./images/lc_2018_check_if_word_can_be_placed_in_crossword_img2.png)
    
    
    **Input:** board = [[" ", "#", "a"], [" ", "#", "c"], [" ", "#", "a"]], word = "ac"
    **Output:** false
    **Explanation:** It is impossible to place the word because there will always be a space/letter above or below it.

**Example 3:**

![](./images/lc_2018_check_if_word_can_be_placed_in_crossword_img3.png)
    
    
    **Input:** board = [["#", " ", "#"], [" ", " ", "#"], ["#", " ", "c"]], word = "ca"
    **Output:** true
    **Explanation:** The word "ca" can be placed as shown above (right to left). 
    

**Constraints:**

  * `m == board.length`
  * `n == board[i].length`
  * `1 <= m * n <= 2 * 10^5`
  * `board[i][j]` will be `' '`, `'#'`, or a lowercase English letter.
  * `1 <= word.length <= max(m, n)`
  * `word` will contain only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2018_CheckIfWordCanBePlacedInCrossword.java`](./Solution2018_CheckIfWordCanBePlacedInCrossword.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Intution, at every element on teh board check if word can be placed in anoy of the 4 directions.
1. Base condition, the start char should not be \'#\'
2. When placing the word in right direction horizontally, the letter on the left of the start should be valid.
\t* Valid means, it should not be any empty cells \' \' or other lowercase letters. It should either be out of range else it should be \'#\'
3. Do a DFS in a given direction, and keep matching the charectors in board with word.

Time: O(m*n*l), m*n is the array rows, and cols. And L being the length of the word.

_Explanation source: [original post](https://leetcode.com/problems/check-if-word-can-be-placed-in-crossword/solutions/1486448/)_

```java
import java.util.*;

public class Solution2018_CheckIfWordCanBePlacedInCrossword {
    public boolean placeWordInCrossword(char[][] board, String word) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2018_CheckIfWordCanBePlacedInCrosswordTest.java`](../../../../../../test/java/leetcode/matrix/lc_2018_check_if_word_can_be_placed_in_crossword/java/Solution2018_CheckIfWordCanBePlacedInCrosswordTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
