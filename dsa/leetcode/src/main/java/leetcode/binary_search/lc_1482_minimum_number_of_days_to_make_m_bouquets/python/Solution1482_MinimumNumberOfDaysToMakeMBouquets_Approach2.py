# Problem: Minimum Number of Days to Make m Bouquets
# Approach:  [Beats 93.31%🔥] | Binary Search🚀| Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1482_MinimumNumberOfDaysToMakeMBouquets_Approach2:
    def minDays(self, bloomDay: List[int], m: int, k: int) -> int:
        if m * k > len(bloomDay): return -1

        def isValid(mid):
            flowers = bouquets = 0
            for day in bloomDay:
                if day <= mid:
                    flowers += 1
                    if flowers == k:
                        bouquets += 1
                        flowers = 0
                        if bouquets >= m:
                            return True
                else:
                    flowers = 0
            return False

        l, r = min(bloomDay), max(bloomDay)
        while l <= r:
            mid = (l + r) // 2
            if isValid(mid):
                r = mid - 1
            else:
                l = mid + 1
        return l
