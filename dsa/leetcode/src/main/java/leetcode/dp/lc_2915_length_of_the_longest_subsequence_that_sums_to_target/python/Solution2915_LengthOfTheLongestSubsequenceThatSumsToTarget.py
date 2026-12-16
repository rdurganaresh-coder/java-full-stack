# Problem: Length of the Longest Subsequence That Sums to Target
# Approach: Python 3 || iterative dp || T/S: 98% / 51%
# Source: https://leetcode.com/problems/length-of-the-longest-subsequence-that-sums-to-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2915_LengthOfTheLongestSubsequenceThatSumsToTarget:
    def lengthOfLongestSubsequence(self, nums: List[int], target: int) -> int:

        dp = [-1] * (target + 1)
        dp[0] = 0

        for num in nums:
            for i in range(target, num - 1, - 1):
                nxt = dp[i - num] 
                if nxt >= 0 and nxt >= dp[i]: 
                    dp[i] = nxt + 1

        return dp[~0]
