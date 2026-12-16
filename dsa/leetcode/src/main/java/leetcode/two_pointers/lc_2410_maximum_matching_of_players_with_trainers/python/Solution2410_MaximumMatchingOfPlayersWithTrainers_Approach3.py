# Problem: Maximum Matching of Players With Trainers
# Approach:  Greedy + Two Pointer Approach || Stack Approach || Threads Hack || Beats 100% 
# Source: https://leetcode.com/problems/maximum-matching-of-players-with-trainers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2410_MaximumMatchingOfPlayersWithTrainers_Approach3:
    def matchPlayersAndTrainers(self, players: List[int], trainers: List[int]) -> int:
        players.sort()
        trainers.sort()
        i = j = count = 0
        while i < len(players) and j < len(trainers):
            if players[i] <= trainers[j]:
                i += 1
                count += 1
            j += 1
        return count
