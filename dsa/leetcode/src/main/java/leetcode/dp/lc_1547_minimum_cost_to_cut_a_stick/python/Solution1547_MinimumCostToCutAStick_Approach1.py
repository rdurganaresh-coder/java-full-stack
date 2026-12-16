# Problem: Minimum Cost to Cut a Stick
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-cost-to-cut-a-stick/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1547_MinimumCostToCutAStick_Approach1:
    def minCost(self, n: int, cuts: List[int]) -> int:
        memo = {}
        cuts = [0] + sorted(cuts) + [n]

        def cost(left, right):
            if (left, right) in memo:
                return memo[(left, right)]
            if right - left == 1:
                return 0
            ans = min(cost(left, mid) + cost(mid, right) + cuts[right] - cuts[left] for mid in range(left + 1, right))
            memo[(left, right)] = ans
            return ans

        return cost(0, len(cuts) - 1)
