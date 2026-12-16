# Problem: Maximum Square Area by Removing Fences From a Field
# Approach: Python3 ||  Find greatest match 1st  || T/S: 99% / 80%
# Source: https://leetcode.com/problems/maximum-square-area-by-removing-fences-from-a-field/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3:
    def maximizeSquareArea(self, m: int, n: int, hFences: List[int],
                                 vFences: List[int]) -> int:

        deltas, mxDelta = set(), 0
        hFences = sorted(chain(hFences, [1, m]))
        vFences = sorted(chain(vFences, [1, n]))

        for i, top in enumerate(hFences):
            for bot in hFences[i+1:]:
                deltas.add(bot - top)

        for i, lft in enumerate(vFences):
            for rgt in vFences[i+1:][::-1]:   #  <-- * 
                delta = rgt - lft
                if delta <= mxDelta or delta not in deltas: continue
                mxDelta = delta
                break

        if mxDelta == 0: return -1
        return pow(mxDelta, 2, 1_000_000_007)
