# Problem: Find Center of Star Graph
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-center-of-star-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1791_FindCenterOfStarGraph_Approach1:
    def findCenter(self, edges: List[List[int]]) -> int:
        degree = {}

        for edge in edges:
            degree[edge[0]] = degree.get(edge[0], 0) + 1
            degree[edge[1]] = degree.get(edge[1], 0) + 1

        for node, count in degree.items():
            if count == len(edges):
                return node

        return -1
