# Problem: Max Value of Equation
# Approach: Max Value of Equation — Monotonic Deque & Sliding Window Optimization.
# Source: https://leetcode.com/problems/max-value-of-equation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1499_MaxValueOfEquation_Approach2:
    def findMaxValueOfEquation(self, points: List[List[int]], k: int) -> int:
        ans = -inf
        hp = [] 
        for xj, yj in points:
            while hp and xj - hp[0][1] > k: heappop(hp)
            if hp: 
                ans = max(ans, xj + yj - hp[0][0])
            heappush(hp, (xj-yj, xj))
        return ans
