# Problem: Largest Sum of Averages
# Approach: Python3 | Dynamic Programming | Recursive Memoization!!! 🔥🔥🔥
# Source: https://leetcode.com/problems/largest-sum-of-averages/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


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
