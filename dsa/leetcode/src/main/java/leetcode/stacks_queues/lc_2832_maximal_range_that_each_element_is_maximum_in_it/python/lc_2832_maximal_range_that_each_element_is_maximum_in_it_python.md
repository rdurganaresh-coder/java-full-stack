[← Back to Stacks & Queues](../../README.md)

# 🧩 #2832 — Maximal Range That Each Element Is Maximum in It (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/maximal-range-that-each-element-is-maximum-in-it/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2832_MaximalRangeThatEachElementIsMaximumInIt_test.py`](../../../../../../test/python/stacks_queues/lc_2832_maximal_range_that_each_element_is_maximum_in_it/Solution2832_MaximalRangeThatEachElementIsMaximumInIt_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2832_MaximalRangeThatEachElementIsMaximumInIt.py`](./Solution2832_MaximalRangeThatEachElementIsMaximumInIt.py)

```python
class Solution2832_MaximalRangeThatEachElementIsMaximumInIt:
    def maximumLengthOfRanges(self, nums):
        n = len(nums)
        left = [0] * n
        right = [0] * n
        idx_stack = []

        # Calculate left boundaries
        for curr_idx in range(n):
            while idx_stack and nums[idx_stack[-1]] < nums[curr_idx]:
                idx_stack.pop()
            left[curr_idx] = -1 if not idx_stack else idx_stack[-1]
            idx_stack.append(curr_idx)

        # Clear the stack for reuse
        idx_stack = []

        # Calculate right boundaries
        for curr_idx in range(n - 1, -1, -1):
            while idx_stack and nums[idx_stack[-1]] < nums[curr_idx]:
                idx_stack.pop()
            right[curr_idx] = n if not idx_stack else idx_stack[-1]
            idx_stack.append(curr_idx)

        # Calculate the maximal range for each element
        ans = [0] * n
        for curr_idx in range(n):
            ans[curr_idx] = right[curr_idx] - left[curr_idx] - 1

        return ans
```
