# Problem: Maximum Number of Coins You Can Get
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-number-of-coins-you-can-get/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1561_MaximumNumberOfCoinsYouCanGet_Approach2:
    def maxCoins(self, piles: List[int]) -> int:
        piles.sort()
        ans = 0

        for i in range(len(piles) // 3, len(piles), 2):
            ans += piles[i]

        return ans
