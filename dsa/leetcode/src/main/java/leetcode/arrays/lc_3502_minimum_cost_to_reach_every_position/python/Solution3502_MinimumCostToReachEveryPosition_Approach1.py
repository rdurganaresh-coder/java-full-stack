# Problem: Minimum Cost to Reach Every Position
# Approach: Python3 || 1 line, accumulate ||  T/S: 99% / 97%
# Source: https://leetcode.com/problems/minimum-cost-to-reach-every-position/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3502_MinimumCostToReachEveryPosition_Approach1:
    def minCosts(self, cost: List[int]) -> List[int]:

        return list(accumulate(cost, min))
