# Problem: Minimum Amount of Time to Collect Garbage
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/minimum-amount-of-time-to-collect-garbage/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3:
    def garbageCollection(self, garbage, travel):
        M, P, G = False, False, False
        ans = len(garbage[0])

        for i in range(len(garbage) - 1, 0, -1):
            M |= "M" in garbage[i]
            P |= "P" in garbage[i]
            G |= "G" in garbage[i]
            ans += travel[i - 1] * (int(M) + int(P) + int(G)) + len(garbage[i])

        return ans
