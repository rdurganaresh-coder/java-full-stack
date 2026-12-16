# Problem: Maximum Points in an Archery Competition
# Approach: maximum-points-in-an-archery-competition.py -Python3🐍
# Source: https://leetcode.com/problems/maximum-points-in-an-archery-competition/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2212_MaximumPointsInAnArcheryCompetition_Approach1:
    def maximumBobPoints(
        self,
        numArrows: int,
        aliceArrows: List[int]
    ) -> List[int]:

        maxScore = 0
        res = [0] * len(aliceArrows)

        def recur(i, numArrows, score, path):
            nonlocal maxScore, res

            # All scoring sections have been processed
            if i >= len(aliceArrows):
                if score > maxScore:
                    if numArrows > 0:
                        path[0] += numArrows

                    res = path
                    maxScore = score

                return score

            # Option 1: Skip this section
            notPick = recur(
                i + 1,
                numArrows,
                score,
                path + [0]
            )

            pick = 0

            # Option 2: Win this section
            arrows_needed = aliceArrows[i] + 1

            if numArrows - arrows_needed >= 0:
                pick = recur(
                    i + 1,
                    numArrows - arrows_needed,
                    score + i,
                    path + [arrows_needed]
                )

            return max(pick, notPick)

        recur(0, numArrows, 0, [])

        return res
