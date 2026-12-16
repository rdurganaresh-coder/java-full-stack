# Problem: Number of Different Subsequences GCDs
# Approach: Easy to follow solution!!!
# Source: https://leetcode.com/problems/number-of-different-subsequences-gcds/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1819_NumberOfDifferentSubsequencesGcds_Approach1:
    def countDifferentSubsequenceGCDs(self, nums: List[int]) -> int:
        seen = set(nums)
        maxi = max(nums)
        cnt = 0
        for i in range(1, maxi+1):
            gd = 0
            for j in range(i, maxi+1, i):
                if j in seen:
                    gd = gcd(gd, j)
            if gd == i:
                cnt += 1
        return cnt
