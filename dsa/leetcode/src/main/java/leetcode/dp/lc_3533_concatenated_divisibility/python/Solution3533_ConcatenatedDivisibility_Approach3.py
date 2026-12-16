# Problem: Concatenated Divisibility
# Approach: Simple and short python solutions
# Source: https://leetcode.com/problems/concatenated-divisibility/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3533_ConcatenatedDivisibility_Approach3:
    def concatenatedDivisibility(self, nums: List[int], k: int) -> List[int]:
        nums.sort()
        n = len(nums)
        @lru_cache(None)
        def helper(mask, cur):
            if mask ==(1<<n)-1 and cur%k==0:
                return (True, [])
            for ind, num in enumerate(nums):
                if (1<<ind)&mask:
                    continue
                number = cur*10**len(str(num))+num
                f, val = helper((1<<ind)|mask, number%k)
                if f: return True, [num]+val
            return (False, [])
        return helper(0, 0)[1]
