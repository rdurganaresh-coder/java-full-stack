# Problem: Minimum Operations to Convert All Elements to Zero
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach1:
    def minOperations(self, nums: List[int]) -> int:
        s = []
        res = 0
        for a in nums:
            while s and s[-1] > a:
                s.pop()
            if a == 0:
                continue
            if not s or s[-1] < a:
                res += 1
                s.append(a)
        return res
