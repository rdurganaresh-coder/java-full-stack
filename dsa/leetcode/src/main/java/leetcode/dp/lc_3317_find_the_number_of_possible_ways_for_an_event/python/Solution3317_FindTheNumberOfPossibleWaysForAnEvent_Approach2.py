# Problem: Find the Number of Possible Ways for an Event
# Approach: Factorial | Pseudocode | Readable
# Source: https://leetcode.com/problems/find-the-number-of-possible-ways-for-an-event/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach2:
    def __init__(self):
        # pre-computed factorial list
        self.factorial = [1]
        for i in range(1, 1000 + 1):
            self.factorial.append(self.factorial[i - 1] * i)

    def numberOfWays(self, performers: int, totalStages: int, scores: int) -> int:
        MOD = 1000000007

        groupings = [[0] * (totalStages + 1) for _ in range(performers + 1)]
        groupings[0][0] = 1
        for n in range(1, performers + 1):
            for i in range(1, totalStages + 1):
                # i denotes availableStages
                alone = groupings[n - 1][i - 1]
                notAlone = groupings[n - 1][i] * i
                groupings[n][i] = alone + notAlone

        events = 0
        for nonEmptyStages in range(1, totalStages + 1):
            combinations = comb(totalStages, nonEmptyStages)
            possibleScores = pow(scores, nonEmptyStages, MOD)
            peopleDivisions = groupings[performers][nonEmptyStages]
            events += (
                combinations
                * possibleScores
                * peopleDivisions
                * self.factorial[nonEmptyStages]
            )

        return events % MOD
