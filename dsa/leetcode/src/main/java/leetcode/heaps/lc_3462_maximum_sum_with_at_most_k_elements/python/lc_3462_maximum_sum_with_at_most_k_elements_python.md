[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #3462 — Maximum Sum With at Most K Elements (Python)

## 📖 Problem Statement

You are given a 2D integer matrix `grid` of size `n x m`, an integer array `limits` of length `n`, and an integer `k`. The task is to find the **maximum sum** of **at most** `k` elements from the matrix `grid` such that:

  * The number of elements taken from the `i^th` row of `grid` does not exceed `limits[i]`.




Return the **maximum sum**.

**Example 1:**

**Input:** grid = [[1,2],[3,4]], limits = [1,2], k = 2

**Output:** 7

**Explanation:**

  * From the second row, we can take at most 2 elements. The elements taken are 4 and 3.
  * The maximum possible sum of at most 2 selected elements is `4 + 3 = 7`.



**Example 2:**

**Input:** grid = [[5,3,7],[8,2,6]], limits = [2,2], k = 3

**Output:** 21

**Explanation:**

  * From the first row, we can take at most 2 elements. The element taken is 7.
  * From the second row, we can take at most 2 elements. The elements taken are 8 and 6.
  * The maximum possible sum of at most 3 selected elements is `7 + 8 + 6 = 21`.



**Constraints:**

  * `n == grid.length == limits.length`
  * `m == grid[i].length`
  * `1 <= n, m <= 500`
  * `0 <= grid[i][j] <= 10^5`
  * `0 <= limits[i] <= m`
  * `0 <= k <= min(n * m, sum(limits))`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3462_MaximumSumWithAtMostKElements_Approach1_test.py`](../../../../../../test/python/heaps/lc_3462_maximum_sum_with_at_most_k_elements/Solution3462_MaximumSumWithAtMostKElements_Approach1_test.py) · [`Solution3462_MaximumSumWithAtMostKElements_Approach2_test.py`](../../../../../../test/python/heaps/lc_3462_maximum_sum_with_at_most_k_elements/Solution3462_MaximumSumWithAtMostKElements_Approach2_test.py) · [`Solution3462_MaximumSumWithAtMostKElements_Approach3_test.py`](../../../../../../test/python/heaps/lc_3462_maximum_sum_with_at_most_k_elements/Solution3462_MaximumSumWithAtMostKElements_Approach3_test.py)

### 🐍 Python 1: 94% Beats - C++||Python Solution for Maximizing Grid Sum — [`Solution3462_MaximumSumWithAtMostKElements_Approach1.py`](./Solution3462_MaximumSumWithAtMostKElements_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
To maximize the sum of elements picked from a grid, a good strategy is to pick the largest available elements across the grid within the given limits.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Sort Rows in Descending Order:** For each row in the grid, we first sort the elements in descending order. This ensures that the largest elements are at the beginning of each row.

2. **Select Top Elements Based on Limits:** For each row, we select the top elements based on the given limits. This step ensures we pick the largest elements within the specified limits for each row.

3. **Accumulate the Selected Elements:** We accumulate all the selected elements into a single list.

4. **Sort and Pick the Largest Elements:** We then sort this accumulated list in ascending order and pick the largest k elements from it. These k elements are our final selection to maximize the sum.

5. **Calculate the Sum:** Finally, we calculate and return the sum of these k largest elements.

**Complexity**

- Time complexity:**𝑂(𝑛log𝑛)**
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:**o(n)**
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/solutions/6458024/)_

```python
class Solution3462_MaximumSumWithAtMostKElements_Approach1:
    def maxSum(self, grid: List[List[int]], limits: List[int], k: int) -> int:
        a = []

        # For each row in the grid
        for i in range(len(grid)):
            # Sort the row in descending order
            s = sorted(grid[i], reverse=True)

            # Select top elements based on limits
            a.extend(s[:limits[i]])

        # Sort all selected elements in ascending order
        a.sort()

        s = 0

        # Pick the largest k elements and sum them up
        for i in range(k):
            s += a.pop()

        return s
```

### 🐍 Python 2: Easy Solution using Heap  — [`Solution3462_MaximumSumWithAtMostKElements_Approach2.py`](./Solution3462_MaximumSumWithAtMostKElements_Approach2.py)

#### 📝 Explanation

**Complexity**

- Time complexity: O(mn*logn)
- Space complexity: O(mn)

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/solutions/6458146/)_

```python
class Solution3462_MaximumSumWithAtMostKElements_Approach2:
    def maxSum(self, grid: List[List[int]], limits: List[int], k: int) -> int:
        temp = []
        for i in range(len(grid)):
            largest_elements = heapq.nlargest(limits[i], grid[i])
            temp.extend(largest_elements)
            #print(temp)
        maxx = heapq.nlargest(k, temp)
        return sum(maxx)
```

### 🐍 Python 3: Python3 || 4 lines,  sorts || T/S: 96% / 59% — [`Solution3462_MaximumSumWithAtMostKElements_Approach3.py`](./Solution3462_MaximumSumWithAtMostKElements_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/submissions/1552513260/](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/submissions/1552513260/)

I could be wrong, but I think that time complexity is O*(*MN* log *N*) and space complexity is *O*(*MN*), in which *M, N* ~ `lm, n`.

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-with-at-most-k-elements/solutions/6457901/)_

```python
class Solution3462_MaximumSumWithAtMostKElements_Approach3:
    def maxSum(self, grid: List[List[int]], limits: List[int], k: int) -> int:

        arr = []

        for row, lim in zip(grid, limits):
            arr.extend(sorted(row, reverse = True)[:lim])

        return sum(sorted(arr, reverse = True)[:k])
```
