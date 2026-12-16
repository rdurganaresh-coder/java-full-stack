# Problem: Maximum Sum of Edge Values in a Graph
# Approach: Python3 || 1 line, curve-fitting || T/S: 99% / 99%
# Source: https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach1:
    def maxScore(self, n: int, edges: List[List[int]]) -> int:

        return (((2*n + 3)*n - 11)*n + 6) // 6 + 2*(n == len(edges))
