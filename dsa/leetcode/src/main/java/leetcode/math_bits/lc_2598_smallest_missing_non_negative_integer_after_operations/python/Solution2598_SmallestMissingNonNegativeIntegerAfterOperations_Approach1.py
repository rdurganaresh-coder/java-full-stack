# Problem: Smallest Missing Non-negative Integer After Operations
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/smallest-missing-non-negative-integer-after-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2598_SmallestMissingNonNegativeIntegerAfterOperations_Approach1:
    def findSmallestInteger(self, nums: List[int], value: int) -> int:
        mp = Counter(x % value for x in nums)
        mex = 0
        while mp[mex % value] > 0:
            mp[mex % value] -= 1
            mex += 1
        return mex
