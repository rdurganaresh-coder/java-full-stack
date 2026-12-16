# Problem: Best Poker Hand
# Approach: Optimal Solution (Beats 100%) [Python]
# Source: https://leetcode.com/problems/best-poker-hand/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2347_BestPokerHand_Approach2:
    def bestHand(self, ranks: List[int], suits: List[str]) -> str:

        type_count = Counter(suits)
        rank_count = Counter(ranks)

        if len(type_count) == 1:
            return "Flush"

        best = "High Card"
        for count in rank_count.values():
            if count >= 3:
                best = "Three of a Kind"
            elif count == 2 and best != "Three of a Kind":
                best = "Pair"

        return best
