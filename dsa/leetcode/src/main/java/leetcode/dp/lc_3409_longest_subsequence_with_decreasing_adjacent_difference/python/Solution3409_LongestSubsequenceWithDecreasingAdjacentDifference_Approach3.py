# Problem: Longest Subsequence With Decreasing Adjacent Difference
# Approach: DP store longest sequence with difference atmost diff
# Source: https://leetcode.com/problems/longest-subsequence-with-decreasing-adjacent-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach3:
    def longestSubsequence(self, nums: List[int]) -> int:
        M = max(nums) - min(nums)
        n = len(nums)
        dp = [[0] * (M + 1) for _ in range(2 * M + max(nums) + 2)]
        res = 1
        for i in range(n - 1, -1, -1):
            curr = [0] * (M + 1)
            l = 1
            for diff in range(0, M + 1):
                l = max(l, 1 + dp[nums[i] - diff][diff], 1 + dp[nums[i] + diff][diff])
                curr[diff] = l
                res = max(res, l)
            for diff in range(0, M + 1):
                dp[nums[i]][diff] = max(dp[nums[i]][diff], curr[diff])
        return res
