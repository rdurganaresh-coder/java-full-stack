# Problem: Minimum Cost to Reach Every Position
# Approach: ⌚【2-liner】🚀💻✅BEATS 100%⌛⚡[C++/Java/Py3/JS]🍨| EASY n CLEAN EXPLANATION⭕💌
# Source: https://leetcode.com/problems/minimum-cost-to-reach-every-position/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3502_MinimumCostToReachEveryPosition_Approach2:
    def minCosts(self, cost: List[int]) -> List[int]:
        ans = [0] * len(cost)
        for i in range(len(cost)):
            ans[i] = min(ans[i - 1] if i > 0 else float('inf'), cost[i])
        return ans
