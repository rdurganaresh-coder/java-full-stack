[← Back to Stacks & Queues](../../README.md)

# 🧩 #1574 — Shortest Subarray to be Removed to Make Array Sorted (Python)

## 📖 Problem Statement

Given an integer array `arr`, remove a subarray (can be empty) from `arr` such that the remaining elements in `arr` are **non-decreasing**.

Return _the length of the shortest subarray to remove_.

A **subarray** is a contiguous subsequence of the array.

**Example 1:**
    
    
    **Input:** arr = [1,2,3,10,4,2,3,5]
    **Output:** 3
    **Explanation:** The shortest subarray we can remove is [10,4,2] of length 3. The remaining elements after that will be [1,2,3,3,5] which are sorted.
    Another correct solution is to remove the subarray [3,10,4].
    

**Example 2:**
    
    
    **Input:** arr = [5,4,3,2,1]
    **Output:** 4
    **Explanation:** Since the array is strictly decreasing, we can only keep a single element. Therefore we need to remove a subarray of length 4, either [5,4,3,2] or [4,3,2,1].
    

**Example 3:**
    
    
    **Input:** arr = [1,2,3]
    **Output:** 0
    **Explanation:** The array is already non-decreasing. We do not need to remove any elements.
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `0 <= arr[i] <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1574_shortest_subarray_to_be_removed_to_make_array_sorted/Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1_test.py) · [`Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1574_shortest_subarray_to_be_removed_to_make_array_sorted/Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1.py`](./Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1.py)

```python
class Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach1:
    def helper_binary_search(self, arr, left, right, target):
        # Find the first index where arr[mid] >= target
        # finding lowerbound
        while left < right:
            mid = left + (right - left) // 2
            if arr[mid] >= target:
                right = mid
            else:
                left = mid + 1
        return left

    def findLengthOfShortestSubarray(self, arr):
        n = len(arr)
        left, right = 0, n - 1

        # Find the longest non-decreasing subarray from the left
        while left + 1 < n and arr[left] <= arr[left + 1]:
            left += 1

        # Find the longest non-decreasing subarray from the right
        while right - 1 >= 0 and arr[right] >= arr[right - 1]:
            right -= 1

        # If the entire array is already sorted
        if left >= right:
            return 0

        # Start with removing either left or right part completely
        ans = min(n - (left + 1), right)

        # Try to merge the left and right parts
        for i in range(left + 1):
            j = self.helper_binary_search(arr, right, n, arr[i])
            ans = min(ans, j - (i + 1))

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2.py`](./Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2.py)

```python
class Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2:
    def findLengthOfShortestSubarray(self, arr: List[int]) -> int:
        right = len(arr) - 1
        while right > 0 and arr[right] >= arr[right - 1]:
            right -= 1

        ans = right
        left = 0
        while left < right and (left == 0 or arr[left - 1] <= arr[left]):
            # find next valid number after arr[left]
            while right < len(arr) and arr[left] > arr[right]:
                right += 1
            # save length of removed subarray
            ans = min(ans, right - left - 1)
            left += 1
        return ans
```
