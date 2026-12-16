# Problem: Minimum Consecutive Cards to Pick Up
# Approach: Simple Python Solution (HashMap)
# Source: https://leetcode.com/problems/minimum-consecutive-cards-to-pick-up/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2260_MinimumConsecutiveCardsToPickUp:
    def minimumCardPickup(self, cards: List[int]) -> int:
        m = defaultdict(int)
        res = float("inf")

        for r in range(len(cards)):
            if cards[r] in m:
                res = min(res, r - m[cards[r]] + 1)

            m[cards[r]] = r

        return res if res != float("inf") else -1
