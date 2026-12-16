# Problem: Minimum Domino Rotations For Equal Row
# Approach: 3 different kinds of solutions||beats 100%
# Source: https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1007_MinimumDominoRotationsForEqualRow_Approach3:
    def minDominoRotations(self, tops: List[int], bottoms: List[int]) -> int:
        n = len(tops)
        X, Y = tops[0], bottoms[0]
        hasX = hasY = True
        swapXB = swapXT = 0 
        swapYB = swapYT = 0  

        for i in range(n):
            # Check for value X
            if hasX:
                if tops[i] != X and bottoms[i] != X:
                    hasX = False
                else:
                    if tops[i] != X:
                        swapXT += 1
                    if bottoms[i] != X:
                        swapXB += 1

            # Check for value Y
            if hasY:
                if tops[i] != Y and bottoms[i] != Y:
                    hasY = False
                else:
                    if tops[i] != Y:
                        swapYT += 1
                    if bottoms[i] != Y:
                        swapYB += 1

            if not hasX and not hasY:
                return -1

        ans = (1<<32)
        if hasX:
            ans = min(ans, swapXT, swapXB)
        if hasY:
            ans = min(ans, swapYT, swapYB)
        return ans
