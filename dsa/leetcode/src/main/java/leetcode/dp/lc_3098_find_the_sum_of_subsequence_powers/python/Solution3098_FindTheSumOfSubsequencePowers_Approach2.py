# Problem: Find the Sum of Subsequence Powers
# Approach: Bottom-up DP
# Source: https://leetcode.com/problems/find-the-sum-of-subsequence-powers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3098_FindTheSumOfSubsequencePowers_Approach2:
    def sumOfPowers(self, nums: List[int], k: int) -> int:
        nums.sort()
        prevDP = [{ float('inf') : 1 } for _ in range(len(nums))]
        for c in range(2, k+1): # base case is subset size 1 above
            dp = [defaultdict(int) for _ in range(len(nums))]
            for i in range(c-1, len(nums) - (k-c)): # valid c'th values in subset
                for j in range(c-2, i): # valid (c-1)th values in subset
                    for mindiff, count in prevDP[j].items():
                        diff = min(mindiff, nums[i]-nums[j])
                        dp[i][diff] += count
                        dp[i][diff] %= (1e9 + 7)
            prevDP = dp
        return int(sum([(k*v)%(1e9+7) for d in prevDP for k,v in d.items()]) %(1e9+7))
