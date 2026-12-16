# Problem: Smallest Range I
# Approach: Python one Line Solutions ✅
# Source: https://leetcode.com/problems/smallest-range-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0908_SmallestRangeI_Approach2:
    def smallestRangeI(self, nums: List[int], k: int) -> int:
        return 0 if max(nums)-min(nums)-2*k<=0 else max(nums)-min(nums)-2*k
