# Problem: Maximum Sum of Almost Unique Subarray
# Approach: Sliding Window + Frequency Map(Counter) || Optimal Solution || 😁✌️
# Source: https://leetcode.com/problems/maximum-sum-of-almost-unique-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2841_MaximumSumOfAlmostUniqueSubarray:
    def maxSum(self, nums: List[int], m: int, k: int) -> int:
        c = Counter(nums[:k])
        new = sum(nums[:k])
        #print(c, new)
        start = 0
        res = new if len(c) >= m else 0
        for end in range(k, len(nums)):
            rem = nums[start]
            new -= rem
            new += nums[end]
            c[nums[end]] += 1
            c[rem] -= 1
            start += 1
            if c[rem] == 0:
                del c[rem]
            if len(c) >= m:
                #print(new, c)
                res = max(res, new)

        return res
