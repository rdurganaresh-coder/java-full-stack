# Problem: Minimize Hamming Distance After Swap Operations
# Approach: ✅ Five Simple Lines of Code
# Source: https://leetcode.com/problems/minimize-hamming-distance-after-swap-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1722_MinimizeHammingDistanceAfterSwapOperations_Approach3:
    def minimumHammingDistance(self, s: List[int], t: List[int], sw: List[List[int]]) -> int:
        uf,zz = UnionFind(),defaultdict(Counter)
        for i,j in sw: uf.union(i,j)

        for i,v in enumerate(s): zz[uf.find(i)][v] += 1
        for i,v in enumerate(t): zz[p:=uf.find(i)][v] -= zz[p][v]>0

        return sum(z.total() for z in zz.values())
