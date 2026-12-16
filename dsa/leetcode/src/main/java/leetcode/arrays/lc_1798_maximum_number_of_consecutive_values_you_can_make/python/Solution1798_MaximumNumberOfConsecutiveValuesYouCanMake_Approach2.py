# Problem: Maximum Number of Consecutive Values You Can Make
# Approach: sort 
# Source: https://leetcode.com/problems/maximum-number-of-consecutive-values-you-can-make/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach2:
    def getMaximumConsecutive(self, coins: List[int]) -> int:
        """
        For each coin value, we ask the question, what's the maximum range
        we can get using ONLY up to that coin value.

        For sorted coins: c0, c1, ..., cn, we get the range [0, max_val].
        Now adding new coin c_{n+1}, we should be able to get [c_{n+1}, c_{n+1} + max_val]
        If this new range doesn't overlap with previous range, meaning there's a break
        and hence the maximum we can return is max_val. If they do overlap, meaning
        we can get to c_{n+1} + max_val. Repeat.

        Time complexity = O(nlogn)
        """
        min_val = max_val = 0
        coins.sort()
        for c in coins:
            new_min, new_max = min_val + c, max_val + c
            if new_min > max_val + 1:
                break
            max_val = new_max
        return max_val + 1
