[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #378 — Kth Smallest Element in a Sorted Matrix (Python)

## 📖 Problem Statement

Given an `n x n` `matrix` where each of the rows and columns is sorted in ascending order, return _the_ `k^th` _smallest element in the matrix_.

Note that it is the `k^th` smallest element **in the sorted order** , not the `k^th` **distinct** element.

You must find a solution with a memory complexity better than `O(n^2)`.

**Example 1:**
    
    
    **Input:** matrix = [[1,5,9],[10,11,13],[12,13,15]], k = 8
    **Output:** 13
    **Explanation:** The elements in the matrix are [1,5,9,10,11,12,13,_**13**_ ,15], and the 8^th smallest number is 13
    

**Example 2:**
    
    
    **Input:** matrix = [[-5]], k = 1
    **Output:** -5
    

**Constraints:**

  * `n == matrix.length == matrix[i].length`
  * `1 <= n <= 300`
  * `-10^9 <= matrix[i][j] <= 10^9`
  * All the rows and columns of `matrix` are **guaranteed** to be sorted in **non-decreasing order**.
  * `1 <= k <= n^2`



**Follow up:**

  * Could you solve the problem with a constant memory (i.e., `O(1)` memory complexity)?
  * Could you solve the problem in `O(n)` time complexity? The solution may be too advanced for an interview but you may find reading [this paper](http://www.cse.yorku.ca/~andy/pubs/X+Y.pdf) fun.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0378_KthSmallestElementInASortedMatrix_test.py`](../../../../../../test/python/heaps/lc_0378_kth_smallest_element_in_a_sorted_matrix/Solution0378_KthSmallestElementInASortedMatrix_test.py)

### 🐍 Python 1: Kth Smallest Element| Binary Search| 0ms Optimal Solution| C++| Java| Python — [`Solution0378_KthSmallestElementInASortedMatrix.py`](./Solution0378_KthSmallestElementInASortedMatrix.py)

#### 📝 Explanation

**Intuition**

The matrix has each row and column sorted in ascending order.
This suggests a **binary search approach** on the value range rather than flattening the entire matrix.

Key idea:
- The smallest element is at `matrix[0][0]`.
- The largest element is at `matrix[n-1][n-1]`.
- The kth smallest element lies in this range.

We can count how many elements in the matrix are `<= mid`.
- If `count >= k`, then the kth smallest element is **≤ mid**.
- Otherwise, it is greater than `mid`.

---

**Approach**

1. Set `low = matrix[0][0]` and `high = matrix[n-1][n-1]`.
2. Perform binary search on `[low, high]`:
   - Find `mid = (low + high) / 2`.
   - Count how many elements in the matrix are `<= mid`.
     - Use an efficient O(n) method: Start from bottom-left `(row = n-1, col = 0)`.
       - If `matrix[row][col] <= mid`: all elements above in that column are also `<= mid`.
         - So, add `(row + 1)` to the count and move `col++`.
       - Else, move `row--`.
   - If `count >= k`, update `ans = mid` and move `high = mid - 1`.
   - Else, move `low = mid + 1`.
3. Return `ans`.

---

**Complexity**

- **Time Complexity:** $$O(n \log(\text{range}))$$
  - Each count operation is O(n).
  - Binary search runs in log(range).
- **Space Complexity:** $$O(1)$$

---

**Dry Run**

**Example 1**

**Input:**
`matrix = [[1,5,9],[10,11,13],[12,13,15]], k = 8`

Flattened order: `[1,5,9,10,11,12,13,13,15]`
8th smallest = `13`.

Binary Search Steps:
- `low = 1, high = 15`.
- `mid = 8`. Count ≤ 8 = 2. (Too few, so `low = 9`).
- `mid = 12`. Count ≤ 12 = 6. (Still < 8, so `low = 13`).
- `mid = 14`. Count ≤ 14 = 8. (≥ 8, candidate = 14, `high = 13`).
- `mid = 13`. Count ≤ 13 = 8. (≥ 8, candidate = 13, `high = 12`).

Answer = **13**. ✅

---

**Example 2**

**Input:**
`matrix = [[-5]], k = 1`

- Only element is `-5`.
Answer = **-5**. ✅

**Please UPVOTE if it helped!**

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/solutions/7146050/)_

```python
class Solution0378_KthSmallestElementInASortedMatrix:
    def countElements(self, matrix, target):
        n = len(matrix)
        count, row, col = 0, n - 1, 0

        while row >= 0 and col < n:
            if matrix[row][col] <= target:
                count += (row + 1)
                col += 1
            else:
                row -= 1
        return count

    def kthSmallest(self, matrix, k: int) -> int:
        n = len(matrix)
        low, high = matrix[0][0], matrix[-1][-1]
        ans = 0

        while low <= high:
            mid = (low + high) // 2
            count = self.countElements(matrix, mid)

            if count >= k:
                ans = mid
                high = mid - 1
            else:
                low = mid + 1

        return ans
```
