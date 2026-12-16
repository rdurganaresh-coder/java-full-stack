[← Back to Binary Search](../../README.md)

# 🧩 #704 — Binary Search (Python)

## 📖 Problem Statement

Given an array of integers `nums` which is sorted in ascending order, and an integer `target`, write a function to search `target` in `nums`. If `target` exists, then return its index. Otherwise, return `-1`.

You must write an algorithm with `O(log n)` runtime complexity.

**Example 1:**
    
    
    **Input:** nums = [-1,0,3,5,9,12], target = 9
    **Output:** 4
    **Explanation:** 9 exists in nums and its index is 4
    

**Example 2:**
    
    
    **Input:** nums = [-1,0,3,5,9,12], target = 2
    **Output:** -1
    **Explanation:** 2 does not exist in nums so return -1
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^4 < nums[i], target < 10^4`
  * All the integers in `nums` are **unique**.
  * `nums` is sorted in ascending order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0704_BinarySearch_Approach1_test.py`](../../../../../../test/python/binary_search/lc_0704_binary_search/Solution0704_BinarySearch_Approach1_test.py) · [`Solution0704_BinarySearch_Approach2_test.py`](../../../../../../test/python/binary_search/lc_0704_binary_search/Solution0704_BinarySearch_Approach2_test.py) · [`Solution0704_BinarySearch_Approach3_test.py`](../../../../../../test/python/binary_search/lc_0704_binary_search/Solution0704_BinarySearch_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0704_BinarySearch_Approach1.py`](./Solution0704_BinarySearch_Approach1.py)

```python
class Solution0704_BinarySearch_Approach1:
    def search(self, nums: List[int], target: int) -> int:
        # Set the left and right boundaries
        left = 0
        right = len(nums) - 1

        # Under this condition
        while left <= right:
            # Get the middle index and the middle value.
            mid = (left + right) // 2

            # Case 1, return the middle index.
            if nums[mid] == target:
                return mid
            # Case 2, discard the smaller half.
            elif nums[mid] < target:
                left = mid + 1                 
            # Case 3, discard the larger half.         
            else:
                right = mid - 1

        # If we finish the search without finding target, return -1.
        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0704_BinarySearch_Approach2.py`](./Solution0704_BinarySearch_Approach2.py)

```python
class Solution0704_BinarySearch_Approach2:
    def search(self, nums: List[int], target: int) -> int:
        # Set the left and right boundaries
        left = 0
        right = len(nums)

        while left < right:
            mid = (left + right) // 2
            if nums[mid] <= target:
                left = mid + 1
            else:
                right = mid

        if left > 0 and nums[left - 1] == target:
            return left - 1
        else:
            return -1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0704_BinarySearch_Approach3.py`](./Solution0704_BinarySearch_Approach3.py)

```python
class Solution0704_BinarySearch_Approach3:
    def search(self, nums: List[int], target: int) -> int:
        # Set the left and right boundaries
        left = 0
        right = len(nums)

        while left < right:
            mid = (left + right) // 2
            if nums[mid] >= target:
                right = mid
            else:
                left = mid + 1

        if left < len(nums) and nums[left] == target:
            return left
        else:
            return -1
```
