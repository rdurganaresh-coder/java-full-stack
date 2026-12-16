[← Back to Dynamic Programming](../../README.md)

# 🧩 #1035 — Uncrossed Lines (Python)

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2`. We write the integers of `nums1` and `nums2` (in the order they are given) on two separate horizontal lines.

We may draw connecting lines: a straight line connecting two numbers `nums1[i]` and `nums2[j]` such that:

  * `nums1[i] == nums2[j]`, and
  * the line we draw does not intersect any other connecting (non-horizontal) line.



Note that a connecting line cannot intersect even at the endpoints (i.e., each number can only belong to one connecting line).

Return _the maximum number of connecting lines we can draw in this way_.

**Example 1:**

![](../java/images/lc_1035_uncrossed_lines_img1.png)
    
    
    **Input:** nums1 = [1,4,2], nums2 = [1,2,4]
    **Output:** 2
    **Explanation:** We can draw 2 uncrossed lines as in the diagram.
    We cannot draw 3 uncrossed lines, because the line from nums1[1] = 4 to nums2[2] = 4 will intersect the line from nums1[2]=2 to nums2[1]=2.
    

**Example 2:**
    
    
    **Input:** nums1 = [2,5,1,2,5], nums2 = [10,5,2,1,5,2]
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** nums1 = [1,3,7,1,7,5], nums2 = [1,9,2,5,1]
    **Output:** 2
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 500`
  * `1 <= nums1[i], nums2[j] <= 2000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1035_UncrossedLines_Approach1_test.py`](../../../../../../test/python/dp/lc_1035_uncrossed_lines/Solution1035_UncrossedLines_Approach1_test.py) · [`Solution1035_UncrossedLines_Approach2_test.py`](../../../../../../test/python/dp/lc_1035_uncrossed_lines/Solution1035_UncrossedLines_Approach2_test.py) · [`Solution1035_UncrossedLines_Approach3_test.py`](../../../../../../test/python/dp/lc_1035_uncrossed_lines/Solution1035_UncrossedLines_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1035_UncrossedLines_Approach1.py`](./Solution1035_UncrossedLines_Approach1.py)

```python
class Solution1035_UncrossedLines_Approach1(object):
    def maxUncrossedLines(self, nums1, nums2):
        n1 = len(nums1)
        n2 = len(nums2)

        memo = {}

        def solve(i, j):
            if i <= 0 or j <= 0:
                return 0

            if (i, j) in memo:
                return memo[(i, j)]

            if nums1[i - 1] == nums2[j - 1]:
                memo[(i, j)] = 1 + solve(i - 1, j - 1)
            else:
                memo[(i, j)] = max(solve(i - 1, j), solve(i, j - 1))
            return memo[(i, j)]

        return solve(n1, n2)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1035_UncrossedLines_Approach2.py`](./Solution1035_UncrossedLines_Approach2.py)

```python
class Solution1035_UncrossedLines_Approach2(object):
    def maxUncrossedLines(self, nums1, nums2):
        n1 = len(nums1)
        n2 = len(nums2)

        dp = [[0] * (n2 + 1) for _ in range(n1 + 1)]

        for i in range(1, n1 + 1):
            for j in range(1, n2 + 1):
                if nums1[i - 1] == nums2[j - 1]:
                    dp[i][j] = 1 + dp[i - 1][j - 1]
                else:
                    dp[i][j] = max(dp[i][j - 1], dp[i - 1][j])

        return dp[n1][n2]
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1035_UncrossedLines_Approach3.py`](./Solution1035_UncrossedLines_Approach3.py)

```python
class Solution1035_UncrossedLines_Approach3(object):
    def maxUncrossedLines(self, nums1, nums2):
        n1 = len(nums1)
        n2 = len(nums2)

        dp = [0] * (n2 + 1)
        dpPrev = [0] * (n2 + 1)

        for i in range(1, n1 + 1):
            for j in range(1, n2 + 1):
                if nums1[i - 1] == nums2[j - 1]:
                    dp[j] = 1 + dpPrev[j - 1]
                else:
                    dp[j] = max(dp[j - 1], dpPrev[j])
            dpPrev = dp[:]

        return dp[n2]
```
