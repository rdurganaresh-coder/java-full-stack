[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #665 — Non-decreasing Array (Python)

## 📖 Problem Statement

Given an array `nums` with `n` integers, your task is to check if it could become non-decreasing by modifying **at most one element**.

We define an array is non-decreasing if `nums[i] <= nums[i + 1]` holds for every `i` (**0-based**) such that (`0 <= i <= n - 2`).

**Example 1:**
    
    
    **Input:** nums = [4,2,3]
    **Output:** true
    **Explanation:** You could modify the first 4 to 1 to get a non-decreasing array.
    

**Example 2:**
    
    
    **Input:** nums = [4,2,1]
    **Output:** false
    **Explanation:** You cannot get a non-decreasing array by modifying at most one element.
    

**Constraints:**

  * `n == nums.length`
  * `1 <= n <= 10^4`
  * `-10^5 <= nums[i] <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0665_NonDecreasingArray_test.py`](../../../../../../test/python/arrays/lc_0665_non_decreasing_array/Solution0665_NonDecreasingArray_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0665_NonDecreasingArray.py`](./Solution0665_NonDecreasingArray.py)

```python
class Solution0665_NonDecreasingArray:
    def checkPossibility(self, nums):
        if len(nums) <= 2:
            return True
        changed = False
        for i, num in enumerate(nums):
            if i == len(nums) - 1 or num <= nums[i + 1]:
                continue
            if changed:
                return False
            if i == 0 or nums[i + 1] >= nums[i - 1]:
                nums[i] = nums[i + 1]
            else:
                nums[i + 1] = nums[i]
            changed = True
        return True
```
