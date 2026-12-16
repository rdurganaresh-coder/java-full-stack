# Problem: Find Center of Star Graph
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/find-center-of-star-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1791_FindCenterOfStarGraph_Approach2:
    def findCenter(self, edges: List[List[int]]) -> int:
        first_edge, second_edge = edges[0], edges[1]

        return first_edge[0] if first_edge[0] in second_edge else first_edge[1]
