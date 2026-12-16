[← Back to Matrices & Grids](../../README.md)

# 🧩 #36 — Valid Sudoku (Python)

## 📖 Problem Statement

Determine if a `9 x 9` Sudoku board is valid. Only the filled cells need to be validated **according to the following rules** :

  1. Each row must contain the digits `1-9` without repetition.
  2. Each column must contain the digits `1-9` without repetition.
  3. Each of the nine `3 x 3` sub-boxes of the grid must contain the digits `1-9` without repetition.



**Note:**

  * A Sudoku board (partially filled) could be valid but is not necessarily solvable.
  * Only the filled cells need to be validated according to the mentioned rules.



**Example 1:**

![](../java/images/lc_0036_valid_sudoku_img1.png)
    
    
    **Input:** board = 
    [["5","3",".",".","7",".",".",".","."]
    ,["6",".",".","1","9","5",".",".","."]
    ,[".","9","8",".",".",".",".","6","."]
    ,["8",".",".",".","6",".",".",".","3"]
    ,["4",".",".","8",".","3",".",".","1"]
    ,["7",".",".",".","2",".",".",".","6"]
    ,[".","6",".",".",".",".","2","8","."]
    ,[".",".",".","4","1","9",".",".","5"]
    ,[".",".",".",".","8",".",".","7","9"]]
    **Output:** true
    

**Example 2:**
    
    
    **Input:** board = 
    [["8","3",".",".","7",".",".",".","."]
    ,["6",".",".","1","9","5",".",".","."]
    ,[".","9","8",".",".",".",".","6","."]
    ,["8",".",".",".","6",".",".",".","3"]
    ,["4",".",".","8",".","3",".",".","1"]
    ,["7",".",".",".","2",".",".",".","6"]
    ,[".","6",".",".",".",".","2","8","."]
    ,[".",".",".","4","1","9",".",".","5"]
    ,[".",".",".",".","8",".",".","7","9"]]
    **Output:** false
    **Explanation:** Same as Example 1, except with the **5** in the top left corner being modified to **8**. Since there are two 8's in the top left 3x3 sub-box, it is invalid.
    

**Constraints:**

  * `board.length == 9`
  * `board[i].length == 9`
  * `board[i][j]` is a digit `1-9` or `'.'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0036_ValidSudoku_Approach1_test.py`](../../../../../../test/python/matrix/lc_0036_valid_sudoku/Solution0036_ValidSudoku_Approach1_test.py) · [`Solution0036_ValidSudoku_Approach2_test.py`](../../../../../../test/python/matrix/lc_0036_valid_sudoku/Solution0036_ValidSudoku_Approach2_test.py) · [`Solution0036_ValidSudoku_Approach3_test.py`](../../../../../../test/python/matrix/lc_0036_valid_sudoku/Solution0036_ValidSudoku_Approach3_test.py)

### 🐍 Python 1: Valid Sudoku | 100% Beat | O (1) | Java | C++ | C | C# | Python3 | Go | JavaScript | TypeScript — [`Solution0036_ValidSudoku_Approach1.py`](./Solution0036_ValidSudoku_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The problem asks us to check whether a given partially filled Sudoku board is valid.
- The key observation is that a Sudoku is valid only if:
  - No digit is repeated in the same row.
  - No digit is repeated in the same column.
  - No digit is repeated in the same 3×3 sub-box.
- So instead of solving the whole Sudoku, we just need to verify these constraints for the already filled cells.
- The idea is to keep track of which numbers have appeared in each row, column, and box while scanning the board.
- If a number appears again in the same row, column, or box, the board is invalid.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Create three 2D boolean arrays:
  - rows[9][9] → to track digits seen in each row.
  - cols[9][9] → to track digits seen in each column.
  - boxes[9][9] → to track digits seen in each 3×3 sub-box.
- Iterate over each cell (i, j) in the board:
  - If the cell is empty ('.'), skip it.
  - Otherwise, convert the character digit into an integer index
  num = board[i][j] - '1' (so '1' → 0, '9' → 8).
  - Compute the box index: boxIndex = (i / 3) * 3 + (j / 3) (this uniquely identifies each of the 9 sub-boxes).
- Check if the digit num is already present in:
  - rows[i][num], or
  - cols[j][num], or
  - boxes[boxIndex][num].
If yes, return false because it violates Sudoku rules.
- Otherwise, mark the digit as seen:
rows[i][num] = cols[j][num] = boxes[boxIndex][num] = true;
- After scanning the entire board, if no conflicts are found, return true.
**Complexity**

- Time complexity: O (1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/valid-sudoku/solutions/7136639/)_

```python
class Solution0036_ValidSudoku_Approach1:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        rows = [[False] * 9 for _ in range(9)]
        cols = [[False] * 9 for _ in range(9)]
        boxes = [[False] * 9 for _ in range(9)]

        for i in range(9):
            for j in range(9):
                if board[i][j] != '.':
                    num = ord(board[i][j]) - ord('1')
                    boxIndex = (i // 3) * 3 + (j // 3)
                    if rows[i][num] or cols[j][num] or boxes[boxIndex][num]:
                        return False
                    rows[i][num] = cols[j][num] = boxes[boxIndex][num] = True
        return True
```

### 🐍 Python 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0036_ValidSudoku_Approach2.py`](./Solution0036_ValidSudoku_Approach2.py)

#### 📝 Explanation

**Intuition and Approach Using Bitmasks**

Instead of using hash sets to track which numbers have appeared in rows, columns, and boxes, we can use a **bitmask** (integer) to store this information. Each bit in the bitmask represents a number from 1 to 9. By turning bits on and off, we can track whether a number has been seen or not.

For example:
- The number `1` will be represented by `1 << 0` (i.e., `000000001`).
- The number `2` will be represented by `1 << 1` (i.e., `000000010`).
- We perform bitwise operations to quickly check and set bits.

---

**Algorithm Steps**

1. **Initialize 3 arrays of integers (`rows`, `columns`, and `boxes`)**:
   - Each integer represents a bitmask of seen numbers for that row, column, or sub-box.
2. **Traverse the board**:
   - If the cell contains '.', skip it.
   - Convert the character to an integer and compute its bitmask.
   - Calculate the box index as `(i // 3) * 3 + (j // 3)`.
   - Use bitwise AND (`&`) to check if the number already exists in the row, column, or box.
   - If the number is already present, return `False`.
   - Otherwise, use bitwise OR (`|`) to mark the number as seen in the respective row, column, and box.
3. **Return `True` if no conflicts are found**.

---

**Time Complexity**

- **Time Complexity**: O(1) because we always iterate over a fixed 81 cells.
- **Space Complexity**: O(1) since the space used for bitmasks is constant.

---

**Code Implementation**

---

**C++ Solution**

---

**Java Solution**

---

**Python Solution**

---

_Explanation source: [original post](https://leetcode.com/problems/valid-sudoku/solutions/6108715/)_

```python
class Solution0036_ValidSudoku_Approach2:
    def isValidSudoku(self, board: list[list[str]]) -> bool:
        rows = [0] * 9
        columns = [0] * 9
        boxes = [0] * 9

        for i in range(9):
            for j in range(9):
                if board[i][j] == '.':
                    continue

                num = ord(board[i][j]) - ord('1')  # Convert '1'-'9' to 0-8
                mask = 1 << num                    # Create bitmask for the number
                box_index = (i // 3) * 3 + (j // 3)

                # Check if the number is already set in the row, column, or box
                if (rows[i] & mask) or (columns[j] & mask) or (boxes[box_index] & mask):
                    return False

                # Mark the number in the row, column, and box
                rows[i] |= mask
                columns[j] |= mask
                boxes[box_index] |= mask

        return True
```

### 🐍 Python 3: Bitset vs Bool array vs Hashset||beats 100% — [`Solution0036_ValidSudoku_Approach3.py`](./Solution0036_ValidSudoku_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done very long ago. Very classical question. This question is the 1st part, the 2nd part is to solve Sudoku [37. Sudoku Solver](https://leetcode.com/problems/sudoku-solver/solutions/7139967/new-sol-bitmask-backtrackting-9ms-beats-98-17/)

[Please turn on English subtitles if neccessary]

**Approach**

<!-- Describe your approach to solving the problem. -->
From {1, 2,..., 9} there are 2**9=512 different ways to choose each
digit once or none.
There are 27 conditions need to check.
3 kinds of conditions: columns , rows and blocks.
Each board[i][j] lies exactly in one column, one row and one block.
bitset<9>, boolean arrays or sets suffice to use for recording and checking and play the role of hash tables!!

Leetcode 37. Sudoku Solver is also solved in the similar manner. [Old solution for LC 37](https://leetcode.com/problems/sudoku-solver/solutions/3622243/w-explain-c-c-solves-via-backtracking-bool-arrays-in-3-ms/)

Add the bitmask solution; based on bitmask it can improve the old code for LC 37 very significantly
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(81)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(81)$
**Code C++ 0ms|C 0ms|Py3 2ms**

Another approach uses C++ unordered_set for strings.
**C++ solution uses unordered_set**

**Bitmask |C++0ms|Py3 0ms**

Next step is to use backtracking solving it!

_Explanation source: [original post](https://leetcode.com/problems/valid-sudoku/solutions/7136621/)_

```python
class Solution0036_ValidSudoku_Approach3:
    def isValidSudoku(self, board: List[List[str]]) -> bool:
        # Use bitmask
        Col = [0]*9
        Row = [0]*9
        Block = [0]*9

        for i in range(9):
            for j in range(9):
                c=board[i][j]
                if c=='.': continue
                x=(ord(c)-ord('0'))%9

                if (Row[i]>>x)&1: return False
                Row[i]|=1<<x

                if (Col[j]>>x)&1: return False
                Col[j]|=1<<x

                bidx=i//3*3+j//3
                if (Block[bidx]>>x)&1: return False
                Block[bidx]|=1<<x
        return True
```
