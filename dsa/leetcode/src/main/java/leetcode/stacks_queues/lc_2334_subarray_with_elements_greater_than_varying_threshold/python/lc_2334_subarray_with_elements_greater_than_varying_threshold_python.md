[← Back to Stacks & Queues](../../README.md)

# 🧩 #2334 — Subarray With Elements Greater Than Varying Threshold (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `threshold`.

Find any subarray of `nums` of length `k` such that **every** element in the subarray is **greater** than `threshold / k`.

Return _the**size** of **any** such subarray_. If there is no such subarray, return `-1`.

A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,3,4,3,1], threshold = 6
    **Output:** 3
    **Explanation:** The subarray [3,4,3] has a size of 3, and every element is greater than 6 / 3 = 2.
    Note that this is the only valid subarray.
    

**Example 2:**
    
    
    **Input:** nums = [6,5,6,5,8], threshold = 7
    **Output:** 1
    **Explanation:** The subarray [8] has a size of 1, and 8 > 7 / 1 = 7. So 1 is returned.
    Note that the subarray [6,5] has a size of 2, and every element is greater than 7 / 2 = 3.5. 
    Similarly, the subarrays [6,5,6], [6,5,6,5], [6,5,6,5,8] also satisfy the given conditions.
    Therefore, 2, 3, 4, or 5 may also be returned.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i], threshold <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold_test.py`](../../../../../../test/python/stacks_queues/lc_2334_subarray_with_elements_greater_than_varying_threshold/Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold_test.py)

### 🐍 Python 1: concise mono stacks — [`Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold.py`](./Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold.py)

#### 📝 Explanation

**Intuition**

The problem is to find any subarray of a given size `k` where each element in the subarray is greater than the `threshold / k`. The challenge is to efficiently determine the maximum possible size of such a subarray for which the condition holds.

**Approach**

The solution involves determining for each element in the array, the maximum subarray that can be formed with that element as the smallest value. This is typically done using the concept of next smaller and previous smaller elements, which can be efficiently determined using a stack. Here's the breakdown:

1. **Next Smaller Element**: For each element, find the next smaller element's index in the array. This helps in determining the right boundary of the subarray for which the current element is the smallest.

2. **Previous Smaller Element**: Similarly, for each element, find the previous smaller element's index. This sets the left boundary.

3. **Subarray Determination**: For each element in the array, using the indices of the next and previous smaller elements, calculate the potential size of the subarray (`k`). Then check if the element is greater than `threshold / k`. If true, return `k`.

4. **Iterate and Check**: The iteration goes through each element to calculate the potential `k` and checks the condition. The first valid `k` found is returned.

**Complexity**

- **Time complexity**: The time complexity is `O(n)` because each element is pushed and popped from the stack exactly once for finding next and previous smaller elements. The checks and calculations for each element also take constant time.

- **Space complexity**: The space complexity is `O(n)` due to the storage required for the stack and the next and previous smaller elements' mapping.

**Code Comments**

- The `next_smaller` and `prev_smaller` are dictionaries initialized to hold default values for elements that do not have a smaller element on either side (using `defaultdict`).
- A stack is used to keep track of elements' indices while traversing for next and previous smaller elements.
- The condition `num > threshold / k` ensures that all elements in the subarray meet the required threshold condition.

_Explanation source: [original post](https://leetcode.com/problems/subarray-with-elements-greater-than-varying-threshold/solutions/6196151/)_

```python
class Solution2334_SubarrayWithElementsGreaterThanVaryingThreshold:
    def validSubarraySize(self, nums: List[int], threshold: int) -> int:
        n = len(nums)
        next_smaller = [n] * n
        prev_smaller = [-1] * n

        stack = []
        for i in range(n):
            while stack and nums[stack[-1]] > nums[i]:
                next_smaller[stack.pop()] = i
            stack.append(i)

        stack = []
        for i in range(n - 1, -1, -1):
            while stack and nums[stack[-1]] > nums[i]:
                prev_smaller[stack.pop()] = i
            stack.append(i)

        for idx, num in enumerate(nums):
            k = next_smaller[idx] - prev_smaller[idx] - 1
            if num > threshold / k:
                return k

        return -1
```
