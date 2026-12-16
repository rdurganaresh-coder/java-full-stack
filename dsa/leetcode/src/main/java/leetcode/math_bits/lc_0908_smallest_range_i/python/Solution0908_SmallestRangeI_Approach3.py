# Problem: Smallest Range I
# Approach: Easyyyy!  0ms
# Source: https://leetcode.com/problems/smallest-range-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0908_SmallestRangeI_Approach3:
    def smallestRangeI(self, nums: List[int], k: int) -> int:
        a=max(nums)
        b=min(nums)
        c=(a-k)-(b+k)
        if c<0:
            return 0
        return c
