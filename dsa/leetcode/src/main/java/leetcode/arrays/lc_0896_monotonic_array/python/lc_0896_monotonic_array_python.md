[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #896 — Monotonic Array (Python)

## 📖 Problem Statement

An array is **monotonic** if it is either monotone increasing or monotone decreasing.

An array `nums` is monotone increasing if for all `i <= j`, `nums[i] <= nums[j]`. An array `nums` is monotone decreasing if for all `i <= j`, `nums[i] >= nums[j]`.

Given an integer array `nums`, return `true` _if the given array is monotonic, or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** nums = [1,2,2,3]
    **Output:** true
    

**Example 2:**
    
    
    **Input:** nums = [6,5,4,4]
    **Output:** true
    

**Example 3:**
    
    
    **Input:** nums = [1,3,2]
    **Output:** false
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^5 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0896_MonotonicArray_test.py`](../../../../../../test/python/arrays/lc_0896_monotonic_array/Solution0896_MonotonicArray_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0896_MonotonicArray.py`](./Solution0896_MonotonicArray.py)

```python
class Solution0896_MonotonicArray:
    def isMonotonic(self, nums: List[int]) -> bool:
        increasing = decreasing = True
        
        for i in range(len(nums) - 1):
            if nums[i] > nums[i + 1]:
                increasing = False
            if nums[i] < nums[i + 1]:
                decreasing = False
        
        return increasing or decreasing
```
