[← Back to Binary Search](../../README.md)

# 🧩 #2779 — Maximum Beauty of an Array After Applying Operation (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `nums` and a **non-negative** integer `k`.

In one operation, you can do the following:

  * Choose an index `i` that **hasn't been chosen before** from the range `[0, nums.length - 1]`.
  * Replace `nums[i]` with any integer from the range `[nums[i] - k, nums[i] + k]`.



The **beauty** of the array is the length of the longest subsequence consisting of equal elements.

Return _the**maximum** possible beauty of the array _`nums` _after applying the operation any number of times._

**Note** that you can apply the operation to each index **only once**.

A **subsequence** of an array is a new array generated from the original array by deleting some elements (possibly none) without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [4,6,1,2], k = 2
    **Output:** 3
    **Explanation:** In this example, we apply the following operations:
    - Choose index 1, replace it with 4 (from range [4,8]), nums = [4,4,1,2].
    - Choose index 3, replace it with 4 (from range [0,4]), nums = [4,4,1,4].
    After the applied operations, the beauty of the array nums is 3 (subsequence consisting of indices 0, 1, and 3).
    It can be proven that 3 is the maximum possible length we can achieve.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,1], k = 10
    **Output:** 4
    **Explanation:** In this example we don't have to apply any operations.
    The beauty of the array nums is 4 (whole array).
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i], k <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1_test.py`](../../../../../../test/python/binary_search/lc_2779_maximum_beauty_of_an_array_after_applying_operation/Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1_test.py) · [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2_test.py`](../../../../../../test/python/binary_search/lc_2779_maximum_beauty_of_an_array_after_applying_operation/Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2_test.py) · [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3_test.py`](../../../../../../test/python/binary_search/lc_2779_maximum_beauty_of_an_array_after_applying_operation/Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1.py`](./Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1.py)

```python
class Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach1:
    def maximumBeauty(self, nums: list[int], k: int) -> int:
        nums.sort()
        max_beauty = 0

        for i, num in enumerate(nums):
            # Find the farthest index where the value is within the range [num, num + 2 * k]
            upper_bound = self._find_upper_bound(nums, num + 2 * k)
            # Update the maximum beauty based on the current range
            max_beauty = max(max_beauty, upper_bound - i + 1)

        return max_beauty

    def _find_upper_bound(self, arr: list[int], val: int) -> int:
        low, high, result = 0, len(arr) - 1, 0

        # Perform binary search to find the upper bound
        while low <= high:
            mid = low + (high - low) // 2
            if arr[mid] <= val:
                result = mid  # Update the result and move to the right half
                low = mid + 1
            else:
                high = mid - 1  # Move to the left half

        return result
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2.py`](./Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2.py)

```python
class Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach2:
    def maximumBeauty(self, nums: list[int], k: int) -> int:
        nums.sort()
        left = 0
        max_beauty = 0

        # Iterate through the array with the right pointer
        for right in range(len(nums)):
            # Move the left pointer to maintain the valid range
            while nums[right] - nums[left] > 2 * k:
                left += 1
            # Update the maximum beauty based on the current range
            # We do not add 1 here as right is already pointing to one position beyond the valid range.
            max_beauty = max(max_beauty, right - left + 1)

        return max_beauty
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3.py`](./Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3.py)

```python
class Solution2779_MaximumBeautyOfAnArrayAfterApplyingOperation_Approach3:
    def maximumBeauty(self, nums: list[int], k: int) -> int:
        # If there's only one element, the maximum beauty is 1
        if len(nums) == 1:
            return 1

        max_value = max(nums)  # Find the maximum value in nums
        count = [0] * (max_value + 1)  # Array to track count changes

        # Update the count array for the range [val - k, val + k]
        for num in nums:
            count[max(num - k, 0)] += 1  # Increment at the start of the range
            if num + k + 1 <= max_value:
                count[num + k + 1] -= 1  # Decrement after the range

        max_beauty = 0
        current_sum = 0  # Tracks the running sum of counts

        # Calculate the prefix sum and find the maximum beauty
        for val in count:
            current_sum += val
            max_beauty = max(max_beauty, current_sum)

        return max_beauty
```
