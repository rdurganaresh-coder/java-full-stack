[← Back to Binary Search](../../README.md)

# 🧩 #363 — Max Sum of Rectangle No Larger Than K (Python)

## 📖 Problem Statement

Given an `m x n` matrix `matrix` and an integer `k`, return _the max sum of a rectangle in the matrix such that its sum is no larger than_ `k`.

It is **guaranteed** that there will be a rectangle with a sum no larger than `k`.

**Example 1:**

![](../java/images/lc_0363_max_sum_of_rectangle_no_larger_than_k_img1.jpg)
    
    
    **Input:** matrix = [[1,0,1],[0,-2,3]], k = 2
    **Output:** 2
    **Explanation:** Because the sum of the blue rectangle [[0, 1], [-2, 3]] is 2, and 2 is the max number no larger than k (k = 2).
    

**Example 2:**
    
    
    **Input:** matrix = [[2,2,-1]], k = 3
    **Output:** 3
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 100`
  * `-100 <= matrix[i][j] <= 100`
  * `-10^5 <= k <= 10^5`



**Follow up:** What if the number of rows is much larger than the number of columns?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0363_MaxSumOfRectangleNoLargerThanK_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0363_max_sum_of_rectangle_no_larger_than_k/Solution0363_MaxSumOfRectangleNoLargerThanK_Approach1_test.py) · [`Solution0363_MaxSumOfRectangleNoLargerThanK_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0363_max_sum_of_rectangle_no_larger_than_k/Solution0363_MaxSumOfRectangleNoLargerThanK_Approach2_test.py)

### 🐍 Python 1: Simple Python Solution - Beats 100% — [`Solution0363_MaxSumOfRectangleNoLargerThanK_Approach1.py`](./Solution0363_MaxSumOfRectangleNoLargerThanK_Approach1.py)

```python
from bisect import bisect_left, insort

class Solution0363_MaxSumOfRectangleNoLargerThanK_Approach1:
    def maxSumSubmatrix(self, matrix: list[list[int]], k: int) -> int:
        m, n = len(matrix), len(matrix[0])
        if m > n:
            matrix = list(zip(*matrix))
            m, n = n, m
        maxSum = float("-inf")
        for left in range(n):
            rowSums = [0] * m
            for right in range(left, n):
                for i in range(m):
                    rowSums[i] += matrix[i][right]
                prefix = 0
                prefixes = [0]
                for s in rowSums:
                    prefix += s
                    idx = bisect_left(prefixes, prefix - k)
                    if idx < len(prefixes):
                        maxSum = max(maxSum, prefix - prefixes[idx])
                    insort(prefixes, prefix)
        return maxSum
```

### 🐍 Python 2: Count Numbers with Unique Digits — Combinatorial Counting with Permutation Logic. — [`Solution0363_MaxSumOfRectangleNoLargerThanK_Approach2.py`](./Solution0363_MaxSumOfRectangleNoLargerThanK_Approach2.py)

```python
from bisect import bisect_left
from sortedcontainers import SortedSet
class Solution0363_MaxSumOfRectangleNoLargerThanK_Approach2:
    def maxSumSubmatrix(self, matrix, k):
        m, n = len(matrix), len(matrix[0])
        ans = float('-inf')

        # Ensure we iterate over the smaller dimension for efficiency
        for left in range(n):
            rowSum = [0] * m
            for right in range(left, n):
                for i in range(m):
                    rowSum[i] += matrix[i][right]

                s=SortedSet([0])
                curr = 0
                for x in rowSum:
                    curr += x
                    idx = bisect_left(s, curr - k)
                    if idx < len(s):
                        ans = max(ans, curr - s[idx])
                    s.add(curr)

        return ans
```
