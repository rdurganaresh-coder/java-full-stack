[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1121 — Divide Array Into Increasing Sequences (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/divide-array-into-increasing-sequences/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1121_DivideArrayIntoIncreasingSequences_test.py`](../../../../../../test/python/arrays/lc_1121_divide_array_into_increasing_sequences/Solution1121_DivideArrayIntoIncreasingSequences_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1121_DivideArrayIntoIncreasingSequences.py`](./Solution1121_DivideArrayIntoIncreasingSequences.py)

```python
class Solution1121_DivideArrayIntoIncreasingSequences:
    def canDivideIntoSubsequences(self, nums: List[int], k: int) -> bool:
        pre = nums[0]
        cnt = 0
        for n in nums:
            if pre == n:
                cnt += 1
            else:
                pre = n
                cnt = 1
            if cnt * k > len(nums):
                return False
        return True
```
