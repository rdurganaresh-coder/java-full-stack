[← Back to Dynamic Programming](../../README.md)

# 🧩 #1425 — Constrained Subsequence Sum (Python)

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return the maximum sum of a **non-empty** subsequence of that array such that for every two **consecutive** integers in the subsequence, `nums[i]` and `nums[j]`, where `i < j`, the condition `j - i <= k` is satisfied.

A _subsequence_ of an array is obtained by deleting some number of elements (can be zero) from the array, leaving the remaining elements in their original order.

**Example 1:**
    
    
    **Input:** nums = [10,2,-10,5,20], k = 2
    **Output:** 37
    **Explanation:** The subsequence is [10, 2, 5, 20].
    

**Example 2:**
    
    
    **Input:** nums = [-1,-2,-3], k = 1
    **Output:** -1
    **Explanation:** The subsequence must be non-empty, so we choose the largest number.
    

**Example 3:**
    
    
    **Input:** nums = [10,-2,-10,-5,20], k = 2
    **Output:** 23
    **Explanation:** The subsequence is [10, -2, -5, 20].
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1425_ConstrainedSubsequenceSum_Approach1_test.py`](../../../../../../test/python/dp/lc_1425_constrained_subsequence_sum/Solution1425_ConstrainedSubsequenceSum_Approach1_test.py) · [`Solution1425_ConstrainedSubsequenceSum_Approach2_test.py`](../../../../../../test/python/dp/lc_1425_constrained_subsequence_sum/Solution1425_ConstrainedSubsequenceSum_Approach2_test.py) · [`Solution1425_ConstrainedSubsequenceSum_Approach3_test.py`](../../../../../../test/python/dp/lc_1425_constrained_subsequence_sum/Solution1425_ConstrainedSubsequenceSum_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1425_ConstrainedSubsequenceSum_Approach1.py`](./Solution1425_ConstrainedSubsequenceSum_Approach1.py)

```python
import heapq

class Solution1425_ConstrainedSubsequenceSum_Approach1:
    def constrainedSubsetSum(self, nums: List[int], k: int) -> int:
        heap = [(-nums[0], 0)]
        ans = nums[0]

        for i in range(1, len(nums)):
            while i - heap[0][1] > k:
                heapq.heappop(heap)

            curr = max(0, -heap[0][0]) + nums[i]
            ans = max(ans, curr)
            heapq.heappush(heap, (-curr, i))

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1425_ConstrainedSubsequenceSum_Approach2.py`](./Solution1425_ConstrainedSubsequenceSum_Approach2.py)

```python
from sortedcontainers import SortedList

class Solution1425_ConstrainedSubsequenceSum_Approach2:
    def constrainedSubsetSum(self, nums: List[int], k: int) -> int:
        window = SortedList([0])
        dp = [0] * len(nums)

        for i in range(len(nums)):
            dp[i] = nums[i] + window[-1]
            window.add(dp[i])
            if i >= k:
                window.remove(dp[i - k])

        return max(dp)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1425_ConstrainedSubsequenceSum_Approach3.py`](./Solution1425_ConstrainedSubsequenceSum_Approach3.py)

```python
class Solution1425_ConstrainedSubsequenceSum_Approach3:
    def constrainedSubsetSum(self, nums: List[int], k: int) -> int:
        queue = deque()
        dp = [0] * len(nums)

        for i in range(len(nums)):
            if queue and i - queue[0] > k:
                queue.popleft()

            dp[i] = (dp[queue[0]] if queue else 0) + nums[i]
            while queue and dp[queue[-1]] < dp[i]:
                queue.pop()

            if dp[i] > 0:
                queue.append(i)

        return max(dp)
```
