# Problem: Best Poker Hand
# Approach: 🌟 Beats 100.00% || Simplest Solution For Beginners 💯🔥
# Source: https://leetcode.com/problems/best-poker-hand/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2347_BestPokerHand_Approach1:
    def bestHand(self, ranks: List[int], suits: List[str]) -> str:
        if len(set(suits)) == 1:
            return "Flush"
        count = Counter(ranks)
        count = dict(sorted(count.items(), key = lambda x: x[1], reverse = True))
        print(count)
        for k, v in count.items():
            if v > 2:
                return "Three of a Kind"
            if v > 1:
                return "Pair"
            if v == 1:
                return "High Card"
