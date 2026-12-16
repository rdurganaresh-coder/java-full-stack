# Problem: Maximum Score of a Node Sequence
# Approach: 4-node sequence - Python
# Source: https://leetcode.com/problems/maximum-score-of-a-node-sequence/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2242_MaximumScoreOfANodeSequence_Approach2:
    def maximumScore(self, scores: List[int], edges: List[List[int]]) -> int:
        graph = defaultdict(list)

        for u, v in edges:
            graph[u].append((scores[v], v))
            graph[v].append((scores[u], u))

        for k in graph:
            graph[k].sort(reverse=True)
            graph[k] = graph[k][:3]

        max_score = -1
        for u, v in edges:
            for su, nu in graph[u]:
                if nu == v:
                    continue
                for sv, nv in graph[v]:
                    if nv == u or nv == nu or nv == v:
                        continue
                    total = su + sv + scores[u] + scores[v]
                    max_score = max(max_score, total)

        return max_score
