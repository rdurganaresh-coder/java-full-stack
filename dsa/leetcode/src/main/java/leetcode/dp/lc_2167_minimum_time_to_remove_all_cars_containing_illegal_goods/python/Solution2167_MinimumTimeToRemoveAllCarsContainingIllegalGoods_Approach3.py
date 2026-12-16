# Problem: Minimum Time to Remove All Cars Containing Illegal Goods
# Approach: 2167. Minimum Time to Remove All Cars Containing Illegal Goods ( Easy C++ , Java , Python Solution )
# Source: https://leetcode.com/problems/minimum-time-to-remove-all-cars-containing-illegal-goods/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2167_MinimumTimeToRemoveAllCarsContainingIllegalGoods_Approach3:
    def minimumTime(self, s: str) -> int:
        left = 0
        n = len(s)
        right = len(s)
        for i in range(n):
            left = min(left+ int(s[i])*2 , i+1)
            right = min(right , left + n-1 - i)
        return right
