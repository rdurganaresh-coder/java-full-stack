[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2733 — Neither Minimum nor Maximum (Python)

## 📖 Problem Statement

Given an integer array `nums` containing **distinct** **positive** integers, find and return **any** number from the array that is neither the **minimum** nor the **maximum** value in the array, or **`-1`** if there is no such number.

Return _the selected integer._

**Example 1:**
    
    
    **Input:** nums = [3,2,1,4]
    **Output:** 2
    **Explanation:** In this example, the minimum value is 1 and the maximum value is 4. Therefore, either 2 or 3 can be valid answers.
    

**Example 2:**
    
    
    **Input:** nums = [1,2]
    **Output:** -1
    **Explanation:** Since there is no number in nums that is neither the maximum nor the minimum, we cannot select a number that satisfies the given condition. Therefore, there is no answer.
    

**Example 3:**
    
    
    **Input:** nums = [2,1,3]
    **Output:** 2
    **Explanation:** Since 2 is neither the maximum nor the minimum value in nums, it is the only valid answer. 
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`
  * All values in `nums` are distinct

---

## 🐍 Python Solutions

**Python tests:** [`Solution2733_NeitherMinimumNorMaximum_test.py`](../../../../../../test/python/arrays/lc_2733_neither_minimum_nor_maximum/Solution2733_NeitherMinimumNorMaximum_test.py)

### 🐍 Python 1: 😼 O(n) 4 Approaches; Beginner Friendly; Beats 💯% — [`Solution2733_NeitherMinimumNorMaximum.py`](./Solution2733_NeitherMinimumNorMaximum.py)

#### 📝 Explanation

**Brute Force**

For each number, scan the whole array twice to check if it is the min or the max. Return the first number that is neither.

- **Time Complexity:** O(n^2)
- **Space Complexity:** O(1)

**Idea 1**

Comparing every number against every other number is wasteful. We only need to know two values: the global minimum and the global maximum. Once we have those, any number equal to neither is a valid answer.

**Sorting**

Sort the array. Since all values are distinct, after sorting `nums[0]` is guaranteed to be the min and `nums[nums.length - 1]` the max. Anything strictly between those positions works, so we can just return `nums[1]`.

- **Time Complexity:** O(n log n)
- **Space Complexity:** O(log n) to O(n), depending on the sort implementation

**Idea 2**

We never actually need the array in sorted order, we only need to identify two specific values: the min and the max. Sorting does far more work than that. A single linear pass can find both directly.

**Two-Pass Linear Scan**

One pass finds `min` and `max`. A second pass returns the first element equal to neither.

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

**Idea 3**

We already know `min` and `max` after the first pass, so why scan the entire array again to find the answer? Since all values are distinct, at most one of `nums[0]`, `nums[1]`, `nums[2]` can equal `min`, and at most one can equal `max`. That leaves at least one of these three guaranteed to be neither, so the second loop only needs to check three elements instead of the whole array.

**One-Pass with Constant Check**

- **Time Complexity:** O(n)
- **Space Complexity:** O(1)

**IF YOU'VE READ SO FAR PLEASE UPVOTE**

_Please I need a job_

_Explanation source: [original post](https://leetcode.com/problems/neither-minimum-nor-maximum/solutions/8449560/)_

```python
class Solution2733_NeitherMinimumNorMaximum:
    def findNonMinOrMax(self, nums):
        # Intuition: check each num against every other num
        if len(nums) <= 2:
            return -1
        for i in range(len(nums)):
            isMin = True
            isMax = True
            for j in range(len(nums)):
                if nums[j] < nums[i]:
                    isMin = False
                if nums[j] > nums[i]:
                    isMax = False
            if not isMin and not isMax:
                return nums[i]
        return -1
```
