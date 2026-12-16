# Problem: Minimum Absolute Difference
# Approach: Counting/Radix sort vs sort|Beats 100%
# Source: https://leetcode.com/problems/minimum-absolute-difference/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1200_MinimumAbsoluteDifference_Approach2:
    def minimumAbsDifference(self, arr: List[int]) -> List[List[int]]:
        arr.sort()
        minD=min(y-x for x, y in pairwise(arr))
        return [ [x, y] for x, y in pairwise(arr) if y-x==minD]
