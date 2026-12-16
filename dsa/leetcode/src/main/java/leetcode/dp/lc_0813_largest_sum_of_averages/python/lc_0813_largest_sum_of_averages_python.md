[← Back to Dynamic Programming](../../README.md)

# 🧩 #813 — Largest Sum of Averages (Python)

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`. You can partition the array into **at most** `k` non-empty adjacent subarrays. The **score** of a partition is the sum of the averages of each subarray.

Note that the partition must use every integer in `nums`, and that the score is not necessarily an integer.

Return _the maximum**score** you can achieve of all the possible partitions_. Answers within `10^-6` of the actual answer will be accepted.

**Example 1:**
    
    
    **Input:** nums = [9,1,2,3,9], k = 3
    **Output:** 20.00000
    **Explanation:** 
    The best choice is to partition nums into [9], [1, 2, 3], [9]. The answer is 9 + (1 + 2 + 3) / 3 + 9 = 20.
    We could have also partitioned nums into [9, 1], [2], [3, 9], for example.
    That partition would lead to a score of 5 + 2 + 6 = 13, which is worse.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5,6,7], k = 4
    **Output:** 20.50000
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 10^4`
  * `1 <= k <= nums.length`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0813_LargestSumOfAverages_Approach1_test.py`](../../../../../../test/python/dp/lc_0813_largest_sum_of_averages/Solution0813_LargestSumOfAverages_Approach1_test.py) · [`Solution0813_LargestSumOfAverages_Approach2_test.py`](../../../../../../test/python/dp/lc_0813_largest_sum_of_averages/Solution0813_LargestSumOfAverages_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0813_LargestSumOfAverages_Approach1.py`](./Solution0813_LargestSumOfAverages_Approach1.py)

```python
class Solution0813_LargestSumOfAverages_Approach1(object):
    def largestSumOfAverages(self, A, K):
        P = [0]
        for x in A: P.append(P[-1] + x)
        def average(i, j):
            return (P[j] - P[i]) / float(j - i)

        N = len(A)
        dp = [average(i, N) for i in xrange(N)]
        for k in xrange(K-1):
            for i in xrange(N):
                for j in xrange(i+1, N):
                    dp[i] = max(dp[i], average(i, j) + dp[j])

        return dp[0]
```

### 🐍 Python 2: Python3 | Dynamic Programming | Recursive Memoization!!! 🔥🔥🔥 — [`Solution0813_LargestSumOfAverages_Approach2.py`](./Solution0813_LargestSumOfAverages_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this question with recursive memoization + prefix sums.

We create a prefix sum at the very start to reduce calculation in the future when we need the sums.

The two basecases are when `i` reaches the end `n`, we return 0, and when we're left with group, we simply return the sum of the rest of the array.

We initialize negative infinity to store into our memo dictionary, and then we use a pointer `j` to iterative from `i+1` to the `n`. As long as index `j` is a valid index, we calculate the average of taking the sum from `i` to `j`, and take the best between what's stored in `memo` and the current average. We return the best result in the end.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(n^2*k)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(n*k)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/largest-sum-of-averages/solutions/7466597/)_

```python
class Solution0813_LargestSumOfAverages_Approach2:
    def largestSumOfAverages(self, nums: List[int], k: int) -> float:
        n = len(nums)
        prefix = [0] * (n+1)
        for i in range(n):
            prefix[i+1] = nums[i] + prefix[i]

        def dp(i, groups, memo):
            if i == n:
                return 0
            if groups == 1:
                return (prefix[n] - prefix[i]) / (n-i)

            if (i, groups) not in memo:
                memo[(i, groups)] = float('-inf')
                for j in range(i+1, n):
                    if j <= n - (groups-1):
                        curr = (prefix[j] - prefix[i]) / (j - i)
                        memo[(i, groups)] = max(curr + dp(j, groups-1, memo), memo[(i, groups)])

            return memo[(i, groups)]
        return dp(0, k, {})
```
