# Problem: Count Pairs of Points With Distance k
# Approach: 7 Lines | Dict | Python
# Source: https://leetcode.com/problems/count-pairs-of-points-with-distance-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2857_CountPairsOfPointsWithDistanceK:
    def countPairs(self, coordinates: List[List[int]], k: int) -> int:
        d=defaultdict(lambda :0); ans=0
        for x1,y1 in coordinates:
            for x in range(k+1):
                x2,y2=x^x1,(k-x)^y1
                ans+=d[(x2,y2)]
            d[(x1,y1)]+=1
        return ans
