[← Back to Matrices & Grids](../../README.md)

# 🧩 #3070 — Count Submatrices with Top-Left Element and Sum Less Than k (Python)

## 📖 Problem Statement

You are given a **0-indexed** integer matrix `grid` and an integer `k`.

Return _the**number** of submatrices that contain the top-left element of the_ `grid`, _and have a sum less than or equal to_`k`.

**Example 1:**

![](../java/images/lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k_img1.png)
    
    
    **Input:** grid = [[7,6,3],[6,6,1]], k = 18
    **Output:** 4
    **Explanation:** There are only 4 submatrices, shown in the image above, that contain the top-left element of grid, and have a sum less than or equal to 18.

**Example 2:**

![](../java/images/lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k_img2.png)
    
    
    **Input:** grid = [[7,2,9],[1,5,0],[2,6,6]], k = 20
    **Output:** 6
    **Explanation:** There are only 6 submatrices, shown in the image above, that contain the top-left element of grid, and have a sum less than or equal to 20.
    

**Constraints:**

  * `m == grid.length `
  * `n == grid[i].length`
  * `1 <= n, m <= 1000 `
  * `0 <= grid[i][j] <= 1000`
  * `1 <= k <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1_test.py`](../../../../../../test/python/matrix/lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k/Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1_test.py) · [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2_test.py`](../../../../../../test/python/matrix/lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k/Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2_test.py) · [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3_test.py`](../../../../../../test/python/matrix/lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k/Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1.py`](./Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1.py)

```python
class Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1:
    def countSubmatrices(self, grid: List[List[int]], k: int) -> int:
        m, n = len(grid), len(grid[0])
        cols = [0] * n
        res = 0

        for i in range(m):
            row_sum = 0
            for j in range(n):
                cols[j] += grid[i][j]
                row_sum += cols[j]
                if row_sum <= k:
                    res += 1

        return res
```

### 🐍 Python 2: 2D prefix sum/DP with early stop|beats 100% — [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2.py`](./Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Reuse `grid` to store the prefix sums.
The very crucial recurrence is `grid[i][j]=grid[i-1][j]+grid[i][j-1]-grid[i-1][j-1]`. It's to see the 2D prefix sum `grid[i-1][j-1]` cannot be computed twice.
Since each `grid[i][j]>=0`, put the early stop mechanism rather than branchless code.

Since the code is based on a recurrence, it can be classified as DP.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `r=|grid|`, `c=|grid[0]`
2. Let `cnt=0` be the returning variable; & let `brCol` denote the number for col `j<brCol` needing to check.
3. check `grid[0][0]>k`, if yes return 0
4. otherwise `cnt++`
5. Let's consider the 0th row as follows:

6. Proceed a double loop to complete the task:

7. Add a Python code in the similar way
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(rc)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Extra: $O(1)$
**Code|C++ 0ms**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/count-submatrices-with-top-left-element-and-sum-less-than-k/solutions/7655319/)_

```python
class Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach2:
    def countSubmatrices(self, grid: List[List[int]], k: int) -> int:
        r, c=len(grid), len(grid[0])
        cnt, brCol=0, c
        if grid[0][0]>k:
            return 0
        cnt+=1
        for j in range(1, c):
            grid[0][j]+=grid[0][j-1]
            if grid[0][j]>k:
                brCol=j
                break
            cnt+=1
        for i in range(1, r):
            grid[i][0]+=grid[i-1][0]
            if grid[i][0]>k:
                break
            cnt+=1
            for j in range(1, brCol):
                grid[i][j]+=grid[i-1][j]+grid[i][j-1]-grid[i-1][j-1]
                if grid[i][j]>k:
                    brCol=j
                    break
                cnt+=1
        return cnt
```

### 🐍 Python 3: 2D Prefix Sum | Begineer Friendly ✨ | with Dry Run  — [`Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3.py`](./Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3.py)

#### 📝 Explanation

**Intuition**

... Every valid submatrix must start at `(0,0)`,  so we only care about top-left anchored rectangles.
... A 2D prefix sum gives us the sum of any such rectangle in O(1).
... We can build the prefix sum on the fly while scanning, and check the condition at each cell instantly.
... No need for a separate pass , compute and check in one go.

---

**Approach**

We use a `(m+1) x (n+1)` prefix sum table `px`, padded with zeros on the top and left to avoid boundary checks.

Take this example grid and its prefix sum table built side by side:

At each cell `(i,j)` in the grid, we fill `px[i+1][j+1]` using:

... `px[i][j+1]` is the sum of everything above.
... `px[i+1][j]` is the sum of everything to the left.
... `px[i][j]` is subtracted because the top-left overlap gets counted twice.

After computing `px[i+1][j+1]`, if it is `<= k`, we count this submatrix.

---

**Dry Run**

**i=0:**

**i=1:**

**i=2:**

**Answer = 6 ✓**

---

**Complexity**

- Time complexity: $$O(m \times n)$$ ... one pass through every cell, O(1) work each.

- Space complexity: $$O(m \times n)$$ ... for the prefix sum table of size `(m+1) x (n+1)`.

---

_Explanation source: [original post](https://leetcode.com/problems/count-submatrices-with-top-left-element-and-sum-less-than-k/solutions/7655586/)_

```python
# Added using AI
class Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3:
    def countSubmatrices(self, grid: list[list[int]], k: int) -> int:
        m, n = len(grid), len(grid[0])
        ans = 0
        px = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(m):
            for j in range(n):
                px[i+1][j+1] = grid[i][j] + px[i][j+1] + px[i+1][j] - px[i][j]
                if px[i+1][j+1] <= k:
                    ans += 1
        return ans
```
