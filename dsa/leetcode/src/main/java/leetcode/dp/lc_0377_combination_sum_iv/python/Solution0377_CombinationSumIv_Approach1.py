# Problem: Combination Sum IV
# Approach: [Beats 100% 🔥] | Super Easy Solution 🚀| Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/combination-sum-iv/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0377_CombinationSumIv_Approach1:
    def combinationSum4(self, nums, target):
        memo = {}
        def dfs(remain):
            if remain == 0:
                return 1
            if remain in memo:
                return memo[remain]
            count = 0
            for num in nums:
                if num <= remain:
                    count += dfs(remain - num)
            memo[remain] = count
            return count
        return dfs(target)
