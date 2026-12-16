[← Back to Matrices & Grids](../../README.md)

# 🧩 #2022 — Convert 1D Array Into 2D Array (Python)

## 📖 Problem Statement

You are given a **0-indexed** 1-dimensional (1D) integer array `original`, and two integers, `m` and `n`. You are tasked with creating a 2-dimensional (2D) array with ` m` rows and `n` columns using **all** the elements from `original`.

The elements from indices `0` to `n - 1` (**inclusive**) of `original` should form the first row of the constructed 2D array, the elements from indices `n` to `2 * n - 1` (**inclusive**) should form the second row of the constructed 2D array, and so on.

Return _an_`m x n` _2D array constructed according to the above procedure, or an empty 2D array if it is impossible_.

**Example 1:**

![](../java/images/lc_2022_convert_1d_array_into_2d_array_img1.png)
    
    
    **Input:** original = [1,2,3,4], m = 2, n = 2
    **Output:** [[1,2],[3,4]]
    **Explanation:** The constructed 2D array should contain 2 rows and 2 columns.
    The first group of n=2 elements in original, [1,2], becomes the first row in the constructed 2D array.
    The second group of n=2 elements in original, [3,4], becomes the second row in the constructed 2D array.
    

**Example 2:**
    
    
    **Input:** original = [1,2,3], m = 1, n = 3
    **Output:** [[1,2,3]]
    **Explanation:** The constructed 2D array should contain 1 row and 3 columns.
    Put all three elements in original into the first row of the constructed 2D array.
    

**Example 3:**
    
    
    **Input:** original = [1,2], m = 1, n = 1
    **Output:** []
    **Explanation:** There are 2 elements in original.
    It is impossible to fit 2 elements in a 1x1 2D array, so return an empty 2D array.
    

**Constraints:**

  * `1 <= original.length <= 5 * 10^4`
  * `1 <= original[i] <= 10^5`
  * `1 <= m, n <= 4 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2022_Convert1dArrayInto2dArray_Approach1_test.py`](../../../../../../test/python/matrix/lc_2022_convert_1d_array_into_2d_array/Solution2022_Convert1dArrayInto2dArray_Approach1_test.py) · [`Solution2022_Convert1dArrayInto2dArray_Approach2_test.py`](../../../../../../test/python/matrix/lc_2022_convert_1d_array_into_2d_array/Solution2022_Convert1dArrayInto2dArray_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2022_Convert1dArrayInto2dArray_Approach1.py`](./Solution2022_Convert1dArrayInto2dArray_Approach1.py)

```python
class Solution2022_Convert1dArrayInto2dArray_Approach1:
    def construct2DArray(
        self, original: list[int], m: int, n: int
    ) -> list[list[int]]:
        # Check if it is possible to form an m x n 2D array
        if m * n != len(original):
            # If not, return an empty array
            return []

        # Initialize the result 2D array with m rows and n columns
        result_array = [[0] * n for _ in range(m)]

        # Initialize an index to track the current position in the original array
        index = 0

        for i in range(m):
            for j in range(n):
                # Assign the current element from the original array to the 2D array
                result_array[i][j] = original[index]
                # Move to the next element in the original array
                index += 1

        return result_array
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2022_Convert1dArrayInto2dArray_Approach2.py`](./Solution2022_Convert1dArrayInto2dArray_Approach2.py)

```python
class Solution2022_Convert1dArrayInto2dArray_Approach2:
    def construct2DArray(
        self, original: list[int], m: int, n: int
    ) -> list[list[int]]:
        # Check if it is possible to form an m x n 2D array
        if m * n != len(original):
            # If not, return an empty array
            return []

        # Initialize the result 2D array with m rows and n columns
        result_array = [[0] * n for _ in range(m)]

        # Fill the 2D array with elements from the original array
        for i in range(len(original)):
            row, col = divmod(i, n)  # quotient, remainder of i / n
            result_array[row][col] = original[i]

        return result_array
```
