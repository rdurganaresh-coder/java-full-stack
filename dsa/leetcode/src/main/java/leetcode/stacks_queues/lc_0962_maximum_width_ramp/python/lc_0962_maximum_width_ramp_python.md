[← Back to Stacks & Queues](../../README.md)

# 🧩 #962 — Maximum Width Ramp (Python)

## 📖 Problem Statement

A **ramp** in an integer array `nums` is a pair `(i, j)` for which `i < j` and `nums[i] <= nums[j]`. The **width** of such a ramp is `j - i`.

Given an integer array `nums`, return _the maximum width of a**ramp** in _`nums`. If there is no **ramp** in `nums`, return `0`.

**Example 1:**
    
    
    **Input:** nums = [6,0,8,2,1,5]
    **Output:** 4
    **Explanation:** The maximum width ramp is achieved at (i, j) = (1, 5): nums[1] = 0 and nums[5] = 5.
    

**Example 2:**
    
    
    **Input:** nums = [9,8,1,0,1,9,4,0,4,1]
    **Output:** 7
    **Explanation:** The maximum width ramp is achieved at (i, j) = (2, 9): nums[2] = 1 and nums[9] = 1.
    

**Constraints:**

  * `2 <= nums.length <= 5 * 10^4`
  * `0 <= nums[i] <= 5 * 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0962_MaximumWidthRamp_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_0962_maximum_width_ramp/Solution0962_MaximumWidthRamp_Approach1_test.py) · [`Solution0962_MaximumWidthRamp_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_0962_maximum_width_ramp/Solution0962_MaximumWidthRamp_Approach2_test.py) · [`Solution0962_MaximumWidthRamp_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_0962_maximum_width_ramp/Solution0962_MaximumWidthRamp_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0962_MaximumWidthRamp_Approach1.py`](./Solution0962_MaximumWidthRamp_Approach1.py)

```python
class Solution0962_MaximumWidthRamp_Approach1:
    def maxWidthRamp(self, nums: List[int]) -> int:
        n = len(nums)
        max_width = 0
        for i in range(n):
            for j in range(i + 1, n):
                if nums[i] <= nums[j]:
                    max_width = max(max_width, j - i)
        return max_width
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0962_MaximumWidthRamp_Approach2.py`](./Solution0962_MaximumWidthRamp_Approach2.py)

```python
class Solution0962_MaximumWidthRamp_Approach2:
    def maxWidthRamp(self, nums: List[int]) -> int:
        n = len(nums)
        indices = [i for i in range(n)]

        # Sort indices based on corresponding values in nums and ensure stability
        indices.sort(key=lambda i: (nums[i], i))

        min_index = n  # Minimum index encountered so far
        max_width = 0

        # Calculate maximum width ramp
        for i in indices:
            max_width = max(max_width, i - min_index)
            min_index = min(min_index, i)

        return max_width
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0962_MaximumWidthRamp_Approach3.py`](./Solution0962_MaximumWidthRamp_Approach3.py)

```python
class Solution0962_MaximumWidthRamp_Approach3:
    def maxWidthRamp(self, nums: List[int]) -> int:
        n = len(nums)
        right_max = [None] * n

        # Fill right_max array with the maximum values from the right
        right_max[n - 1] = nums[n - 1]
        for i in range(n - 2, -1, -1):
            right_max[i] = max(right_max[i + 1], nums[i])

        left = 0
        right = 0
        max_width = 0

        # Traverse the array using left and right pointers
        while right < n:
            # Move left pointer forward if current left exceeds right_max
            while left < right and nums[left] > right_max[right]:
                left += 1
            max_width = max(max_width, right - left)
            right += 1

        return max_width
```
