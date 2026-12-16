# Problem: Maximum Subarray Sum With Length Divisible by K
# Approach: min prefix sum for i%k|beats 100%
# Source: https://leetcode.com/problems/maximum-subarray-sum-with-length-divisible-by-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2:
    def maxSubarraySum(self, nums: List[int], k: int) -> int:
        n=len(nums)
        minS=[inf]*(k-1)+[0]
        prefix, ans=0, -inf
        for i, x in enumerate(nums):
            prefix+=x
            ik=i%k
            ans=max(ans, prefix-minS[ik])
            minS[ik]=min(prefix, minS[ik])
        return ans
