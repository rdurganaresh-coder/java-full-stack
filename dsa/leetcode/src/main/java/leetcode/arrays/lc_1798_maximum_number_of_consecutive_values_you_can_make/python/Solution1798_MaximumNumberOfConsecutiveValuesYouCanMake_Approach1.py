# Problem: Maximum Number of Consecutive Values You Can Make
# Approach: Simple solution with comments
# Source: https://leetcode.com/problems/maximum-number-of-consecutive-values-you-can-make/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1798_MaximumNumberOfConsecutiveValuesYouCanMake_Approach1:
    def getMaximumConsecutive(self, A: List[int]) -> int:
        # Sort coins and keep trying to add possible values.

        # Previous interval.
        # [0, cur]

        # Next interval by adding e.
        # [e, e+cur]

        # If there is a gap, we just need to stop.

        A.sort()
        cur = 0
        for e in A:
            if cur + 1 < e:
                return cur+1
            cur += e

        return cur+1
