# Problem: Find the Number of Possible Ways for an Event
# Approach: [Python3] Sharing My Thought Process: From Brute Force to DP
# Source: https://leetcode.com/problems/find-the-number-of-possible-ways-for-an-event/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach1:
    def numberOfWays(self, n: int, x: int, y: int) -> int:
        MOD = 10 ** 9 + 7
        def bf(performer, stages):
            if performer == n:
                return y ** len(stages)
            res = 0
            for stage in range(x):
                if stage not in stages:
                    stages.add(stage)
                    res += bf(performer + 1, stages)
                    stages.remove(stage)
                else:
                    res += bf(performer + 1, stages)
            return res % MOD
        return bf(0, set())
