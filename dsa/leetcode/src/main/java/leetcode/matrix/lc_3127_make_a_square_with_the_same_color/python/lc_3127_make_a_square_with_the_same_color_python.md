[← Back to Matrices & Grids](../../README.md)

# 🧩 #3127 — Make a Square with the Same Color (Python)

## 📖 Problem Statement

You are given a 2D matrix `grid` of size `3 x 3` consisting only of characters `'B'` and `'W'`. Character `'W'` represents the white color, and character `'B'` represents the black color.

Your task is to change the color of **at most one** cell so that the matrix has a `2 x 2` square where all cells are of the same color.

Return `true` if it is possible to create a `2 x 2` square of the same color, otherwise, return `false`.

**Example 1:**

**Input:** grid = [["B","W","B"],["B","W","W"],["B","W","B"]]

**Output:** true

**Explanation:**

It can be done by changing the color of the `grid[0][2]`.

**Example 2:**

**Input:** grid = [["B","W","B"],["W","B","W"],["B","W","B"]]

**Output:** false

**Explanation:**

It cannot be done by changing at most one cell.

**Example 3:**

**Input:** grid = [["B","W","B"],["B","W","W"],["B","W","W"]]

**Output:** true

**Explanation:**

The `grid` already contains a `2 x 2` square of the same color.

**Constraints:**

  * `grid.length == 3`
  * `grid[i].length == 3`
  * `grid[i][j]` is either `'W'` or `'B'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3127_MakeASquareWithTheSameColor_test.py`](../../../../../../test/python/matrix/lc_3127_make_a_square_with_the_same_color/Solution3127_MakeASquareWithTheSameColor_test.py)

### 🐍 Python 1: Simple Python Code-->100% — [`Solution3127_MakeASquareWithTheSameColor.py`](./Solution3127_MakeASquareWithTheSameColor.py)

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

_Explanation source: [original post](https://leetcode.com/problems/make-a-square-with-the-same-color/solutions/8578156/)_

```python
class Solution3127_MakeASquareWithTheSameColor:
    def canMakeSquare(self, grid: List[List[str]]) -> bool:
        for i in range(len(grid)-1):
            a=[]
            a1=[]
            for j in range(2):
                a.append(grid[i][j])
                a.append(grid[i][j+1])
                a1.append(grid[i+1][j])
                a1.append(grid[i+1][j+1])
                if len(set(a))==1 and len(set(a1))==2 or len(set(a))==2 and len(set(a1))==1 or len(set(a+a1))==1 :
                    return True
                else:
                    a=[]
                    a1=[]

        return False
```
