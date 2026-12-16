[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1800 — Maximum Ascending Subarray Sum (Python)

## 📖 Problem Statement

Given an array of positive integers `nums`, return the **maximum** possible sum of an strictly increasing subarray in __`nums`.

A subarray is defined as a contiguous sequence of numbers in an array.

**Example 1:**
    
    
    **Input:** nums = [10,20,30,5,10,50]
    **Output:** 65
    **Explanation:**[5,10,50] is the ascending subarray with the maximum sum of 65.
    

**Example 2:**
    
    
    **Input:** nums = [10,20,30,40,50]
    **Output:** 150
    **Explanation:**[10,20,30,40,50] is the ascending subarray with the maximum sum of 150.
    

**Example 3:**
    
    
    **Input:** nums = [12,17,15,13,10,11,12]
    **Output:** 33
    **Explanation:**[10,11,12] is the ascending subarray with the maximum sum of 33.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1800_MaximumAscendingSubarraySum_Approach1_test.py`](../../../../../../test/python/arrays/lc_1800_maximum_ascending_subarray_sum/Solution1800_MaximumAscendingSubarraySum_Approach1_test.py) · [`Solution1800_MaximumAscendingSubarraySum_Approach2_test.py`](../../../../../../test/python/arrays/lc_1800_maximum_ascending_subarray_sum/Solution1800_MaximumAscendingSubarraySum_Approach2_test.py) · [`Solution1800_MaximumAscendingSubarraySum_Approach3_test.py`](../../../../../../test/python/arrays/lc_1800_maximum_ascending_subarray_sum/Solution1800_MaximumAscendingSubarraySum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1800_MaximumAscendingSubarraySum_Approach1.py`](./Solution1800_MaximumAscendingSubarraySum_Approach1.py)

```python
class Solution1800_MaximumAscendingSubarraySum_Approach1:
    def maxAscendingSum(self, nums):
        max_sum = 0

        # Outer loop to start from each element in the array
        for start_idx in range(len(nums)):
            current_subarray_sum = nums[start_idx]

            # Inner loop to check the next elements forming an ascending subarray
            end_idx = start_idx + 1
            while end_idx < len(nums) and nums[end_idx] > nums[end_idx - 1]:
                current_subarray_sum += nums[end_idx]
                end_idx += 1

            # Update max_sum if we find a larger ascending subarray sum
            max_sum = max(max_sum, current_subarray_sum)

        return max_sum
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1800_MaximumAscendingSubarraySum_Approach2.py`](./Solution1800_MaximumAscendingSubarraySum_Approach2.py)

```python
class Solution1800_MaximumAscendingSubarraySum_Approach2:
    def maxAscendingSum(self, nums: List[int]) -> int:
        maxSum = 0
        currentSubarraySum = nums[0]

        # Loop through the list starting from the second element
        for currentIdx in range(1, len(nums)):
            if nums[currentIdx] <= nums[currentIdx - 1]:
                # If the current element is not greater than the previous one,
                # update maxSum
                maxSum = max(maxSum, currentSubarraySum)
                # Reset the sum for the next ascending subarray
                currentSubarraySum = 0
            currentSubarraySum += nums[currentIdx]

        # Final check after the loop ends to account for the last ascending
        # subarray
        return max(maxSum, currentSubarraySum)
```

### 🐍 Python 3: 1 pass-> 1 liner||C++ Py3 beats 100% — [`Solution1800_MaximumAscendingSubarraySum_Approach3.py`](./Solution1800_MaximumAscendingSubarraySum_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
4 easy questions in row. Testcases are too small; in fact, it's a variant for *Leetcode 53. Maximum Subarray* which is solved by **Kadane's Algorithm**.
This one can be solved in 1 pass & 1  liner.
C++ & Python solutions. Branchless code is also an issue.
**Approach**

<!-- Describe your approach to solving the problem. -->
Find the sum of the max ascending subarray by using a single loop
1. let `n=|nums|`
2. let `maxsum=0, sum=nums.front()`
3. Proceed the loop from r=1 to r=n-1:

4. `max(maxSum, sum)` is the answer
5. 2nd C++ is "1-liner"
6. Use accumulate with lambda to do the job
7. Python 1 pass solution is made in use of pairwise.
8. 1 of my C++ branchless version is made, since the branchless solutions by @Sergei and by @qulinxao are shown.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
 $$O(n)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
 $$O(1)$$
**Code||C++ beats100%**

**C++ 1-liner accumulate||0ms beats 100%**

**Python solution using pairwise|0ms**

**C++ branchless version||0ms  beats 100%**

The branchless trick is applied also in the solution of [Leetcode 3105. Longest Strictly Increasing or Strictly Decreasing Subarray](https://leetcode.com/problems/longest-strictly-increasing-or-strictly-decreasing-subarray/solutions/6364719/1-pass-less-branch-c-py3-beats-100/)
[Please turn on the English subtitles]

_Explanation source: [original post](https://leetcode.com/problems/maximum-ascending-subarray-sum/solutions/6370205/)_

```python
class Solution1800_MaximumAscendingSubarraySum_Approach3:
    def maxAscendingSum(self, nums: List[int]) -> int:
        maxSum=Sum=nums[0]
        for x, y in pairwise(nums):
            Sum=y if y<=x else Sum+y
            maxSum=max(maxSum, Sum)
        return maxSum
```
