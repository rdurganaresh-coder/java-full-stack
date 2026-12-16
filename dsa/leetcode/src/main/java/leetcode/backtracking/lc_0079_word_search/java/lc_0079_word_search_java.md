<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #79 — Word Search

### *Backtracking · Array, String, Backtracking, Depth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#79** | 🟡 Medium | Array, String, Backtracking, Depth-First Search, Matrix | [`Solution0079_WordSearch.java`](./Solution0079_WordSearch.java) | [Open Problem](https://leetcode.com/problems/word-search/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` grid of characters `board` and a string `word`, return `true` _if_ `word` _exists in the grid_.

The word can be constructed from letters of sequentially adjacent cells, where adjacent cells are horizontally or vertically neighboring. The same letter cell may not be used more than once.

**Example 1:**

![](./images/lc_0079_word_search_img1.jpg)
    
    
    **Input:** board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
    **Output:** true
    

**Example 2:**

![](./images/lc_0079_word_search_img2.jpg)
    
    
    **Input:** board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "SEE"
    **Output:** true
    

**Example 3:**

![](./images/lc_0079_word_search_img3.jpg)
    
    
    **Input:** board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCB"
    **Output:** false
    

**Constraints:**

  * `m == board.length`
  * `n = board[i].length`
  * `1 <= m, n <= 6`
  * `1 <= word.length <= 15`
  * `board` and `word` consists of only lowercase and uppercase English letters.



**Follow up:** Could you use search pruning to make your solution faster with a larger `board`?

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0079_WordSearch.java`](./Solution0079_WordSearch.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

**The problem can be solved by traversing the grid and performing a depth-first search (DFS) for each possible starting position. At each cell, we check if the current character matches the corresponding character of the word. If it does, we explore all four directions (up, down, left, right) recursively until we find the complete word or exhaust all possibilities.**

---

**Approach**

**1. Implement a recursive function `backtrack` that takes the current position `(i, j)` in the grid and the current index `k` of the word.**

**2.Base cases**

 - ##### If `k` equals the length of the word, return `True`, indicating that the word has been found.
 - ##### If the current position `(i, j)` is out of the grid boundaries or the character at `(i, j)` does not match the character at index `k` of the word, return `False`.
**3.Mark the current cell as visited by changing its value or marking it as empty.**

**4. Recursively explore all four directions (up, down, left, right) by calling `backtrack` with updated positions `(i+1, j), (i-1, j), (i, j+1), and (i, j-1)`.**

**5.If any recursive call returns `True`, indicating that the word has been found, return `True`.**

**6. If none of the recursive calls returns `True`, reset the current cell to its original value and return `False`.**

**7. Iterate through all cells in the grid and call the `backtrack` function for each cell. If any call returns `True`, return `True`, indicating that the word exists in the grid. Otherwise, return `False`.**

---

**Complexity**

- ## Time complexity:
**$$O(m * n * 4^l)$$, where m and n are the dimensions of the grid and l is the length of the word. The $$4^l$$ factor represents the maximum number of recursive calls we may have to make for each starting cell.**

- ## Space complexity:
**$$O(l)$$, where l is the length of the word. The space complexity is primarily due to the recursive stack depth during the DFS traversal.**

---

_Explanation source: [original post](https://leetcode.com/problems/word-search/solutions/4965052/)_

```java
import java.util.*;

//This is a typical backtracking problem similar to Number of Islands.
//In number of Isalnds, we sinked the islands. Here, we will do the same by adding changing the value of the char.
//I added 100 because it will exceed the ascii limit for characters and will change it to some ascii value which is not an alphabet.

public class Solution0079_WordSearch {

    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (check(board, word, i, j, m, n, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean check(
        char[][] board,
        String word,
        int i,
        int j,
        int m,
        int n,
        int cur
    ) {
        if (cur >= word.length()) return true;
        if (
            i < 0 ||
            j < 0 ||
            i >= m ||
            j >= n ||
            board[i][j] != word.charAt(cur)
        ) return false;
        boolean exist = false;
        if (board[i][j] == word.charAt(cur)) {
            board[i][j] += 100;
            exist =
                check(board, word, i + 1, j, m, n, cur + 1) ||
                check(board, word, i, j + 1, m, n, cur + 1) ||
                check(board, word, i - 1, j, m, n, cur + 1) ||
                check(board, word, i, j - 1, m, n, cur + 1);
            board[i][j] -= 100;
        }
        return exist;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0079_WordSearchTest.java`](../../../../../../test/java/leetcode/backtracking/lc_0079_word_search/java/Solution0079_WordSearchTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
