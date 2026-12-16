[← Back to Matrices & Grids](../../README.md)

# 🧩 #3212 — Count Submatrices With Equal Frequency of X and Y (Python)

## 📖 Problem Statement

Given a 2D character matrix `grid`, where `grid[i][j]` is either `'X'`, `'Y'`, or `'.'`, return the number of submatrices that contain:

  * `grid[0][0]`
  * an **equal** frequency of `'X'` and `'Y'`.
  * **at least** one `'X'`.



**Example 1:**

**Input:** grid = [["X","Y","."],["Y",".","."]]

**Output:** 3

**Explanation:**

**![](../java/images/lc_3212_count_submatrices_with_equal_frequency_of_x_and_y_img1.png)**

**Example 2:**

**Input:** grid = [["X","X"],["X","Y"]]

**Output:** 0

**Explanation:**

No submatrix has an equal frequency of `'X'` and `'Y'`.

**Example 3:**

**Input:** grid = [[".","."],[".","."]]

**Output:** 0

**Explanation:**

No submatrix has at least one `'X'`.

**Constraints:**

  * `1 <= grid.length, grid[i].length <= 1000`
  * `grid[i][j]` is either `'X'`, `'Y'`, or `'.'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1_test.py`](../../../../../../test/python/matrix/lc_3212_count_submatrices_with_equal_frequency_of_x_and_y/Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1_test.py) · [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2_test.py`](../../../../../../test/python/matrix/lc_3212_count_submatrices_with_equal_frequency_of_x_and_y/Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2_test.py) · [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3_test.py`](../../../../../../test/python/matrix/lc_3212_count_submatrices_with_equal_frequency_of_x_and_y/Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1.py`](./Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1.py)

```python
class Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach1:
    def numberOfSubmatrices(self, grid: List[List[str]]) -> int:
        n, m = len(grid), len(grid[0])
        ans = 0
        sum = [[[0, 0] for _ in range(m + 1)] for _ in range(n + 1)]

        for i in range(n):
            for j in range(m):
                if grid[i][j] == "X":
                    sum[i + 1][j + 1][0] = (
                        sum[i + 1][j][0] + sum[i][j + 1][0] - sum[i][j][0] + 1
                    )
                    sum[i + 1][j + 1][1] = 1
                elif grid[i][j] == "Y":
                    sum[i + 1][j + 1][0] = (
                        sum[i + 1][j][0] + sum[i][j + 1][0] - sum[i][j][0] - 1
                    )
                    sum[i + 1][j + 1][1] = sum[i + 1][j][1] | sum[i][j + 1][1]
                else:
                    sum[i + 1][j + 1][0] = (
                        sum[i + 1][j][0] + sum[i][j + 1][0] - sum[i][j][0]
                    )
                    sum[i + 1][j + 1][1] = sum[i + 1][j][1] | sum[i][j + 1][1]
                if sum[i + 1][j + 1][0] == 0 and sum[i + 1][j + 1][1] == 1:
                    ans += 1

        return ans
```

### 🐍 Python 2: ✅ Two Simple Lines of Code — [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2.py`](./Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

_Explanation source: [original post](https://leetcode.com/problems/count-submatrices-with-equal-frequency-of-x-and-y/solutions/7666169/)_

```python
class Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2:
    def numberOfSubmatrices(self, g: List[List[str]]) -> int:
        p = (accumulate(map({'X':1,'Y':1j,'.':0}.get,r)) for r in g)
        return sum(0<q.real==q.imag for c in zip(*p) for q in accumulate(c))
```

### 🐍 Python 3: solved using 2 - 2d prefix sum and 1 2d prefix sum | reduced space | video solution available — [`Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3.py`](./Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3.py)

#### 📝 Explanation

**Intuition**

**Two 2d prefix sum only**

Steps:
1. consider every index(i,j) as the bottom right corner of the submatrix
2. find sum of X and Y in the submatrix from (0,0) to (i,j)
3. used 2d prefix sum, sum[i][j] = sum[i-1][j] + sum[i][j-1] - sum[i-1][j-1] + 1 (if it is the X in case of sumX and y in case of sumY else 0 in both the cases)
4. if sumX[i][j] == sumY[i][j] and sumX[i][j]>0 then increase answer by one

**Even no need of 2d arrays that is for explanation only, you can do it using only 1d arrays**

**1d Arrays**

**please upvote and checkout the channel for more such videos**

_Explanation source: [original post](https://leetcode.com/problems/count-submatrices-with-equal-frequency-of-x-and-y/solutions/7662806/)_

```python
class Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3:
    def numberOfSubmatrices(self, grid):
        m, n = len(grid), len(grid[0])
        ans = 0

        px = [[0] * n for _ in range(m)]
        py = [[0] * n for _ in range(m)]

        for i in range(m):
            for j in range(n):
                px[i][j] = 1 if grid[i][j] == 'X' else 0
                py[i][j] = 1 if grid[i][j] == 'Y' else 0

                if i > 0:
                    px[i][j] += px[i - 1][j]
                    py[i][j] += py[i - 1][j]
                if j > 0:
                    px[i][j] += px[i][j - 1]
                    py[i][j] += py[i][j - 1]
                if i > 0 and j > 0:
                    px[i][j] -= px[i - 1][j - 1]
                    py[i][j] -= py[i - 1][j - 1]

                if px[i][j] == py[i][j] and px[i][j] > 0:
                    ans += 1

        return ans
```
