# Problem: Maximum Number of Coins You Can Get
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-number-of-coins-you-can-get/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1561_MaximumNumberOfCoinsYouCanGet_Approach1:
    def maxCoins(self, piles: List[int]) -> int:
        piles.sort()
        queue = deque(piles)
        ans = 0
        while queue:
            queue.pop() # alice
            ans += queue.pop() # us
            queue.popleft() # bob

        return ans
