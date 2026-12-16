# Problem: Maximum Matching of Players With Trainers
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-matching-of-players-with-trainers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach1:
    def matchPlayersAndTrainers(
        self, players: List[int], trainers: List[int]
    ) -> int:
        players.sort()
        trainers.sort()
        m, n = len(players), len(trainers)
        i = j = count = 0

        while i < m and j < n:
            while j < n and players[i] > trainers[j]:
                j += 1
            if j < n:
                count += 1
            i += 1
            j += 1

        return count
