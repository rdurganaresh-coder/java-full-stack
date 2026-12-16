[← Back to Matrices & Grids](../../README.md)

# 🧩 #1975 — Maximum Matrix Sum (Python)

## 📖 Problem Statement

You are given an `n x n` integer `matrix`. You can do the following operation **any** number of times:

  * Choose any two **adjacent** elements of `matrix` and **multiply** each of them by `-1`.



Two elements are considered **adjacent** if and only if they share a **border**.

Your goal is to **maximize** the summation of the matrix's elements. Return _the**maximum** sum of the matrix's elements using the operation mentioned above._

**Example 1:**

![](../java/images/lc_1975_maximum_matrix_sum_img1.png)
    
    
    **Input:** matrix = [[1,-1],[-1,1]]
    **Output:** 4
    **Explanation:** We can follow the following steps to reach sum equals 4:
    - Multiply the 2 elements in the first row by -1.
    - Multiply the 2 elements in the first column by -1.
    

**Example 2:**

![](../java/images/lc_1975_maximum_matrix_sum_img2.png)
    
    
    **Input:** matrix = [[1,2,3],[-1,-2,-3],[1,2,3]]
    **Output:** 16
    **Explanation:** We can follow the following step to reach sum equals 16:
    - Multiply the 2 last elements in the second row by -1.
    

**Constraints:**

  * `n == matrix.length == matrix[i].length`
  * `2 <= n <= 250`
  * `-10^5 <= matrix[i][j] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1975_MaximumMatrixSum_Approach1_test.py`](../../../../../../test/python/matrix/lc_1975_maximum_matrix_sum/Solution1975_MaximumMatrixSum_Approach1_test.py) · [`Solution1975_MaximumMatrixSum_Approach2_test.py`](../../../../../../test/python/matrix/lc_1975_maximum_matrix_sum/Solution1975_MaximumMatrixSum_Approach2_test.py) · [`Solution1975_MaximumMatrixSum_Approach3_test.py`](../../../../../../test/python/matrix/lc_1975_maximum_matrix_sum/Solution1975_MaximumMatrixSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1975_MaximumMatrixSum_Approach1.py`](./Solution1975_MaximumMatrixSum_Approach1.py)

```python
class Solution1975_MaximumMatrixSum_Approach1:
    def maxMatrixSum(self, matrix: List[List[int]]) -> int:
        total_sum = 0
        min_abs_val = float("inf")
        negative_count = 0

        for row in matrix:
            for val in row:
                total_sum += abs(val)
                if val < 0:
                    negative_count += 1
                min_abs_val = min(min_abs_val, abs(val))

        # Adjust if the count of negative numbers is odd
        if negative_count % 2 != 0:
            total_sum -= 2 * min_abs_val

        return total_sum
```

### 🐍 Python 2: ✅ CLEAN CODE 💯 ✅ ⚡ TIME: O(n^2) SPACE: O(1) ⚡ GREEDY + PARITY — [`Solution1975_MaximumMatrixSum_Approach2.py`](./Solution1975_MaximumMatrixSum_Approach2.py)

#### 📝 Explanation

Primarily coded in **Java**. Time/Space complexity for other codes may vary. Have used AI for generating rest of the codes.
**What this code does?**

> 1. Iterates over every element of the matrix.
> 1. Converts each value to its absolute value and adds it to totalSum.
> 1. Counts how many numbers in the matrix are negative.
> 1. Tracks the smallest absolute value in the entire matrix.
> 1. Uses the fact that sign flips affect negatives in pairs.
> 1. If the number of negative values is even, all numbers can be made positive.
> 1. In that case, returns the sum of all absolute values.
> 1. If the number of negative values is odd, one value must stay negative.
> 1. To minimize loss, subtracts 2 × (smallest absolute value) from the total.
> 1. Returns the maximum possible matrix sum after optimal sign flips.

_Explanation source: [original post](https://leetcode.com/problems/maximum-matrix-sum/solutions/7466982/)_

```python
class Solution1975_MaximumMatrixSum_Approach2(object):
    def maxMatrixSum(self, matrix):
        totalSum = 0
        neg = 0
        minAbs = float('inf')

        for row in matrix:
            for v in row:
                if v < 0:
                    neg += 1
                av = abs(v)
                totalSum += av
                minAbs = min(minAbs, av)

        return totalSum if neg % 2 == 0 else totalSum - 2 * minAbs
```

### 🐍 Python 3: ⚡️Beginner Friendly Solution || 🎯99.78% Beats || ✅0ms Runtime — [`Solution1975_MaximumMatrixSum_Approach3.py`](./Solution1975_MaximumMatrixSum_Approach3.py)

#### 📝 Explanation

**Intuition**

Greedy algorithm.
Since every operation makes the adjacent pair changing signs, it can make all values non-negative up to 1 exception, if there are odd number of negative numbers in total.

**Complexity**

- Time complexity:
O(N∗M)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/maximum-matrix-sum/solutions/7466974/)_

```python
class Solution1975_MaximumMatrixSum_Approach3(object):
    def maxMatrixSum(self, matrix):
        """
        :type matrix: List[List[int]]
        :rtype: int
        """
        min_value = float('inf')
        total_sum = 0
        neg_count = 0

        for row in matrix:
            for value in row:
                if value < 0:
                    neg_count += 1
                abs_value = abs(value)
                min_value = min(min_value, abs_value)
                total_sum += abs_value

        if neg_count % 2 == 0:
            return total_sum
        return total_sum - 2 * min_value
```
