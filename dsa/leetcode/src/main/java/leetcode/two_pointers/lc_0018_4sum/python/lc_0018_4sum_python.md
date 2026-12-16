[← Back to Sliding Window & Two Pointers](../../README.md)

# 🧩 #18 — 4Sum (Python)

## 📖 Problem Statement

Given an array `nums` of `n` integers, return _an array of all the**unique** quadruplets_ `[nums[a], nums[b], nums[c], nums[d]]` such that:

  * `0 <= a, b, c, d < n`
  * `a`, `b`, `c`, and `d` are **distinct**.
  * `nums[a] + nums[b] + nums[c] + nums[d] == target`



You may return the answer in **any order**.

**Example 1:**
    
    
    **Input:** nums = [1,0,-1,0,-2,2], target = 0
    **Output:** [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,2], target = 8
    **Output:** [[2,2,2,2]]
    

**Constraints:**

  * `1 <= nums.length <= 200`
  * `-10^9 <= nums[i] <= 10^9`
  * `-10^9 <= target <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0018_Problem4sum_Approach1_test.py`](../../../../../../test/python/two_pointers/lc_0018_4sum/Solution0018_Problem4sum_Approach1_test.py) · [`Solution0018_Problem4sum_Approach2_test.py`](../../../../../../test/python/two_pointers/lc_0018_4sum/Solution0018_Problem4sum_Approach2_test.py) · [`Solution0018_Problem4sum_Approach3_test.py`](../../../../../../test/python/two_pointers/lc_0018_4sum/Solution0018_Problem4sum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0018_Problem4sum_Approach1.py`](./Solution0018_Problem4sum_Approach1.py)

```python
class Solution0018_Problem4sum_Approach1:
    def fourSum(self, nums: List[int], target: int) -> List[List[int]]:

        def kSum(nums: List[int], target: int, k: int) -> List[List[int]]:
            res = []

            # If we have run out of numbers to add, return res.
            if not nums:
                return res

            # There are k remaining values to add to the sum. The
            # average of these values is at least target // k.
            average_value = target // k

            # We cannot obtain a sum of target if the smallest value
            # in nums is greater than target // k or if the largest
            # value in nums is smaller than target // k.
            if average_value < nums[0] or nums[-1] < average_value:
                return res

            if k == 2:
                return twoSum(nums, target)

            for i in range(len(nums)):
                if i == 0 or nums[i - 1] != nums[i]:
                    for subset in kSum(nums[i + 1 :], target - nums[i], k - 1):
                        res.append([nums[i]] + subset)

            return res

        def twoSum(nums: List[int], target: int) -> List[List[int]]:
            res = []
            lo, hi = 0, len(nums) - 1

            while lo < hi:
                curr_sum = nums[lo] + nums[hi]
                if curr_sum < target or (lo > 0 and nums[lo] == nums[lo - 1]):
                    lo += 1
                elif curr_sum > target or (
                    hi < len(nums) - 1 and nums[hi] == nums[hi + 1]
                ):
                    hi -= 1
                else:
                    res.append([nums[lo], nums[hi]])
                    lo += 1
                    hi -= 1

            return res

        nums.sort()
        return kSum(nums, target, 4)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0018_Problem4sum_Approach2.py`](./Solution0018_Problem4sum_Approach2.py)

```python
class Solution0018_Problem4sum_Approach2:
    def fourSum(self, nums: List[int], target: int) -> List[List[int]]:

        def kSum(nums: List[int], target: int, k: int) -> List[List[int]]:
            res = []

            # If we have run out of numbers to add, return res.
            if not nums:
                return res

            # There are k remaining values to add to the sum. The
            # average of these values is at least target // k.
            average_value = target // k

            # We cannot obtain a sum of target if the smallest value
            # in nums is greater than target // k or if the largest
            # value in nums is smaller than target // k.
            if average_value < nums[0] or nums[-1] < average_value:
                return res

            if k == 2:
                return twoSum(nums, target)

            for i in range(len(nums)):
                if i == 0 or nums[i - 1] != nums[i]:
                    for subset in kSum(nums[i + 1 :], target - nums[i], k - 1):
                        res.append([nums[i]] + subset)

            return res

        def twoSum(nums: List[int], target: int) -> List[List[int]]:
            res = []
            s = set()

            for i in range(len(nums)):
                if len(res) == 0 or res[-1][1] != nums[i]:
                    if target - nums[i] in s:
                        res.append([target - nums[i], nums[i]])
                s.add(nums[i])

            return res

        nums.sort()
        return kSum(nums, target, 4)
```

### 🐍 Python 3: NeetCode Python — [`Solution0018_Problem4sum_Approach3.py`](./Solution0018_Problem4sum_Approach3.py)

```python
class Solution0018_Problem4sum_Approach3:
    def fourSum(self, nums, target):
        def findNsum(l, r, target, N, result, results):
            if r-l+1 < N or N < 2 or target < nums[l]*N or target > nums[r]*N:  
                return
            if N == 2: 
                while l < r:
                    s = nums[l] + nums[r]
                    if s == target:
                        results.append(result + [nums[l], nums[r]])
                        l += 1
                        while l < r and nums[l] == nums[l-1]:
                            l += 1
                    elif s < target:
                        l += 1
                    else:
                        r -= 1
            else:
                for i in range(l, r+1):
                    if i == l or (i > l and nums[i-1] != nums[i]):
                        findNsum(i+1, r, target-nums[i], N-1, result+[nums[i]], results)

        nums.sort()
        results = []
        findNsum(0, len(nums)-1, target, 4, [], results)
        return results
```
