# Problem: Minimum Number of Operations to Make Array Empty
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-array-empty/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty:
    def minOperations(self, nums: List[int]) -> int:
        counter = Counter(nums)
        ans = 0
        for c in counter.values():
            if c == 1: 
                return -1
            ans += ceil(c / 3)
        return ans
