# Problem: Distribute Candies Among Children II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/distribute-candies-among-children-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2929_DistributeCandiesAmongChildrenIi_Approach1:
    def distributeCandies(self, n: int, limit: int) -> int:
        ans = 0
        for i in range(min(limit, n) + 1):
            if n - i > 2 * limit:
                continue
            ans += min(n - i, limit) - max(0, n - i - limit) + 1
        return ans
