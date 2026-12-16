[← Back to Dynamic Programming](../../README.md)

# 🧩 #3473 — Sum of K Subarrays With Length at Least M (Python)

## 📖 Problem Statement

You are given an integer array `nums` and two integers, `k` and `m`.

Return the **maximum** sum of `k` non-overlapping subarrays of `nums`, where each subarray has a length of **at least** `m`.

**Example 1:**

**Input:** nums = [1,2,-1,3,3,4], k = 2, m = 2

**Output:** 13

**Explanation:**

The optimal choice is:

  * Subarray `nums[3..5]` with sum `3 + 3 + 4 = 10` (length is `3 >= m`).
  * Subarray `nums[0..1]` with sum `1 + 2 = 3` (length is `2 >= m`).



The total sum is `10 + 3 = 13`.

**Example 2:**

**Input:** nums = [-10,3,-1,-2], k = 4, m = 1

**Output:** -10

**Explanation:**

The optimal choice is choosing each element as a subarray. The output is `(-10) + 3 + (-1) + (-2) = -10`.

**Constraints:**

  * `1 <= nums.length <= 2000`
  * `-10^4 <= nums[i] <= 10^4`
  * `1 <= k <= floor(nums.length / m)`
  * `1 <= m <= 3`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1_test.py`](../../../../../../test/python/dp/lc_3473_sum_of_k_subarrays_with_length_at_least_m/Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1_test.py) · [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2_test.py`](../../../../../../test/python/dp/lc_3473_sum_of_k_subarrays_with_length_at_least_m/Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2_test.py) · [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3_test.py`](../../../../../../test/python/dp/lc_3473_sum_of_k_subarrays_with_length_at_least_m/Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3_test.py)

### 🐍 Python 1: 2D DP, form each subarray. — [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1.py`](./Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1.py)

#### 📝 Explanation

**Intuition**

The naive approach is to do DP the following way:

However, this is going to be `O(n^2 * k)`.

To make it `O(nk)`, notice `sum(nums[i..j]) = psum[j]-psum[i-1]`, where `psum[i]` is the prefix sum of `nums[0..i]`. So the option2 can be rewritten as:
`max_{j>=i+m-1} (psum[j]-psum[i-1]+dp[j+1][k-1]) = `
`[max_{j>=i+m-1} (psum[j]+dp[j+1][k-1])] - psum[i-1]`.
Notice we take `psum[i-1]` out of the max search, so the search space inside `max()` is only dependent on `j`.

Given `dp[i][k-1]` for all `i in [0..n-1]`, we can precompute `[max_{j>=i} (psum[j]+dp[j+1][k-1])]` for all `i`:
`sub_best[i] = max(sub_best[i+1], psum[i] + dp[i+1][k-1]) for i in range(n-1, -1, -1)`
So the option 2 becomes:

which achieves O(1) transition.

**Complexity**

`O(nk)`

_Explanation source: [original post](https://leetcode.com/problems/sum-of-k-subarrays-with-length-at-least-m/solutions/6485243/)_

```python
inf = float('inf')
class Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach1:
    def maxSum(self, nums: List[int], K: int, m: int) -> int:
        n = len(nums)
        psum = [0] * n
        for i in range(n):
            if i == 0:
                psum[i] = nums[i]
            else:
                psum[i] = psum[i-1] + nums[i]

        dp = [[-inf] * (K+1) for _ in range(n+1)]
        sub_best = [-inf] * (n+1)
        for i in range(n+1):
            dp[i][0] = 0
        for i in range(n-1, -1, -1):
            sub_best[i] = max(sub_best[i+1], psum[i])


        for k in range(1, K+1):
            for i in range(n-1, -1, -1):
                if i+m-1 < n:
                    dp[i][k] = max(dp[i+1][k], sub_best[i+m-1] - (psum[i-1] if i > 0 else 0))
            sub_best = [-inf] * (n+1)
            for i in range(n-1, -1, -1):
                sub_best[i] = max(sub_best[i+1], psum[i] + dp[i+1][k])
        return max(dp[i][K] for i in range(n))
```

### 🐍 Python 2: Dynamic Programming - Easy to Understand - Detailed Explanation - Python/Java/C++ — [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2.py`](./Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2.py)

#### 📝 Explanation

**Approach**

**1. Define the DP function**

`dp[i][j]` : The maximum sum that can be obtained by selecting `j` subarrays from the first `i` elements of the array

**2. Prefix sum array**

Compute the `pre` array, where `pre[i]` is the sum of `nums[0...i-1]` This allows calculating the sum of any subarray in O(1) time

**3. Transition formula**

`dp[i][j] = max(dp[i-1][j], pre[i] + max(dp[x][j-1] - pre[x]))`,
where:
* `x` belongs to `[0, i-m]`
* `dp[i-1][j]` : Case where no subarray is selected ending at `i-1`
* `pre[i] + max(dp[x][j-1] - pre[x])` : Case where a subarray is selected ending at `i-1`, with a length of at least `m`
We need to find x such that `dp[x][j-1] - pre[x]` is maximized

**4. Initialization**

`dp[i][0] = 0` for all `i` (selecting 0 subarrays has a sum of 0)

_Explanation source: [original post](https://leetcode.com/problems/sum-of-k-subarrays-with-length-at-least-m/solutions/6484595/)_

```python
class Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2:
    def maxSum(self, nums: List[int], k: int, m: int) -> int:
        n = len(nums)

        pre = [0] * (n + 1)
        for i in range(n):
            pre[i + 1] = pre[i] + nums[i]

        dp = [[float(-inf)] * (k + 1) for _ in range(n + 1)]
        for i in range(n + 1):
            dp[i][0] = 0

        for j in range(1, k + 1):
            max_prev = float(-inf)
            for i in range(1, n + 1):
                if i >= m:
                    max_prev = max(max_prev, dp[i - m][j - 1] - pre[i - m])
                    dp[i][j] = max(dp[i - 1][j], pre[i] + max_prev)
                else:
                    dp[i][j] = dp[i - 1][j]

        return dp[n][k]
```

### 🐍 Python 3: O( n * k ) | Python |topdown recursive DP. — [`Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3.py`](./Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3.py)

#### 📝 Explanation

**Approach**

dp(i,k,can_extend) is max sum of k valid subarrays in nums[i:].

**Complexity**

- Time complexity:
- O(n * k * 2) ~ O(n * k)

- Space complexity:
- O(n * k * 2) ~ O(n * k)

_Explanation source: [original post](https://leetcode.com/problems/sum-of-k-subarrays-with-length-at-least-m/solutions/6484296/)_

```python
class Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3:
    def maxSum(self, nums: List[int], k: int, m: int) -> int:
        n = len(nums)
        pref=list(accumulate(nums,initial=0))
        @cache
        def dp(i,k,can_extend):
            if n-i<k*m:
                return -inf
            if i == n:
                return 0 if k == 0 else -inf

            ans = dp(i+1,k,False)
            if can_extend:
                ans=max(ans,dp(i+1,k,True)+nums[i])
            if k > 0 and i+m<=n:
                ans = max(ans, dp(i+m,k-1,True)+pref[i+m]-pref[i])
            return ans   

        ans = dp(0,k,False)
        dp.cache_clear()
        return ans
```
