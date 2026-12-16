# Problem: Minimum Time to Remove All Cars Containing Illegal Goods
# Approach: Easy sliding window approach O(N)
# Source: https://leetcode.com/problems/minimum-time-to-remove-all-cars-containing-illegal-goods/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach1:
    def minimumTime(self, s: str) -> int:
        count = 0
        x = 0
        for i in s:
            if i=="1":
                count += 1
            else:
                count -= 1
            if count<x:
                x = count
            if count>0:
                count = 0
        return len(s)+x
