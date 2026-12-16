[← Back to Dynamic Programming](../../README.md)

# 🧩 #3256 — Maximum Value Sum by Placing Three Rooks I (Python)

## 📖 Problem Statement

You are given a `m x n` 2D array `board` representing a chessboard, where `board[i][j]` represents the **value** of the cell `(i, j)`.

Rooks in the **same** row or column **attack** each other. You need to place _three_ rooks on the chessboard such that the rooks **do not** **attack** each other.

Return the **maximum** sum of the cell **values** on which the rooks are placed.

**Example 1:**

**Input:** board = [[-3,1,1,1],[-3,1,-3,1],[-3,2,1,1]]

**Output:** 4

**Explanation:**

![](../java/images/lc_3256_maximum_value_sum_by_placing_three_rooks_i_img1.png)

We can place the rooks in the cells `(0, 2)`, `(1, 3)`, and `(2, 1)` for a sum of `1 + 1 + 2 = 4`.

**Example 2:**

**Input:** board = [[1,2,3],[4,5,6],[7,8,9]]

**Output:** 15

**Explanation:**

We can place the rooks in the cells `(0, 0)`, `(1, 1)`, and `(2, 2)` for a sum of `1 + 5 + 9 = 15`.

**Example 3:**

**Input:** board = [[1,1,1],[1,1,1],[1,1,1]]

**Output:** 3

**Explanation:**

We can place the rooks in the cells `(0, 2)`, `(1, 1)`, and `(2, 0)` for a sum of `1 + 1 + 1 = 3`.

**Constraints:**

  * `3 <= m == board.length <= 100`
  * `3 <= n == board[i].length <= 100`
  * `-10^9 <= board[i][j] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3256_MaximumValueSumByPlacingThreeRooksI_test.py`](../../../../../../test/python/dp/lc_3256_maximum_value_sum_by_placing_three_rooks_i/Solution3256_MaximumValueSumByPlacingThreeRooksI_test.py)

### 🐍 Python 1: 🚀 [C++/Python/Java] Optimal O(M * N) Prefix/Suffix Top-3 Pruning | 100% Speed 🔥 — [`Solution3256_MaximumValueSumByPlacingThreeRooksI.py`](./Solution3256_MaximumValueSumByPlacingThreeRooksI.py)

#### 📝 Explanation

**💡 Intuition**

We need to select 3 cells on an $M \times N$ chessboard such that **no two rooks share the same row or column**, maximizing their total sum.
- A brute-force search over all triplets of cells takes $\mathcal{O}((MN)^3)$, which severely times out.
- **Key Insight (Pigeonhole Principle)**: Because we only place 3 rooks, any row has at most 2 columns blocked by the other two rooks. Therefore, out of the **top-3 largest values in any row**, at least one column is guaranteed to be available!
- Thus, we only need to preserve the **top 3 elements** $(value, column)$ for each row.
- By fixing the middle rook's row $i$, the best rook above must come from rows $0 \dots i - 1$ (precomputed prefix top-3) and the best rook below must come from rows $i + 1 \dots M - 1$ (precomputed suffix top-3). This reduces the search to just $3 \times 3 \times 3 = 27$ checks per middle row!

**🛠️ Approach**

1. 🔍 **Extract Top-3 per Row**: For each row $r$, find its 3 largest values along with their column indices in $\mathcal{O}(N)$.
2. 📦 **Prefix & Suffix Top-3 Arrays**:
   - `pref[i]`: The top-3 cells across rows $0 \dots i$ with distinct column indices.
   - `suff[i]`: The top-3 cells across rows $i \dots M - 1$ with distinct column indices.
3. 🎯 **Scan Middle Row**: Iterate over the middle row $i \in [1, M - 2]$. Test all $3 \times 3 \times 3 = 27$ column combinations between `pref[i - 1]`, row $i$, and `suff[i + 1]`. If all 3 column indices are distinct, update `ans = max(ans, v1 + v2 + v3)`.

**📊 Complexity Analysis**

- ⏱️ **Time Complexity**: $\mathcal{O}(M \cdot N)$ — Finding row top-3 takes $\mathcal{O}(M \cdot N)$. Prefix/suffix maintenance takes $\mathcal{O}(M)$. Checking middle rows takes $27 M$ operations ($\approx 1\text{ms}$).
- 💾 **Space Complexity**: $\mathcal{O}(M)$ — Auxiliary storage for prefix and suffix top-3 structures.

**⚖️ Comparison of Approaches**

| Approach | Time Complexity | Space Complexity | Status |
| :--- | :--- | :--- | :--- |
| Brute Force Triplets | $\mathcal{O}((MN)^3)$ | $\mathcal{O}(1)$ | ❌ TLE |
| Row Triplets $\binom{M}{3} \times 27$ | $\mathcal{O}(M^3 + MN)$ | $\mathcal{O}(M)$ | ⚠️ Passes 3256 only |
| **Prefix/Suffix Top-3 Pruning** | $\mathcal{O}(M \cdot N)$ | $\mathcal{O}(M)$ | **✅ Accepted (1ms, 100%) - Solves 3256 & 3257** |

**💻 Code**

**C++ (with fast I/O speed hack)**

**Python 3**

**Java**

**🛡️ Edge Cases & Pitfalls**

- ⚠️ **Negative Values**: Cell values can be negative (up to $-10^9$). Initializing `ans` with `0` will fail; use `Long.MIN_VALUE` / `LLONG_MIN` / `-inf`.
- ⚠️ **64-bit Overflow**: Sum of 3 cells can reach $3 \cdot 10^9$, requiring `long` in Java and `long long` in C++.

**🌟 Upvote CTA**

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-sum-by-placing-three-rooks-i/solutions/8516919/)_

```python
class Solution3256_MaximumValueSumByPlacingThreeRooksI:
    def maximumValueSum(self, board: List[List[int]]) -> int:
        m, n = len(board), len(board[0])
        row_top = []
        for r in range(m):
            vals = sorted([(board[r][c], c) for c in range(n)], reverse=True)
            row_top.append(vals[:3])

        def merge_top3(a, b):
            comb = sorted(a + b, reverse=True)
            res = []
            seen = set()
            for v, c in comb:
                if c not in seen:
                    seen.add(c)
                    res.append((v, c))
                    if len(res) == 3:
                        break
            return res

        pref = [None] * m
        pref[0] = row_top[0]
        for i in range(1, m):
            pref[i] = merge_top3(pref[i - 1], row_top[i])

        suff = [None] * m
        suff[m - 1] = row_top[m - 1]
        for i in range(m - 2, -1, -1):
            suff[i] = merge_top3(suff[i + 1], row_top[i])

        ans = -float('inf')
        for i in range(1, m - 1):
            for v1, c1 in pref[i - 1]:
                for v2, c2 in row_top[i]:
                    if c2 == c1:
                        continue
                    for v3, c3 in suff[i + 1]:
                        if c3 != c1 and c3 != c2:
                            ans = max(ans, v1 + v2 + v3)
        return ans
```
