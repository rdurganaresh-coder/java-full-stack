[← Back to Binary Search](../../README.md)

# 🧩 #74 — Search a 2D Matrix (Python)

## 📖 Problem Statement

You are given an `m x n` integer matrix `matrix` with the following two properties:

  * Each row is sorted in non-decreasing order.
  * The first integer of each row is greater than the last integer of the previous row.



Given an integer `target`, return `true` _if_ `target` _is in_ `matrix` _or_ `false` _otherwise_.

You must write a solution in `O(log(m * n))` time complexity.

**Example 1:**

![](../java/images/lc_0074_search_a_2d_matrix_img1.jpg)
    
    
    **Input:** matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
    **Output:** true
    

**Example 2:**

![](../java/images/lc_0074_search_a_2d_matrix_img2.jpg)
    
    
    **Input:** matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
    **Output:** false
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 100`
  * `-10^4 <= matrix[i][j], target <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0074_SearchA2dMatrix_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0074_search_a_2d_matrix/Solution0074_SearchA2dMatrix_Approach1_test.py) · [`Solution0074_SearchA2dMatrix_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0074_search_a_2d_matrix/Solution0074_SearchA2dMatrix_Approach2_test.py) · [`Solution0074_SearchA2dMatrix_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0074_search_a_2d_matrix/Solution0074_SearchA2dMatrix_Approach3_test.py)

### 🐍 Python 1: 【Video】Simple Solution — [`Solution0074_SearchA2dMatrix_Approach1.py`](./Solution0074_SearchA2dMatrix_Approach1.py)

#### 📝 Explanation

**Intuition**

Using binary search twice. (At the bottom of this arcile, I put a new solution with single binary search as a bonus code)

---

**Solution Video**

**Subscribe to my channel from here.**

---

**Approach**

This is based on Python. Other might be different a bit.

1. Initialize `top` to 0 and `bot` to the length of the matrix minus 1.

2. Use a binary search algorithm to find a row where the target could potentially exist. Repeat the following steps while `top` is less than or equal to `bot`:
   a. Calculate the middle index `mid` as the average of `top` and `bot`.
   b. Check if the value at `matrix[mid][0]` is less than the `target` and the value at `matrix[mid][-1]` (last element in the row) is greater than the `target`. If this condition is met, it means the target could potentially exist in this row. Break the loop.
   c. If the value at `matrix[mid][0]` is greater than the `target`, update `bot` to be `mid - 1` to search in the upper half.
   d. Otherwise, update `top` to be `mid + 1` to search in the lower half.

3. After exiting the above loop, the variable `row` will hold the index of the row where the target could potentially exist.

4. Initialize `left` to 0 and `right` to the length of the row minus 1.

5. Use another binary search algorithm to search for the target within the selected row. Repeat the following steps while `left` is less than or equal to `right`:
   a. Calculate the middle index `mid` as the average of `left` and `right`.
   b. Check if the value at `matrix[row][mid]` is equal to the `target`. If it is, return `True` as the target is found.
   c. If the value at `matrix[row][mid]` is greater than the `target`, update `right` to be `mid - 1` to search in the left half.
   d. Otherwise, update `left` to be `mid + 1` to search in the right half.

6. If the second binary search loop completes without finding the target, return `False` as the target is not in the matrix.

This algorithm efficiently searches for the `target` in a sorted matrix using binary search in both rows and columns.

**Complexity**

- Time complexity: O(log(m) + log(n))

- Space complexity: O(1)

These are bonus codes. If you want to solve this question with single binary search, please use these. I created the video around Feb 2023 and I solved this question with single binary search on Aug 7th 2023.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ My recent video**

**121 Best Time to Buy and Sell Stock**

_Explanation source: [original post](https://leetcode.com/problems/search-a-2d-matrix/solutions/6750177/)_

```python
class Solution0074_SearchA2dMatrix_Approach1:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:

        top = 0
        bot = len(matrix) - 1

        while top <= bot:
            mid = (top + bot) // 2

            if matrix[mid][0] < target and matrix[mid][-1] > target:
                break
            elif matrix[mid][0] > target:
                bot = mid - 1
            else:
                top = mid + 1

        row = (top + bot) // 2

        left = 0
        right = len(matrix[row]) - 1

        while left <= right:
            mid = (left + right) // 2

            if matrix[row][mid] == target:
                return True
            elif matrix[row][mid] > target:
                right = mid - 1
            else:
                left = mid + 1

        return False
```

### 🐍 Python 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡| ~6 Lines Only — [`Solution0074_SearchA2dMatrix_Approach2.py`](./Solution0074_SearchA2dMatrix_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem asks us to search for a target in a 2D matrix where rows are sorted left-to-right and columns are sorted top-to-bottom. The key insight is to start from the top-right corner (or bottom-left), where we can eliminate either an entire row or column with each comparison. This creates a staircase-like search pattern that's more efficient than checking every element.

**Approach**

We'll use a top-right corner elimination strategy:
1. **Starting position**: Begin at top-right corner (row=0, col=n-1)
2. **Target found**: If current element equals target, return true
3. **Move down**: If target > current, eliminate current row (move down: i++)
4. **Move left**: If target < current, eliminate current column (move left: j--)
5. **Boundary termination**: Stop when we go out of bounds (no valid position remains)

This approach works because from top-right, smaller values are to the left and larger values are below.

**Complexity**

- Time complexity: $$O(m + n)$$
  Where m is rows and n is columns, as we move at most m steps down and n steps left.

- Space complexity: $$O(1)$$
  We only use constant extra space for position variables i and j.

_Explanation source: [original post](https://leetcode.com/problems/search-a-2d-matrix/solutions/7493035/)_

```python
class Solution0074_SearchA2dMatrix_Approach2:
    def searchMatrix(self, matrix, target):
        i = 0
        j = len(matrix[0]) - 1

        while i < len(matrix) and j >= 0:
            if matrix[i][j] == target:
                return True
            elif target > matrix[i][j]:
                i += 1
            else:
                j -= 1

        return False
```

### 🐍 Python 3: NeetCode Python — [`Solution0074_SearchA2dMatrix_Approach3.py`](./Solution0074_SearchA2dMatrix_Approach3.py)

```python
class Solution0074_SearchA2dMatrix_Approach3:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        ROWS, COLS = len(matrix), len(matrix[0])

        top, bot = 0, ROWS - 1
        while top <= bot:
            row = (top + bot) // 2
            if target > matrix[row][-1]:
                top = row + 1
            elif target < matrix[row][0]:
                bot = row - 1
            else:
                break

        if not (top <= bot):
            return False
        row = (top + bot) // 2
        l, r = 0, COLS - 1
        while l <= r:
            m = (l + r) // 2
            if target > matrix[row][m]:
                l = m + 1
            elif target < matrix[row][m]:
                r = m - 1
            else:
                return True
        return False
```
