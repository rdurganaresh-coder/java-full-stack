# Problem: Smallest Range I
# Approach: rule of thumb
# Source: https://leetcode.com/problems/smallest-range-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0908_SmallestRangeI_Approach1:
    def smallestRangeI(self, nums: List[int], k: int) -> int:
        min_num, max_num = min(nums), max(nums)
        if max_num - min_num < 2*k:
            return 0
        return max_num - min_num - 2*k
