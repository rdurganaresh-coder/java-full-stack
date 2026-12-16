# Problem: Find the Maximum Length of Valid Subsequence II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1:
    def maximumLength(self, nums: List[int], k: int) -> int:
        dp = [[0] * k for _ in range(k)]
        res = 0
        for num in nums:
            num %= k
            for prev in range(k):
                dp[prev][num] = dp[num][prev] + 1
                res = max(res, dp[prev][num])
        return res
