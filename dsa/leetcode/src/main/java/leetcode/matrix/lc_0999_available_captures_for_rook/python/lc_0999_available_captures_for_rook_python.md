[← Back to Matrices & Grids](../../README.md)

# 🧩 #999 — Available Captures for Rook (Python)

## 📖 Problem Statement

You are given an `8 x 8` **matrix** representing a chessboard. There is **exactly one** white rook represented by `'R'`, some number of white bishops `'B'`, and some number of black pawns `'p'`. Empty squares are represented by `'.'`.

A rook can move any number of squares horizontally or vertically (up, down, left, right) until it reaches another piece _or_ the edge of the board. A rook is **attacking** a pawn if it can move to the pawn's square in one move.

Note: A rook cannot move through other pieces, such as bishops or pawns. This means a rook cannot attack a pawn if there is another piece blocking the path.

Return the **number of pawns** the white rook is **attacking**.

**Example 1:**

![](../java/images/lc_0999_available_captures_for_rook_img1.png)

**Input:** board = [[".",".",".",".",".",".",".","."],[".",".",".","p",".",".",".","."],[".",".",".","R",".",".",".","p"],[".",".",".",".",".",".",".","."],[".",".",".",".",".",".",".","."],[".",".",".","p",".",".",".","."],[".",".",".",".",".",".",".","."],[".",".",".",".",".",".",".","."]]

**Output:** 3

**Explanation:**

In this example, the rook is attacking all the pawns.

**Example 2:**

![](../java/images/lc_0999_available_captures_for_rook_img2.png)

**Input:** board = [[".",".",".",".",".",".","."],[".","p","p","p","p","p",".","."],[".","p","p","B","p","p",".","."],[".","p","B","R","B","p",".","."],[".","p","p","B","p","p",".","."],[".","p","p","p","p","p",".","."],[".",".",".",".",".",".",".","."],[".",".",".",".",".",".",".","."]]

**Output:** 0

**Explanation:**

The bishops are blocking the rook from attacking any of the pawns.

**Example 3:**

![](../java/images/lc_0999_available_captures_for_rook_img3.png)

**Input:** board = [[".",".",".",".",".",".",".","."],[".",".",".","p",".",".",".","."],[".",".",".","p",".",".",".","."],["p","p",".","R",".","p","B","."],[".",".",".",".",".",".",".","."],[".",".",".","B",".",".",".","."],[".",".",".","p",".",".",".","."],[".",".",".",".",".",".",".","."]]

**Output:** 3

**Explanation:**

The rook is attacking the pawns at positions b5, d6, and f5.

**Constraints:**

  * `board.length == 8`
  * `board[i].length == 8`
  * `board[i][j]` is either `'R'`, `'.'`, `'B'`, or `'p'`
  * There is exactly one cell with `board[i][j] == 'R'`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0999_AvailableCapturesForRook_test.py`](../../../../../../test/python/matrix/lc_0999_available_captures_for_rook/Solution0999_AvailableCapturesForRook_test.py)

### 🐍 Python 1: Easy to understand ✅ || Beginners Solution ✅ || Beats 101% ✅ — [`Solution0999_AvailableCapturesForRook.py`](./Solution0999_AvailableCapturesForRook.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1. Since a rook can only move vertically or horizontally, we only need to scan in four directions from the rook’s position.

2. In each direction, the rook’s movement stops at the first piece it encounters.

3. A pawn is counted only if it is the first piece in that direction.
**Approach**

<!-- Describe your approach to solving the problem. -->
Traverse the board to locate the rook ('R').

From the rook’s position, scan:

Up

Down

Left

Right

Move one square at a time in each direction:

If a bishop ('B') is encountered, stop scanning in that direction.

If a pawn ('p') is encountered first, count it and stop scanning.

Sum the number of pawns captured in all four directions.
**Complexity**

Time Complexity: O(1) – board is fixed 8×8
Space Complexity: O(1) – only a few variables used

_Explanation source: [original post](https://leetcode.com/problems/available-captures-for-rook/solutions/7512073/)_

```python
class Solution0999_AvailableCapturesForRook:
    def numRookCaptures(self, board: List[List[str]]) -> int:
        pwa=0
        for i in range(8):
            for j in range(8):
                if board[i][j]=="R":
                    for k in range(i-1,-1,-1):
                        if board[k][j]=="B":
                            break
                        elif board[k][j]=="p":
                            pwa+=1
                            break
                    for k in range(i+1,8):
                        if board[k][j]=="B":
                            break
                        elif board[k][j]=="p":
                            pwa+=1
                            break        
                    for k in range(j+1,8):
                        if board[i][k]=="B":
                            break
                        elif board[i][k]=="p":
                            pwa+=1
                            break        
                    for k in range(j-1,-1,-1):
                        if board[i][k]=="B":
                            break
                        elif board[i][k]=="p":
                            pwa+=1
                            break        
        return pwa
```
