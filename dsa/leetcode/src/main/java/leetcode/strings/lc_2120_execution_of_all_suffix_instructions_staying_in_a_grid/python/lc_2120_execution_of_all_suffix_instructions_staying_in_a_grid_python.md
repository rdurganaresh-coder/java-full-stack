[← Back to Strings](../../README.md)

# 🧩 #2120 — Execution of All Suffix Instructions Staying in a Grid (Python)

## 📖 Problem Statement

There is an `n x n` grid, with the top-left cell at `(0, 0)` and the bottom-right cell at `(n - 1, n - 1)`. You are given the integer `n` and an integer array `startPos` where `startPos = [start_row, start_col]` indicates that a robot is initially at cell `(start_row, start_col)`.

You are also given a **0-indexed** string `s` of length `m` where `s[i]` is the `i^th` instruction for the robot: `'L'` (move left), `'R'` (move right), `'U'` (move up), and `'D'` (move down).

The robot can begin executing from any `i^th` instruction in `s`. It executes the instructions one by one towards the end of `s` but it stops if either of these conditions is met:

  * The next instruction will move the robot off the grid.
  * There are no more instructions left to execute.



Return _an array_ `answer` _of length_ `m` _where_ `answer[i]` _is**the number of instructions** the robot can execute if the robot **begins executing from** the_ `i^th` _instruction in_ `s`.

**Example 1:**

![](../java/images/lc_2120_execution_of_all_suffix_instructions_staying_in_a_grid_img1.png)
    
    
    **Input:** n = 3, startPos = [0,1], s = "RRDDLU"
    **Output:** [1,5,4,3,1,0]
    **Explanation:** Starting from startPos and beginning execution from the i^th instruction:
    - 0^th: "_**R**_ RDDLU". Only one instruction "R" can be executed before it moves off the grid.
    - 1^st:  "_**RDDLU**_ ". All five instructions can be executed while it stays in the grid and ends at (1, 1).
    - 2^nd:   "_**DDLU**_ ". All four instructions can be executed while it stays in the grid and ends at (1, 0).
    - 3^rd:    "_**DLU**_ ". All three instructions can be executed while it stays in the grid and ends at (0, 0).
    - 4^th:     "_**L**_ U". Only one instruction "L" can be executed before it moves off the grid.
    - 5^th:      "U". If moving up, it would move off the grid.
    

**Example 2:**

![](../java/images/lc_2120_execution_of_all_suffix_instructions_staying_in_a_grid_img2.png)
    
    
    **Input:** n = 2, startPos = [1,1], s = "LURD"
    **Output:** [4,1,0,0]
    **Explanation:**
    - 0^th: "_**LURD**_ ".
    - 1^st:  "_**U**_ RD".
    - 2^nd:   "RD".
    - 3^rd:    "D".
    

**Example 3:**

![](../java/images/lc_2120_execution_of_all_suffix_instructions_staying_in_a_grid_img3.png)
    
    
    **Input:** n = 1, startPos = [0,0], s = "LRUD"
    **Output:** [0,0,0,0]
    **Explanation:** No matter which instruction the robot begins execution from, it would move off the grid.
    

**Constraints:**

  * `m == s.length`
  * `1 <= n, m <= 500`
  * `startPos.length == 2`
  * `0 <= start_row, start_col < n`
  * `s` consists of `'L'`, `'R'`, `'U'`, and `'D'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid_test.py`](../../../../../../test/python/strings/lc_2120_execution_of_all_suffix_instructions_staying_in_a_grid/Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid_test.py)

### 🐍 Python 1: Python | C++ Simulation — [`Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid.py`](./Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid.py)

#### 📝 Explanation

**Complexity**

- Time complexity: O(min(N, S)^2)

- Space complexity: O(S)

_Explanation source: [original post](https://leetcode.com/problems/execution-of-all-suffix-instructions-staying-in-a-grid/solutions/7192302/)_

```python
class Solution2120_ExecutionOfAllSuffixInstructionsStayingInAGrid:
    def simulate(self, start_pos: list[int], n: int, s: str, start: int) -> int:
        moves: int = 0
        row: int = start_pos[0]
        col: int = start_pos[1]
        pointer: int = start
        while pointer < len(s):
            is_valid: bool = True
            match s[pointer]:
                case 'U':
                    if not row: is_valid = False
                    else: row -= 1
                case 'D':
                    if row == n - 1: is_valid = False
                    else: row += 1
                case 'R':
                    if col == n - 1: is_valid = False
                    else: col += 1
                case 'L':
                    if not col: is_valid = False
                    else: col -= 1
            if not is_valid: break
            moves += 1
            pointer += 1
        return moves

    def executeInstructions(self, n: int, startPos: List[int], s: str) -> List[int]:
        m: int = len(s)
        output: list[int] = [0] * m
        for i in range(m):
            output[i] = self.simulate(startPos, n, s, i)
        return output
```
