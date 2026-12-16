[← Back to Matrices & Grids](../../README.md)

# 🧩 #419 — Battleships in a Board (Python)

## 📖 Problem Statement

You are given an `m x n` matrix `board` where each cell is part of a battleship `'X'` or empty `'.'`, return the number of the **battleships** on `board`.

**Battleships** can only be placed horizontally or vertically on `board`. In other words, they can only be made of the shape `1 x k` (`1` row, `k` columns) or `k x 1` (`k` rows, `1` column), where `k` can be of any size. At least one horizontal or vertical cell separates between two battleships (i.e., there are no adjacent battleships).

**Example 1:**

![](../java/images/lc_0419_battleships_in_a_board_img1.png)
    
    
    **Input:** board = [["X",".",".","X"],[".",".",".","X"],[".",".",".","X"]]
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** board = [["."]]
    **Output:** 0
    

**Constraints:**

  * `m == board.length`
  * `n == board[i].length`
  * `1 <= m, n <= 200`
  * `board[i][j]` is either `'.'` or `'X'`.



**Follow up:** Could you do it in one-pass, using only `O(1)` extra memory and without modifying the values `board`?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0419_BattleshipsInABoard_test.py`](../../../../../../test/python/matrix/lc_0419_battleships_in_a_board/Solution0419_BattleshipsInABoard_test.py)

### 🐍 Python 1: O(n) time complexity and  O(1) extra memory — [`Solution0419_BattleshipsInABoard.py`](./Solution0419_BattleshipsInABoard.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The key observation in this problem is that battleships are only placed either horizontally or vertically and are always separated by at least one empty cell (`.`). This means that every battleship's first occurrence in traversal should be counted, while subsequent connected cells should be ignored.

**Approach**

<!-- Describe your approach to solving the problem. -->
We traverse the board cell by cell. When we encounter a battleship (`'X'`), we check whether it is the start of a new battleship:
- If there is another `'X'` directly above it (`board[r-1][c]`), then this cell is a part of a vertically placed battleship, so we skip counting it.
- If there is another `'X'` directly to the left (`board[r][c-1]`), then this cell is part of a horizontally placed battleship, so we skip counting it.
- Otherwise, this `'X'` is the start of a new battleship, so we increment the count.

**Complexity**

- Time complexity:  O(m*n) — We traverse the entire board once.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1) — We use only one integer variable for counting, without modifying the input.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/battleships-in-a-board/solutions/6526703/)_

```python
class Solution0419_BattleshipsInABoard:
    def countBattleships(self, board: List[List[str]]) -> int:
        res = 0
        for r in range(len(board)):
            for c in range(len(board[0])):
                if board[r][c] == 'X':
                    if r > 0 and board[r-1][c] == 'X': 
                        continue  # Part of a vertical ship
                    if c > 0 and board[r][c-1] == 'X': 
                        continue  # Part of a horizontal ship
                    res += 1  # New ship found
        return res
```
