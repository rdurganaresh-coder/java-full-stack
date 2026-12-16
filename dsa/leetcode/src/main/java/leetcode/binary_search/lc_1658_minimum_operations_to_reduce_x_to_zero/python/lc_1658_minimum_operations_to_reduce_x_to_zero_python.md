[← Back to Binary Search](../../README.md)

# 🧩 #1658 — Minimum Operations to Reduce X to Zero (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `x`. In one operation, you can either remove the leftmost or the rightmost element from the array `nums` and subtract its value from `x`. Note that this **modifies** the array for future operations.

Return _the**minimum number** of operations to reduce _`x` _to**exactly**_ `0` _if it is possible_ _, otherwise, return_`-1`.

**Example 1:**
    
    
    **Input:** nums = [1,1,4,2,3], x = 5
    **Output:** 2
    **Explanation:** The optimal solution is to remove the last two elements to reduce x to zero.
    

**Example 2:**
    
    
    **Input:** nums = [5,6,7,8,9], x = 4
    **Output:** -1
    

**Example 3:**
    
    
    **Input:** nums = [3,2,20,1,1,3], x = 10
    **Output:** 5
    **Explanation:** The optimal solution is to remove the last three elements and the first two elements (5 operations in total) to reduce x to zero.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^4`
  * `1 <= x <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1658_MinimumOperationsToReduceXToZero_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1658_minimum_operations_to_reduce_x_to_zero/Solution1658_MinimumOperationsToReduceXToZero_Approach1_test.py) · [`Solution1658_MinimumOperationsToReduceXToZero_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1658_minimum_operations_to_reduce_x_to_zero/Solution1658_MinimumOperationsToReduceXToZero_Approach2_test.py)

### 🐍 Python 1: ᯓ★ 100% Beats ⚡︎ • Master Sliding Window ★ Less Theory • Pookie POTD! ✈︎ — [`Solution1658_MinimumOperationsToReduceXToZero_Approach1.py`](./Solution1658_MinimumOperationsToReduceXToZero_Approach1.py)

#### 📝 Explanation

***Small daily improvements over time lead to stunning results!***

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

**⧉ Approach**

---
**ᯓ★ Complexity**

**Time complexity:**

**Space complexity:**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/solutions/8535339/)_

```python
class Solution1658_MinimumOperationsToReduceXToZero_Approach1:
    def minOperations(self, nums, x):
        n = len(nums)
        total = sum(nums)
        target = total - x

        if target < 0:
            return -1

        if target == 0:
            return n

        left = 0
        s = 0
        longest = -1

        for right in range(n):

            s += nums[right]

            while left <= right and s > target:
                s -= nums[left]
                left += 1

            if s == target:
                longest = max(longest, right - left + 1)

        return -1 if longest == -1 else n - longest
```

### 🐍 Python 2: NeetCode Python — [`Solution1658_MinimumOperationsToReduceXToZero_Approach2.py`](./Solution1658_MinimumOperationsToReduceXToZero_Approach2.py)

```python
class Solution1658_MinimumOperationsToReduceXToZero_Approach2:
    def minOperations(self, nums: List[int], x: int) -> int:
        # determine sum of subarray remaining after reduction
        target_sum = sum(nums) - x
        # check that x could be reduced to zero
        if target_sum < 0:
            return -1

        n = len(nums)
        min_ops = -1

        # sliding window technique used to find candidate subarrays
        left = 0
        right = 0
        curr_sum = 0
        while right < n:
            curr_sum += nums[right] 
            right += 1

            while left < n and curr_sum > target_sum:
                curr_sum -= nums[left]
                left += 1

            if curr_sum == target_sum:
                ops = n - (right - left) # determine no. of operations used in reduction of nums to candidate subarray 
                min_ops = ops if min_ops == -1 else min(min_ops, ops) # determine if candidate is best candidate thus far

        return min_ops # return best candidate
```
