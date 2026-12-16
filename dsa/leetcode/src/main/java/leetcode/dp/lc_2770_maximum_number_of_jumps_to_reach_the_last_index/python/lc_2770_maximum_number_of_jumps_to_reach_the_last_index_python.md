[← Back to Dynamic Programming](../../README.md)

# 🧩 #2770 — Maximum Number of Jumps to Reach the Last Index (Python)

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of `n` integers and an integer `target`.

You are initially positioned at index `0`. In one step, you can jump from index `i` to any index `j` such that:

  * `0 <= i < j < n`
  * `-target <= nums[j] - nums[i] <= target`



Return _the**maximum number of jumps** you can make to reach index_ `n - 1`.

If there is no way to reach index `n - 1`, return `-1`.

**Example 1:**
    
    
    **Input:** nums = [1,3,6,4,1,2], target = 2
    **Output:** 3
    **Explanation:** To go from index 0 to index n - 1 with the maximum number of jumps, you can perform the following jumping sequence:
    - Jump from index 0 to index 1. 
    - Jump from index 1 to index 3.
    - Jump from index 3 to index 5.
    It can be proven that there is no other jumping sequence that goes from 0 to n - 1 with more than 3 jumps. Hence, the answer is 3. 

**Example 2:**
    
    
    **Input:** nums = [1,3,6,4,1,2], target = 3
    **Output:** 5
    **Explanation:** To go from index 0 to index n - 1 with the maximum number of jumps, you can perform the following jumping sequence:
    - Jump from index 0 to index 1.
    - Jump from index 1 to index 2.
    - Jump from index 2 to index 3.
    - Jump from index 3 to index 4.
    - Jump from index 4 to index 5.
    It can be proven that there is no other jumping sequence that goes from 0 to n - 1 with more than 5 jumps. Hence, the answer is 5. 

**Example 3:**
    
    
    **Input:** nums = [1,3,6,4,1,2], target = 0
    **Output:** -1
    **Explanation:** It can be proven that there is no jumping sequence that goes from 0 to n - 1. Hence, the answer is -1. 
    

**Constraints:**

  * `2 <= nums.length == n <= 1000`
  * `-10^9 <= nums[i] <= 10^9`
  * `0 <= target <= 2 * 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1_test.py`](../../../../../../test/python/dp/lc_2770_maximum_number_of_jumps_to_reach_the_last_index/Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1_test.py) · [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2_test.py`](../../../../../../test/python/dp/lc_2770_maximum_number_of_jumps_to_reach_the_last_index/Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2_test.py) · [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3_test.py`](../../../../../../test/python/dp/lc_2770_maximum_number_of_jumps_to_reach_the_last_index/Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1.py`](./Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1.py)

```python
class Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1:
    def maximumJumps(self, nums: List[int], target: int) -> int:
        @cache
        def dfs(i: int):
            if i == len(nums) - 1:
                return 0

            res = -inf
            for j in range(i + 1, len(nums)):
                if abs(nums[i] - nums[j]) <= target:
                    res = max(res, dfs(j) + 1)
            return res

        ans = dfs(0)
        return -1 if ans < 0 else ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2.py`](./Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2.py)

```python
from typing import List


class Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2:
    def maximumJumps(self, nums: List[int], target: int) -> int:
        n = len(nums)
        dp = [float("-inf")] * n
        dp[0] = 0

        for i in range(1, n):
            for j in range(i):
                if abs(nums[j] - nums[i]) <= target:
                    dp[i] = max(dp[i], dp[j] + 1)

        return -1 if dp[n - 1] < 0 else dp[n - 1]
```

### 🐍 Python 3: Dp | Segment tree + coordinate compression | Video solution available — [`Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3.py`](./Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3.py)

#### 📝 Explanation

**Intuition**

**Segment tree detailed video**

steps:
1. dp[i]=maximum jumps needed to reach index i
2. base case is dp[0] = 0 as we are starting at index 0
3. transition: either forward transition or backward transition
- forward transition: we are currently at index i and then jump to all possible indices j and update their values as dp[i]+1
- backward transition: we are currently at index j and then we find previous index i (i<j) which gives us best answer that is max(dp[i])
4. so we can take any of the transition
5. in the end return value of dp[n-1]

**What if n>1000 then we have to optimize this solution from n^2 to nlogn, so we use segment tree for that.**

Steps:
1. jump condition is −target≤nums[j]−nums[i]≤target, can be rewritten as: nums[j]−target≤nums[i]≤nums[j]+target
So for every index j, we need the maximum dp[i] among all previous indices whose values lie in a range.
so this has become range query.
2. as the values in the array is from -10^9 to 10^9, so it is not possible to make such a big segment tree, so we use coordinate compression.
3. in coordinate compression, we map the values to the compressed indices and then use those.
4. in segment tree at compressed index of value x, we store maximum dp achieved using value x
5. processing each index j,
- we find the range [nums[j]−target, nums[j]+target]
- Convert this value range into compressed index range.
- Query segment tree for maximum DP in that range.
- If valid answer exists: dp[j]=best+1
- Update segment tree using current value.

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-jumps-to-reach-the-last-index/solutions/8181644/)_

```python
class Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3:
    def maximumJumps(self, nums: List[int], target: int) -> int:
        n = len(nums)

        dp = [-1] * n

        # base case
        dp[0] = 0

        for i in range(n):

            # unreachable index
            if dp[i] == -1:
                continue

            for j in range(i + 1, n):

                diff = nums[j] - nums[i]

                if -target <= diff <= target:

                    dp[j] = max(dp[j], dp[i] + 1)

        return dp[-1]
```
