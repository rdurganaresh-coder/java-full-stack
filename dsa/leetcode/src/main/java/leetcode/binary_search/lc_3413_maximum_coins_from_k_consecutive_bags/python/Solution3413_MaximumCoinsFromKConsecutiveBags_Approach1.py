# Problem: Maximum Coins From K Consecutive Bags
# Approach: [Python3] binary search 
# Source: https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach1:
    def maximumCoins(self, coins: List[List[int]], k: int) -> int:
        coins.sort()
        ans = 0
        prefix = [0]
        vals = []
        for l, r, c in coins: 
            prefix.append(prefix[-1] + c*(r-l+1))
            vals.extend([l+k-1, r])

        def fn(x): 
            """Return """
            i = bisect_right(coins, x, key=lambda x: x[0])-1
            if i < 0: return 0 
            return prefix[i] + (min(x, coins[i][1]) - coins[i][0] + 1)*coins[i][2]

        return max(fn(r) - fn(r-k) for r in sorted(vals))
