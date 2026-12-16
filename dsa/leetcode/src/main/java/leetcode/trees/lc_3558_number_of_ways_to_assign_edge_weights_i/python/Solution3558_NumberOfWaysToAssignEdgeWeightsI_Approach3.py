# Problem: Number of Ways to Assign Edge Weights I
# Approach: Python3 || bfs, math  || T/S: 99% / 97%
# Source: https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach3:
    def assignEdgeWeights(self, edges: List[List[int]]) -> int:

        g = [[]for _ in range(len(edges)+2)]
        depth, curLevel =  -1, [1] 

        for u, v in edges:
            if u > v: u, v = v, u
            g[u].append(v)

        while curLevel:
            depth +=1
            nxtLevel = list(chain(*map(lambda x: g[x], curLevel)))
            curLevel = nxtLevel

        return pow(2, depth - 1, 1_000_000_007)
