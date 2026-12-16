# Problem: Smallest Missing Non-negative Integer After Operations
# Approach: 2-pass with modulo value||beats 100%
# Source: https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach3:
    def findSmallestInteger(self, nums: List[int], value: int) -> int:
        n=len(nums)
        mod=[0]*value
        for x in nums:
            x%=value
            if x<0: x+=value
            mod[x]+=1
        for i in range(n):
            j=i%value
            mod[j]-=1
            if (mod[j]<0): return i
        return n
