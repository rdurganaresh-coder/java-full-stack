# Problem: Find Minimum Log Transportation Cost
# Approach: Simple one line solution.  O(1)
# Source: https://leetcode.com/problems/find-minimum-log-transportation-cost/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3560_FindMinimumLogTransportationCost_Approach2:
    def minCuttingCost(self, n: int, m: int, k: int) -> int:
        return max(n - k, m - k, 0) * k
