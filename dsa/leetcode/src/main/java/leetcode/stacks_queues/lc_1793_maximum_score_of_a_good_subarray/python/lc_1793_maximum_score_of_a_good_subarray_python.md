[← Back to Stacks & Queues](../../README.md)

# 🧩 #1793 — Maximum Score of a Good Subarray (Python)

## 📖 Problem Statement

You are given an array of integers `nums` **(0-indexed)** and an integer `k`.

The **score** of a subarray `(i, j)` is defined as `min(nums[i], nums[i+1], ..., nums[j]) * (j - i + 1)`. A **good** subarray is a subarray where `i <= k <= j`.

Return _the maximum possible**score** of a **good** subarray._

**Example 1:**
    
    
    **Input:** nums = [1,4,3,7,4,5], k = 3
    **Output:** 15
    **Explanation:** The optimal subarray is (1, 5) with a score of min(4,3,7,4,5) * (5-1+1) = 3 * 5 = 15. 
    

**Example 2:**
    
    
    **Input:** nums = [5,5,4,5,4,1,1,1], k = 0
    **Output:** 20
    **Explanation:** The optimal subarray is (0, 4) with a score of min(5,5,4,5,4) * (4-0+1) = 4 * 5 = 20.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 2 * 10^4`
  * `0 <= k < nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1793_MaximumScoreOfAGoodSubarray_Approach1_test.py`](../../../../../../test/python/stacks_queues/lc_1793_maximum_score_of_a_good_subarray/Solution1793_MaximumScoreOfAGoodSubarray_Approach1_test.py) · [`Solution1793_MaximumScoreOfAGoodSubarray_Approach2_test.py`](../../../../../../test/python/stacks_queues/lc_1793_maximum_score_of_a_good_subarray/Solution1793_MaximumScoreOfAGoodSubarray_Approach2_test.py) · [`Solution1793_MaximumScoreOfAGoodSubarray_Approach3_test.py`](../../../../../../test/python/stacks_queues/lc_1793_maximum_score_of_a_good_subarray/Solution1793_MaximumScoreOfAGoodSubarray_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1793_MaximumScoreOfAGoodSubarray_Approach1.py`](./Solution1793_MaximumScoreOfAGoodSubarray_Approach1.py)

```python
class Solution1793_MaximumScoreOfAGoodSubarray_Approach1:
    def maximumScore(self, nums: List[int], k: int) -> int:
        def solve(nums, k):
            n = len(nums)
            left = [0] * k
            curr_min = inf
            for i in range(k - 1, -1, -1):
                curr_min = min(curr_min, nums[i])
                left[i] = curr_min

            right = []
            curr_min = inf
            for i in range(k, n):
                curr_min = min(curr_min, nums[i])
                right.append(curr_min)

            ans = 0
            for j in range(len(right)):
                curr_min = right[j]
                i = bisect_left(left, curr_min)
                size = (k + j) - i + 1
                ans = max(ans, curr_min * size)

            return ans

        return max(solve(nums, k), solve(nums[::-1], len(nums) - k - 1))
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1793_MaximumScoreOfAGoodSubarray_Approach2.py`](./Solution1793_MaximumScoreOfAGoodSubarray_Approach2.py)

```python
class Solution1793_MaximumScoreOfAGoodSubarray_Approach2:
    def maximumScore(self, nums: List[int], k: int) -> int:
        n = len(nums)
        left = [-1] * n
        stack = []

        for i in range(n - 1, -1, -1):
            while stack and nums[stack[-1]] > nums[i]:
                left[stack.pop()] = i

            stack.append(i)

        right = [n] * n
        stack = []
        for i in range(n):
            while stack and nums[stack[-1]] > nums[i]:
                right[stack.pop()] = i

            stack.append(i)

        ans = 0
        for i in range(n):
            if left[i] < k and right[i] > k:
                ans = max(ans, nums[i] * (right[i] - left[i] - 1))

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1793_MaximumScoreOfAGoodSubarray_Approach3.py`](./Solution1793_MaximumScoreOfAGoodSubarray_Approach3.py)

```python
class Solution1793_MaximumScoreOfAGoodSubarray_Approach3:
    def maximumScore(self, nums: List[int], k: int) -> int:
        n = len(nums)
        left = k
        right = k
        ans = nums[k]
        curr_min = nums[k]

        while left > 0 or right < n - 1:
            if (nums[left - 1] if left else 0) < (nums[right + 1] if right < n - 1 else 0):
                right += 1
                curr_min = min(curr_min, nums[right])
            else:
                left -= 1
                curr_min = min(curr_min, nums[left])

            ans = max(ans, curr_min * (right - left + 1))

        return ans
```
