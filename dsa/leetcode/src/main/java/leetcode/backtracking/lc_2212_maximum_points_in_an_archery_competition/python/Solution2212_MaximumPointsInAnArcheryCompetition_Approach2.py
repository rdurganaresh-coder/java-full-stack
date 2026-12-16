# Problem: Maximum Points in an Archery Competition
# Approach: Dynamic Programming Top-Down
# Source: https://leetcode.com/problems/maximum-points-in-an-archery-competition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2212_MaximumPointsInAnArcheryCompetition_Approach2:
    def maximumBobPoints(self, numArrows: int, aliceArrows: List[int]) -> List[int]:

        maxScore = 0
        maxArrows = []

        @cache
        def dfs(index, budget):
            if index == 12:
                return 0

            if budget == 0:
                return 0

            arrows = aliceArrows[index] + 1

            take = 0 if budget < arrows else ((1 << index) | dfs(index+1, budget - arrows))
            skip = dfs(index+1, budget)

            tscore, sscore = 0, 0

            for i in range(11, index - 1, -1):
                if ((1 << i) & take) != 0:
                    tscore += i
                if ((1 << i) & skip) != 0:
                    sscore += i

            if sscore >= tscore:
                return skip

            return take

        mxScore = dfs(0, numArrows)
        output = [0] * 12

        for i in range(12):
            if ((1 << i) & mxScore) != 0:
                output[i] = aliceArrows[i] + 1
                numArrows -= output[i]

        output[0] += numArrows

        return output
