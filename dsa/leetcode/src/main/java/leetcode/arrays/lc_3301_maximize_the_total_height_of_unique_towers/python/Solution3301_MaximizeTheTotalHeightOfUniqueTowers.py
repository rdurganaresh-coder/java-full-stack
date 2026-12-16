# Problem: Maximize the Total Height of Unique Towers
# Approach: Friendly Code &  ✅Simple Solution beat 100%✅
# Source: https://leetcode.com/problems/maximize-the-total-height-of-unique-towers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3301_MaximizeTheTotalHeightOfUniqueTowers:
    def maximumTotalSum(self, maximumHeight: List[int]) -> int:
        maximumHeight.sort(reverse=True)
        now = maximumHeight[0]
        sum = 0
        n = len(maximumHeight)
        for i in range(n):
            now = min(now, maximumHeight[i])
            if now<=0:
                return -1
            sum +=now  
            now-=1

        return sum
