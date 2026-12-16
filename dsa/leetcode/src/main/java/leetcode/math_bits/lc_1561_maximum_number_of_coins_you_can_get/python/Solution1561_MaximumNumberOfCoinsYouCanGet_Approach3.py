# Problem: Maximum Number of Coins You Can Get
# Approach: Clean ✅ | Simple ✨ | Beats 80% | Easy to Understand 💡 | Efficient ⚡| 2 Pointers Like Approach
# Source: https://leetcode.com/problems/maximum-number-of-coins-you-can-get/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1561_MaximumNumberOfCoinsYouCanGet_Approach3:
    def maxCoins(self, piles):
        l = 0
        r = len(piles)
        count = 0
        piles.sort()
        for i in range(len(piles)//3):
            count += piles[r-2]
            l += 1
            r -= 2
        return count
