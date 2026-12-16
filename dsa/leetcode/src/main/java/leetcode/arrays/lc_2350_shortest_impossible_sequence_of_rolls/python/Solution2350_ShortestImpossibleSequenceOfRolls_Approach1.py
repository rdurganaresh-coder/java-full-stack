# Problem: Shortest Impossible Sequence of Rolls
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/shortest-impossible-sequence-of-rolls/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2350_ShortestImpossibleSequenceOfRolls_Approach1:
    def shortestSequence(self, rolls: list[int], k: int) -> int:
        seen = [False] * (k + 1)
        cnt, passes = 0, 0
        for roll in rolls:
            if not seen[roll]:
                seen[roll] = True
                cnt += 1
                if cnt == k:
                    passes += 1
                    seen = [False] * (k + 1)
                    cnt = 0
        return passes + 1
