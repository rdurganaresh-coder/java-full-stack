# Problem: Shortest Impossible Sequence of Rolls
# Approach: Enumeration / Greedy / Hash Table
# Source: https://leetcode.com/problems/shortest-impossible-sequence-of-rolls/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2350_ShortestImpossibleSequenceOfRolls_Approach3:
    def shortestSequence(self, rolls: List[int], k: int) -> int:
        roll_set = set()

        shortestSequence = 0
        for roll in rolls:
            if roll not in roll_set:
                roll_set.add(roll) 

            elif len(roll_set) == k:
                roll_set = {roll}
                shortestSequence += 1

        if len(roll_set) == k:
            shortestSequence += 1

        return shortestSequence + 1
