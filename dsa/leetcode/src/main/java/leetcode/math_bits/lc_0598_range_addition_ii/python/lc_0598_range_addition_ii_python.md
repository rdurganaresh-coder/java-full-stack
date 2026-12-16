[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #598 — Range Addition II (Python)

## 📖 Problem Statement

You are given an `m x n` matrix `M` initialized with all `0`'s and an array of operations `ops`, where `ops[i] = [a_i, b_i]` means `M[x][y]` should be incremented by one for all `0 <= x < a_i` and `0 <= y < b_i`.

Count and return _the number of maximum integers in the matrix after performing all the operations_.

**Example 1:**

![](../java/images/lc_0598_range_addition_ii_img1.jpg)
    
    
    **Input:** m = 3, n = 3, ops = [[2,2],[3,3]]
    **Output:** 4
    **Explanation:** The maximum integer in M is 2, and there are four of it in M. So return 4.
    

**Example 2:**
    
    
    **Input:** m = 3, n = 3, ops = [[2,2],[3,3],[3,3],[3,3],[2,2],[3,3],[3,3],[3,3],[2,2],[3,3],[3,3],[3,3]]
    **Output:** 4
    

**Example 3:**
    
    
    **Input:** m = 3, n = 3, ops = []
    **Output:** 9
    

**Constraints:**

  * `1 <= m, n <= 4 * 10^4`
  * `0 <= ops.length <= 10^4`
  * `ops[i].length == 2`
  * `1 <= a_i <= m`
  * `1 <= b_i <= n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0598_RangeAdditionIi_test.py`](../../../../../../test/python/math_bits/lc_0598_range_addition_ii/Solution0598_RangeAdditionIi_test.py)

### 🐍 Python 1: 0 ms | Beats 100.00% | Effective Code Using Python — [`Solution0598_RangeAdditionIi.py`](./Solution0598_RangeAdditionIi.py)

```python
class Solution0598_RangeAdditionIi:
    def maxCount(self, m: int, n: int, ops: List[List[int]]) -> int:
        if not ops:
            return m * n
            exit()
        min_a = min(j[0] for j in ops)
        min_b = min(j[1] for j in ops)
        return min_a * min_b
```
