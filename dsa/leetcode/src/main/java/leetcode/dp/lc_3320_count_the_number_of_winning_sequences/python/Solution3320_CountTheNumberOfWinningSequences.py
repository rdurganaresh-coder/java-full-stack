# Problem: Count The Number of Winning Sequences
# Approach: TLE Solution to Accepted
# Source: https://leetcode.com/problems/count-the-number-of-winning-sequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3320_CountTheNumberOfWinningSequences:
    def countWinningSequences(self, s: str) -> int:
        MOD = int(1e9 + 7)
        n = len(s)

        creatures = ["F", "W", "E"]
        outcome = {
            ("F", "F"): 0,
            ("W", "W"): 0,
            ("E", "E"): 0,
            ("F", "E"): 1,
            ("W", "F"): 1,
            ("E", "W"): 1,
            ("E", "F"): -1,
            ("F", "W"): -1,
            ("W", "E"): -1,
        } # takes (Bob, Alice) as input, w.r.t Bob

        @cache
        def helper(ind, score, previous):
            remaining = n - ind
            if score + remaining <= 0:  # early prediction
                return 0

            if ind == n:
                return 1

            AliceCreature = s[ind]

            count = 0
            for i in range(3):
                if i != previous:
                    BobCreature = creatures[i]
                    result = outcome[(BobCreature, AliceCreature)]
                    count = (count + helper(ind + 1, score + result, i)) % MOD

            return count

        return helper(0, 0, -1)
