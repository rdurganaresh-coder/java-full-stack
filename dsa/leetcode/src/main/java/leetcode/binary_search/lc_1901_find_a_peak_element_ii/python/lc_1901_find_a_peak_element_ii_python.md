[← Back to Binary Search](../../README.md)

# 🧩 #1901 — Find a Peak Element II (Python)

## 📖 Problem Statement

A **peak** element in a 2D grid is an element that is **strictly greater** than all of its **adjacent** neighbors to the left, right, top, and bottom.

Given a **0-indexed** `m x n` matrix `mat` where **no two adjacent cells are equal** , find **any** peak element `mat[i][j]` and return _the length 2 array_`[i,j]`.

You may assume that the entire matrix is surrounded by an **outer perimeter** with the value `-1` in each cell.

You must write an algorithm that runs in `O(m log(n))` or `O(n log(m))` time.

**Example 1:**

![](../java/images/lc_1901_find_a_peak_element_ii_img1.png)
    
    
    **Input:** mat = [[1,4],[3,2]]
    **Output:** [0,1]
    **Explanation:** Both 3 and 4 are peak elements so [1,0] and [0,1] are both acceptable answers.
    

**Example 2:**

**![](../java/images/lc_1901_find_a_peak_element_ii_img2.png)**
    
    
    **Input:** mat = [[10,20,15],[21,30,14],[7,16,32]]
    **Output:** [1,1]
    **Explanation:** Both 30 and 32 are peak elements so [1,1] and [2,2] are both acceptable answers.
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 500`
  * `1 <= mat[i][j] <= 10^5`
  * No two adjacent cells are equal.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1901_FindAPeakElementIi_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1901_find_a_peak_element_ii/Solution1901_FindAPeakElementIi_Approach1_test.py) · [`Solution1901_FindAPeakElementIi_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1901_find_a_peak_element_ii/Solution1901_FindAPeakElementIi_Approach2_test.py)

### 🐍 Python 1: simplest and the fastest 🐮☁️☀️ — [`Solution1901_FindAPeakElementIi_Approach1.py`](./Solution1901_FindAPeakElementIi_Approach1.py)

#### 📝 Explanation

**Intuition**

first of all its not my own. mine worked as an bs ineach row but it had a flaw , then i found this solution and its goood. we do bs on cols instead of rows.
**Approach**

1. first do a bs(binary search) on cols. and find a mid col
2. now for that mid col. find the max(number and check if its left and right are smaller. if they are then return the indexes)
3. if leftside has a bigger number then reduce the right space or reduce the left space.
4. since the answer is gaurannted we have no final return other then the indexs
**Complexity**

- Time complexity:
O(m log n)
- Space complexity:
O(1)
**pleaseeeeee upvoteeee meeeeee🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲🥲**

_Explanation source: [original post](https://leetcode.com/problems/find-a-peak-element-ii/solutions/7751770/)_

```python
class Solution1901_FindAPeakElementIi_Approach1:
    def findPeakGrid(self, mat: List[List[int]]) -> List[int]:
        m = len(mat)
        n = len(mat[0])
        l, r = 0, n - 1
        while l <= r:
            mid = l + (r - l) // 2
            maxE = 0
            for i in range(m):
                if mat[i][mid] > mat[maxE][mid]:
                    maxE = i
            curr = mat[maxE][mid]
            right = mat[maxE][mid + 1] if mid < n - 1 else -1
            left = mat[maxE][mid - 1] if mid > 0 else -1
            if curr > right and curr > left:
                return[maxE, mid]
            elif curr < right: 
                l = mid + 1
            else:
                r = mid - 1
```

### 🐍 Python 2: Simple Binary Search approach || Beats 100% 🔥🔥 — [`Solution1901_FindAPeakElementIi_Approach2.py`](./Solution1901_FindAPeakElementIi_Approach2.py)

#### 📝 Explanation

---

**Intuition**

You are given a 2D matrix mat where each row is sorted in ascending order. The task is to find a peak element in this matrix. A peak element is defined as an element that is greater than its neighbors in the left and right columns (we only care about horizontal neighbors, not vertical ones). You need to return the position [row, col] of such an element.

This problem is an extension of the 1D peak-finding algorithm to a 2D matrix. Instead of checking each element in a brute-force manner, we use a modified binary search to reduce the time complexity. The idea of binary search will work here as it is clearly mentioned in the question that no two adjacent cells are equal.

---

**Approach**

1. Binary Search on Columns:
• Instead of searching the whole matrix, we apply binary search on columns.
• We repeatedly pick the middle column and find the maximum element in that column.

2. Finding the Maximum Element in the Middle Column:
• For the current middle column mid, we find the row row that has the maximum element in that column. This is done using the helper function maxColEl.
• Why the maximum? Because if there’s a peak in this column, it must be the maximum in that column. If it's not a peak, we know where to search next based on its neighbors.

3. Checking for Peak:
• After finding the maximum element mat[row][mid], we compare it with its left neighbor mat[row][mid - 1] and right neighbor mat[row][mid + 1].
• If mat[row][mid] is greater than both neighbors, it’s a peak, and we return [row, mid].
• If the left neighbor is greater, we search in the left half of the matrix (high = mid - 1).
• If the right neighbor is greater, we search in the right half (low = mid + 1).

4. Repeat Until Found:
• This process continues until we find a peak element.

---

**Complexity**

1. Time complexity:
• Finding Maximum in a Column: For each middle column, we find the row with the maximum element. This takes O(m) time, where m is the number of rows.
• Binary Search on Columns: We are applying binary search on the columns, which takes O(log n) time, where n is the number of columns.
• Total Time Complexity: Since we perform O(log n) iterations, and each iteration takes O(m) time: Time Complexity=O(m⋅logn)

2. Space complexity:
• Auxiliary Space: We are only using a few extra variables (low, high, mid, etc.) and not using any additional data structures. The helper function maxColEl doesn't use any extra space apart from loop variables.
• Total Space Complexity: Space Complexity = O(1)

---

_Explanation source: [original post](https://leetcode.com/problems/find-a-peak-element-ii/solutions/6372361/)_

```python
class Solution1901_FindAPeakElementIi_Approach2:
    def findPeakGrid(self, mat: List[List[int]]) -> List[int]:

        # Helper function to find the row index of the maximum element in a given column
        def maxColEl(arr, m, col):
            ind = -1  # To store the index of the maximum element in the column
            val = -1  # To store the maximum value in the column
            for i in range(m):  # Loop through each row in the column
                if arr[i][col] > val:  # If current element is greater than the previous max
                    val = arr[i][col]
                    ind = i  # Update the index of the max element
            return ind  # Return the row index of the maximum element in the column

        m = len(mat)  # Number of rows
        n = len(mat[0])  # Number of columns

        low, high = 0, n - 1  # Initialize binary search boundaries on columns

        # Binary search loop on columns
        while low <= high:
            mid = (low + high) // 2  # Find the middle column
            row = maxColEl(mat, m, mid)  # Find the row with the maximum element in the mid column

            # Get the left and right neighbors of the current element
            l = -1 if mid == 0 else mat[row][mid - 1]  # Left neighbor (handle edge case if mid == 0)
            r = -1 if mid == n - 1 else mat[row][mid + 1]  # Right neighbor (handle edge case if mid == n - 1)
            c = mat[row][mid]  # Current element

            # Check if the current element is a peak
            if l < c > r:
                return [row, mid]  # Peak found, return its position

            # If left neighbor is greater, move to the left half
            elif c < l:
                high = mid - 1
            # If right neighbor is greater, move to the right half
            else:
                low = mid + 1

        # Return [-1, -1] if no peak is found (edge case, though the problem guarantees a peak exists)
        return [-1, -1]
```
