[← Back to Backtracking](../../README.md)

# 🧩 #79 — Word Search (Python)

## 📖 Problem Statement

Given an `m x n` grid of characters `board` and a string `word`, return `true` _if_ `word` _exists in the grid_.

The word can be constructed from letters of sequentially adjacent cells, where adjacent cells are horizontally or vertically neighboring. The same letter cell may not be used more than once.

**Example 1:**

![](../java/images/lc_0079_word_search_img1.jpg)
    
    
    **Input:** board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
    **Output:** true
    

**Example 2:**

![](../java/images/lc_0079_word_search_img2.jpg)
    
    
    **Input:** board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "SEE"
    **Output:** true
    

**Example 3:**

![](../java/images/lc_0079_word_search_img3.jpg)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution0079_WordSearch_test.py`](../../../../../../test/python/backtracking/lc_0079_word_search/Solution0079_WordSearch_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0079_WordSearch.py`](./Solution0079_WordSearch.py)

```python
class Solution0079_WordSearch:
    def exist(self, board: List[List[str]], word: str) -> bool:
        ROWS, COLS = len(board), len(board[0])
        path = set()

        def dfs(r, c, i):
            if i == len(word):
                return True
            if (
                min(r, c) < 0
                or r >= ROWS
                or c >= COLS
                or word[i] != board[r][c]
                or (r, c) in path
            ):
                return False
            path.add((r, c))
            res = (
                dfs(r + 1, c, i + 1)
                or dfs(r - 1, c, i + 1)
                or dfs(r, c + 1, i + 1)
                or dfs(r, c - 1, i + 1)
            )
            path.remove((r, c))
            return res

        # To prevent TLE,reverse the word if frequency of the first letter is more than the last letter's
        count = sum(map(Counter, board), Counter())
        if count[word[0]] > count[word[-1]]:
            word = word[::-1]
            
        for r in range(ROWS):
            for c in range(COLS):
                if dfs(r, c, 0):
                    return True
        return False

    # O(n * m * 4^n)
```
