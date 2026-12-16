# Problem: Maximum Performance of a Team
# Approach: python3
# Source: https://leetcode.com/problems/maximum-performance-of-a-team/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1383_MaximumPerformanceOfATeam_Approach1:
    def maxPerformance(self, n: int, speed: List[int], efficiency: List[int], k: int) -> int:

        cur_sum, h = 0, []
        ans = -float('inf')

        for i, j in sorted(zip(efficiency, speed),reverse=True):
            while len(h) > k-1:
                cur_sum -= heappop(h)
            heappush(h, j)
            cur_sum += j
            ans = max(ans, cur_sum * i)

        return ans % (10**9+7)
