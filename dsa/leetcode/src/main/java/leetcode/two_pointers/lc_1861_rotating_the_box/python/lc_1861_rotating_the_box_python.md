[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #1861 — Rotating the Box (Python)

## 📖 Problem Statement

You are given an `m x n` matrix of characters `boxGrid` representing a side-view of a box. Each cell of the box is one of the following:

  * A stone `'#'`
  * A stationary obstacle `'*'`
  * Empty `'.'`



The box is rotated **90 degrees clockwise** , causing some of the stones to fall due to gravity. Each stone falls down until it lands on an obstacle, another stone, or the bottom of the box. Gravity **does not** affect the obstacles' positions, and the inertia from the box's rotation **does not** affect the stones' horizontal positions.

It is **guaranteed** that each stone in `boxGrid` rests on an obstacle, another stone, or the bottom of the box.

Return _an_`n x m` _matrix representing the box after the rotation described above_.

**Example 1:**

![](../java/images/lc_1861_rotating_the_box_img1.png)
    
    
    **Input:** boxGrid = [["#",".","#"]]
    **Output:** [["."],
             ["#"],
             ["#"]]
    

**Example 2:**

![](../java/images/lc_1861_rotating_the_box_img2.png)
    
    
    **Input:** boxGrid = [["#",".","*","."],
                  ["#","#","*","."]]
    **Output:** [["#","."],
             ["#","#"],
             ["*","*"],
             [".","."]]
    

**Example 3:**

![](../java/images/lc_1861_rotating_the_box_img3.png)
    
    
    **Input:** boxGrid = [["#","#","*",".","*","."],
                  ["#","#","#","*",".","."],
                  ["#","#","#",".","#","."]]
    **Output:** [[".","#","#"],
             [".","#","#"],
             ["#","#","*"],
             ["#","*","."],
             ["#",".","*"],
             ["#",".","."]]
    

**Constraints:**

  * `m == boxGrid.length`
  * `n == boxGrid[i].length`
  * `1 <= m, n <= 500`
  * `boxGrid[i][j]` is either `'#'`, `'*'`, or `'.'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1861_RotatingTheBox_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_1861_rotating_the_box/Solution1861_RotatingTheBox_Approach1_test.py) · [`Solution1861_RotatingTheBox_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_1861_rotating_the_box/Solution1861_RotatingTheBox_Approach2_test.py) · [`Solution1861_RotatingTheBox_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_1861_rotating_the_box/Solution1861_RotatingTheBox_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1861_RotatingTheBox_Approach1.py`](./Solution1861_RotatingTheBox_Approach1.py)

```python
class Solution1861_RotatingTheBox_Approach1:
    def rotateTheBox(self, box: List[List[str]]) -> List[List[str]]:
        m = len(box)
        n = len(box[0])
        result = [["" for _ in range(m)] for _ in range(n)]

        # Create the transpose of the input grid in `result`
        for i in range(n):
            for j in range(m):
                result[i][j] = box[j][i]

        # Reverse each row in the transpose grid to complete the 90° rotation
        for i in range(n):
            result[i].reverse()

        # Apply gravity to let stones fall to the lowest possible empty cell in each column
        for j in range(m):
            # Process each cell in column `j` from bottom to top
            for i in range(n - 1, -1, -1):
                if (
                    result[i][j] == "."
                ):  # Found an empty cell; check if a stone can fall into it
                    next_row_with_stone = -1

                    # Look for a stone directly above the empty cell `result[i][j]`
                    for k in range(i - 1, -1, -1):
                        if result[k][j] == "*":
                            break  # Obstacle blocks any stones above
                        if (
                            result[k][j] == "#"
                        ):  # Stone found with no obstacles in between
                            next_row_with_stone = k
                            break

                    # If a stone was found above, let it fall into the empty cell `result[i][j]`
                    if next_row_with_stone != -1:
                        result[next_row_with_stone][j] = "."
                        result[i][j] = "#"

        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1861_RotatingTheBox_Approach2.py`](./Solution1861_RotatingTheBox_Approach2.py)

```python
class Solution1861_RotatingTheBox_Approach2:
    def rotateTheBox(self, box: List[List[str]]) -> List[List[str]]:
        m = len(box)
        n = len(box[0])
        result = [["" for _ in range(m)] for _ in range(n)]

        # Create the transpose of the input grid in `result`
        for i in range(n):
            for j in range(m):
                result[i][j] = box[j][i]

        # Reverse each row in the transpose grid to complete the 90° rotation
        for i in range(n):
            result[i].reverse()

        # Apply gravity to let stones fall to the lowest possible empty cell in each column
        for j in range(m):
            lowest_row_with_empty_cell = n - 1
            # Process each cell in column `j` from bottom to top
            for i in range(n - 1, -1, -1):
                # Found a stone - let it fall to the lowest empty cell
                if result[i][j] == "#":
                    result[i][j] = "."
                    result[lowest_row_with_empty_cell][j] = "#"
                    lowest_row_with_empty_cell -= 1
                # Found an obstacle - reset `lowest_row_with_empty_cell` to the row directly above it
                if result[i][j] == "*":
                    lowest_row_with_empty_cell = i - 1

        return result
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1861_RotatingTheBox_Approach3.py`](./Solution1861_RotatingTheBox_Approach3.py)

```python
class Solution1861_RotatingTheBox_Approach3:
    def rotateTheBox(self, box):
        m = len(box)
        n = len(box[0])
        result = [["." for _ in range(m)] for _ in range(n)]

        # Apply gravity to let stones fall to the lowest possible empty cell in each column
        for i in range(m):
            lowest_row_with_empty_cell = n - 1
            # Process each cell in row `i` in reversed order
            for j in range(n - 1, -1, -1):
                # Found a stone - let it fall to the lowest empty cell
                if box[i][j] == "#":
                    # Place it in the correct position in the rotated grid
                    result[lowest_row_with_empty_cell][m - i - 1] = "#"
                    lowest_row_with_empty_cell -= 1
                # Found an obstacle - reset `lowest_row_with_empty_cell` to the row directly above it
                if box[i][j] == "*":
                    # Place the obstacle in the correct position in the rotated grid
                    result[j][m - i - 1] = "*"
                    lowest_row_with_empty_cell = j - 1

        return result
```
