[← Back to Binary Search](../../README.md)

# 🧩 #1891 — Cutting Ribbons (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/cutting-ribbons/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1891_CuttingRibbons_test.py`](../../../../../../test/python/binary_search/lc_1891_cutting_ribbons/Solution1891_CuttingRibbons_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1891_CuttingRibbons.py`](./Solution1891_CuttingRibbons.py)

```python
class Solution1891_CuttingRibbons:
    def maxLength(self, ribbons: list[int], k: int) -> int:
        # Binary search bounds
        left = 0
        right = max(ribbons)

        # Perform binary search on the ribbon length
        while left < right:
            middle = (
                left + right + 1
            ) // 2  # Use upper mid to prevent infinite loops
            if self._is_possible(middle, ribbons, k):
                # If it's possible to make `k` pieces of length `middle`, search the higher range
                left = middle
            else:
                # Otherwise, search the lower range
                right = middle - 1

        return left

    def _is_possible(self, x: int, ribbons: list[int], k: int) -> bool:
        total_ribbons = 0
        for ribbon in ribbons:
            # Number of pieces the current ribbon can contribute
            total_ribbons += ribbon // x
            # If the total reaches or exceeds `k`, we can stop early
            if total_ribbons >= k:
                return True
        # It's not possible to make the cut
        return False
```
