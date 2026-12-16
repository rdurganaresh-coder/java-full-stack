[← Back to Stacks & Queues](../../README.md)

# 🧩 #2104 — Sum of Subarray Ranges (Python)

## 📖 Problem Statement

You are given an integer array `nums`. The **range** of a subarray of `nums` is the difference between the largest and smallest element in the subarray.

Return _the**sum of all** subarray ranges of _`nums` _._

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 4
    **Explanation:** The 6 subarrays of nums are the following:
    [1], range = largest - smallest = 1 - 1 = 0 
    [2], range = 2 - 2 = 0
    [3], range = 3 - 3 = 0
    [1,2], range = 2 - 1 = 1
    [2,3], range = 3 - 2 = 1
    [1,2,3], range = 3 - 1 = 2
    So the sum of all ranges is 0 + 0 + 0 + 1 + 1 + 2 = 4.

**Example 2:**
    
    
    **Input:** nums = [1,3,3]
    **Output:** 4
    **Explanation:** The 6 subarrays of nums are the following:
    [1], range = largest - smallest = 1 - 1 = 0
    [3], range = 3 - 3 = 0
    [3], range = 3 - 3 = 0
    [1,3], range = 3 - 1 = 2
    [3,3], range = 3 - 3 = 0
    [1,3,3], range = 3 - 1 = 2
    So the sum of all ranges is 0 + 0 + 0 + 2 + 0 + 2 = 4.
    

**Example 3:**
    
    
    **Input:** nums = [4,-2,-3,4,1]
    **Output:** 59
    **Explanation:** The sum of all subarray ranges of nums is 59.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `-10^9 <= nums[i] <= 10^9`



**Follow-up:** Could you find a solution with `O(n)` time complexity?

---

## 🐍 Python Solutions

**Python tests:** [`Solution2104_SumOfSubarrayRanges_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_2104_sum_of_subarray_ranges/Solution2104_SumOfSubarrayRanges_Approach1_test.py) · [`Solution2104_SumOfSubarrayRanges_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_2104_sum_of_subarray_ranges/Solution2104_SumOfSubarrayRanges_Approach2_test.py) · [`Solution2104_SumOfSubarrayRanges_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_2104_sum_of_subarray_ranges/Solution2104_SumOfSubarrayRanges_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2104_SumOfSubarrayRanges_Approach1.py`](./Solution2104_SumOfSubarrayRanges_Approach1.py)

```python
class Solution2104_SumOfSubarrayRanges_Approach1:
    def subArrayRanges(self, nums: List[int]) -> int:
        n = len(nums)
        answer = 0

        for left in range(n):
            min_val, max_val = math.inf, -math.inf
            for right in range(left, n):
                max_val = max(max_val, nums[right])
                min_val = min(min_val, nums[right])
                answer += max_val - min_val

        return answer
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2104_SumOfSubarrayRanges_Approach2.py`](./Solution2104_SumOfSubarrayRanges_Approach2.py)

```python
class Solution2104_SumOfSubarrayRanges_Approach2:
    def subArrayRanges(self, nums: List[int]) -> int:
        n, answer = len(nums), 0 
        stack = []

        # Find the sum of all the minimum.
        for right in range(n + 1):
            while stack and (right == n or nums[stack[-1]] >= nums[right]):
                mid = stack.pop()
                left = -1 if not stack else stack[-1]
                answer -= nums[mid] * (mid - left) * (right - mid)
            stack.append(right)

        # Find the sum of all the maximum.
        stack.clear()
        for right in range(n + 1):
            while stack and (right == n or nums[stack[-1]] <= nums[right]):
                mid = stack.pop()
                left = -1 if not stack else stack[-1]
                answer += nums[mid] * (mid - left) * (right - mid)
            stack.append(right)

        return answer
```

### 🐍 Python 3: ✅ Two Simple Lines of Code — [`Solution2104_SumOfSubarrayRanges_Approach3.py`](./Solution2104_SumOfSubarrayRanges_Approach3.py)

```python
class Solution2104_SumOfSubarrayRanges_Approach3:
    def subArrayRanges(self, a: List[int]) -> int:
        return sum(q for i in range(len(a)) 
            for q in map(sub,accumulate(a[i:],max),accumulate(a[i:],min)))
```
