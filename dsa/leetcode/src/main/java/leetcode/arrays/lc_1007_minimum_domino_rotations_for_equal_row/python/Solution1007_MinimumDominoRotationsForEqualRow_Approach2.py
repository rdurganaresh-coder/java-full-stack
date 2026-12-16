# Problem: Minimum Domino Rotations For Equal Row
# Approach: ☕100% efficient ||🎲 Minimum Domino Rotations — Make a Row Uniform!
# Source: https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1007_MinimumDominoRotationsForEqualRow_Approach2:
    def minDominoRotations(self, tops, bottoms):
        res = float('inf')
        for val in range(1, 7):
            top_swaps = bottom_swaps = 0
            valid = True
            for t, b in zip(tops, bottoms):
                if t != val and b != val:
                    valid = False
                    break
                if t != val:
                    top_swaps += 1
                if b != val:
                    bottom_swaps += 1
            if valid:
                res = min(res, top_swaps, bottom_swaps)
        return -1 if res == float('inf') else res
