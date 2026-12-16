[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #280 — Wiggle Sort (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/wiggle-sort/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution0280_WiggleSort_test.py`](../../../../../../test/python/arrays/lc_0280_wiggle_sort/Solution0280_WiggleSort_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0280_WiggleSort.py`](./Solution0280_WiggleSort.py)

```python
class Solution0280_WiggleSort:
    def wiggleSort(self, nums: List[int]) -> None:
        for i in range(1, len(nums)):
            if (i % 2 == 1 and nums[i] < nums[i - 1]) or (i % 2 == 0 and nums[i] > nums[i - 1]):
                nums[i], nums[i - 1] = nums[i - 1], nums[i]
```
