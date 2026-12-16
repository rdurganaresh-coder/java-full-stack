[← Back to Binary Search](../../README.md)

# 🧩 #1292 — Maximum Side Length of a Square with Sum Less than or Equal to Threshold (Python)

## 📖 Problem Statement

Given a `m x n` matrix `mat` and an integer `threshold`, return _the maximum side-length of a square with a sum less than or equal to_`threshold` _or return_`0` _if there is no such square_.

**Example 1:**

![](../java/images/lc_1292_maximum_side_length_of_a_square_with_sum_less_than_or_equal_to_img1.png)
    
    
    **Input:** mat = [[1,1,3,2,4,3,2],[1,1,3,2,4,3,2],[1,1,3,2,4,3,2]], threshold = 4
    **Output:** 2
    **Explanation:** The maximum side length of square with sum less than or equal to 4 is 2 as shown.
    

**Example 2:**
    
    
    **Input:** mat = [[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2]], threshold = 1
    **Output:** 0
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 300`
  * `0 <= mat[i][j] <= 10^4`
  * `0 <= threshold <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1292_maximum_side_length_of_a_square_with_sum_less_than_or_equal_to/Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1_test.py) · [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1292_maximum_side_length_of_a_square_with_sum_less_than_or_equal_to/Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2_test.py) · [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3_test.py`](../../../../../../test/python/binary_search/lc_1292_maximum_side_length_of_a_square_with_sum_less_than_or_equal_to/Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1.py`](./Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1.py)

```python
class Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach1:
    def maxSideLength(self, mat: List[List[int]], threshold: int) -> int:
        m, n = len(mat), len(mat[0])
        P = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                P[i][j] = (
                    P[i - 1][j]
                    + P[i][j - 1]
                    - P[i - 1][j - 1]
                    + mat[i - 1][j - 1]
                )

        def getRect(x1, y1, x2, y2):
            return P[x2][y2] - P[x1 - 1][y2] - P[x2][y1 - 1] + P[x1 - 1][y1 - 1]

        l, r, ans = 1, min(m, n), 0
        while l <= r:
            mid = (l + r) // 2
            find = any(
                getRect(i, j, i + mid - 1, j + mid - 1) <= threshold
                for i in range(1, m - mid + 2)
                for j in range(1, n - mid + 2)
            )
            if find:
                ans = mid
                l = mid + 1
            else:
                r = mid - 1
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2.py`](./Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2.py)

```python
class Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach2:
    def maxSideLength(self, mat: List[List[int]], threshold: int) -> int:
        m, n = len(mat), len(mat[0])
        P = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                P[i][j] = (
                    P[i - 1][j]
                    + P[i][j - 1]
                    - P[i - 1][j - 1]
                    + mat[i - 1][j - 1]
                )

        def getRect(x1, y1, x2, y2):
            return P[x2][y2] - P[x1 - 1][y2] - P[x2][y1 - 1] + P[x1 - 1][y1 - 1]

        r, ans = min(m, n), 0
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                for c in range(ans + 1, r + 1):
                    if (
                        i + c - 1 <= m
                        and j + c - 1 <= n
                        and getRect(i, j, i + c - 1, j + c - 1) <= threshold
                    ):
                        ans += 1
                    else:
                        break
        return ans
```

### 🐍 Python 3: Prefix + Binary Search — [`Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3.py`](./Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3.py)

#### 📝 Explanation

**🟦 Maximum Side Length of a Square with Sum ≤ Threshold**

**🧠 Intuition**

The problem asks us to find the **largest possible square submatrix** whose **sum of elements does not exceed a given threshold**.

A brute-force approach would be to:
- Try all possible square sizes
- Try all positions for each square
- Compute the sum every time

But this would be **too slow**, because recalculating sums repeatedly costs a lot.

So the key ideas are:
1. **Use Prefix Sum** → so we can compute the sum of any submatrix in `O(1)`
2. **Binary Search on square size** → because if a square of size `k` is valid, then all sizes `< k` are also valid

This combination gives us an efficient and clean solution.

---

**🚀 Approach**

**🔹 Step 1: Build a 2D Prefix Sum Matrix**

We convert the original matrix into a prefix sum matrix `pref` where:

pref[i][j] = sum of all elements in rectangle (0,0) → (i,j)

This allows us to calculate the sum of any submatrix using the formula:

` sum = pref[x2][y2] -  pref[x1-1][y2] - pref[x2][y1-1] + pref[x1-1][y1-1] `

This calculation works in **constant time**.

---

**🔹 Step 2: Check if a Square of Size `k` is Valid**

For a given side length `k`, we:
- Slide a `k × k` window across the matrix
- Use the prefix sum formula to compute the sum
- If **any** such square has sum `≤ threshold`, then size `k` is valid

This logic is implemented in the helper function `isValid()`.

---

**🔹 Step 3: Binary Search on the Answer**

- The smallest possible square size is `1`
- The largest possible square size is `min(n, m)`

Using binary search:
- If a square of size `mid` is valid → try larger sizes
- Otherwise → try smaller sizes

This reduces the number of checks dramatically.

---

**⏱️ Complexity**

**✅ Time Complexity**

- Prefix sum construction: **O(n × m)**
- Each validity check: **O(n × m)**
- Binary search over sizes: **O(log(min(n, m)))**

📌 **Total Time Complexity:**
**O(N × M × K^2)**

---

**✅ Space Complexity**

- Prefix sum matrix: **O(n × m)**

📌 **Total Space Complexity:**
**O(n × m)**

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/maximum-side-length-of-a-square-with-sum-less-than-or-equal-to-threshold/solutions/7505949/)_

```python
class Solution1292_MaximumSideLengthOfASquareWithSumLessThanOrEqualToThreshold_Approach3:
    def isValid(self, pref, k, limit):
        n = len(pref)
        m = len(pref[0])

        for i in range(k - 1, n):
            for j in range(k - 1, m):
                x1 = i - k + 1
                y1 = j - k + 1

                total = pref[i][j]
                if x1 > 0:
                    total -= pref[x1 - 1][j]
                if y1 > 0:
                    total -= pref[i][y1 - 1]
                if x1 > 0 and y1 > 0:
                    total += pref[x1 - 1][y1 - 1]

                if total <= limit:
                    return True

        return False

    def maxSideLength(self, mat, threshold):
        n = len(mat)
        m = len(mat[0])

        pref = [row[:] for row in mat]

        # Row-wise prefix sum
        for i in range(n):
            for j in range(1, m):
                pref[i][j] += pref[i][j - 1]

        # Column-wise prefix sum
        for j in range(m):
            for i in range(1, n):
                pref[i][j] += pref[i - 1][j]

        low, high = 1, min(n, m)
        ans = 0

        while low <= high:
            mid = (low + high) // 2
            if self.isValid(pref, mid, threshold):
                ans = mid
                low = mid + 1
            else:
                high = mid - 1

        return ans
```
