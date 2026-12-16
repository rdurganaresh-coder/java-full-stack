[← Back to Strings](../../README.md)

# 🧩 #1138 — Alphabet Board Path (Python)

## 📖 Problem Statement

On an alphabet board, we start at position `(0, 0)`, corresponding to character `board[0][0]`.

Here, `board = ["abcde", "fghij", "klmno", "pqrst", "uvwxy", "z"]`, as shown in the diagram below.

![](../java/images/lc_1138_alphabet_board_path_img1.png)

We may make the following moves:

  * `'U'` moves our position up one row, if the position exists on the board;
  * `'D'` moves our position down one row, if the position exists on the board;
  * `'L'` moves our position left one column, if the position exists on the board;
  * `'R'` moves our position right one column, if the position exists on the board;
  * `'!'` adds the character `board[r][c]` at our current position `(r, c)` to the answer.



(Here, the only positions that exist on the board are positions with letters on them.)

Return a sequence of moves that makes our answer equal to `target` in the minimum number of moves. You may return any path that does so.

**Example 1:**
    
    
    **Input:** target = "leet"

    **Output:** "DDR!UURRR!!DDD!"

    

**Example 2:**
    
    
    **Input:** target = "code"

    **Output:** "RR!DDRR!UUL!R!"

    

**Constraints:**

  * `1 <= target.length <= 100`
  * `target` consists only of English lowercase letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1138_AlphabetBoardPath_test.py`](../../../../../../test/python/strings/lc_1138_alphabet_board_path/Solution1138_AlphabetBoardPath_test.py)

### 🐍 Python 1: Python Solution | HashTable | 81.64% Beats | 33ms — [`Solution1138_AlphabetBoardPath.py`](./Solution1138_AlphabetBoardPath.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
1 . Map each letter ('a' to 'z') to its [row, col] on a 6×5 board.

2 . Start from 'a' at [0,0].

3 . For each letter in target:

    Calculate row and column difference.

    Move 'U' or 'L' first to handle edge case like 'z'.

    Then move 'D' or 'R' as needed.

    Add '!' to select the letter.

4 . Return the full path string.

📌 **Why move left before down/right?**
   To handle 'z' (position [5,0]), which is the only letter in the last row. Moving right before down could lead to invalid positions like [5,1] which don't exist.

**Complexity**

- Time complexity: **O(N)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(1)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/alphabet-board-path/solutions/6749580/)_

```python
class Solution1138_AlphabetBoardPath:
    def alphabetBoardPath(self, target: str) -> str:
        current_indx = [0,0]
        alphabet_hashMap = {}
        letters = [
                    ['a', 'b', 'c', 'd', 'e'],
                    ['f', 'g', 'h', 'i', 'j'],
                    ['k', 'l', 'm', 'n', 'o'],
                    ['p', 'q', 'r', 's', 't'],
                    ['u', 'v', 'w', 'x', 'y'],
                    ['z', '', '', '', '']
                ]
        for i in range(len(letters)):
            for j in range(len(letters[0])):
                if letters[i][j] != '':
                    alphabet_hashMap[letters[i][j]] = [i, j]
        path = ""
        for i in target:
            x , y =  alphabet_hashMap[i]

            if current_indx[0] == x and current_indx[1] == y:
                path += "!"
                continue

            if current_indx[1] > y:
                direction = "L"*(current_indx[1] - y)
                path += direction

            if x > current_indx[0]:
                direction = "D"*(x - current_indx[0])
                path += direction

            if current_indx[0] > x:
                direction = "U"*(current_indx[0] - x)
                path += direction

            if y > current_indx[1]:
                direction = "R"*(y - current_indx[1])
                path += direction

            current_indx[0] = x
            current_indx[1] = y
            path += "!"

        return path
```
