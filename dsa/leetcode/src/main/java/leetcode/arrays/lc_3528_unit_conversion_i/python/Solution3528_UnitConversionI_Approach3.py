# Problem: Unit Conversion I
# Approach: Beats 100% 3 line Code , No Graph
# Source: https://leetcode.com/problems/unit-conversion-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3528_UnitConversionI_Approach3:
    def baseUnitConversions(self, conversions: List[List[int]]) -> List[int]:
        ans = [1]*(len(conversions)+1)
        for start,end,cost in conversions:
            ans[end] =  (ans[start]*cost)%(10**9+7)

        return ans
