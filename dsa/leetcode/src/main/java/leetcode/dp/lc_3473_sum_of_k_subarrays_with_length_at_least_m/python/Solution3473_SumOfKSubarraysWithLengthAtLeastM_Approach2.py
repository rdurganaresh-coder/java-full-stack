# Problem: Sum of K Subarrays With Length at Least M
# Approach: Dynamic Programming - Easy to Understand - Detailed Explanation - Python/Java/C++
# Source: https://leetcode.com/problems/sum-of-k-subarrays-with-length-at-least-m/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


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
