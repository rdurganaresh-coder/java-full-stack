# Problem: Node With Highest Edge Score
# Approach: Python Elegant & Short | 4 lines | DefaultDict
# Source: https://leetcode.com/problems/node-with-highest-edge-score/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2374_NodeWithHighestEdgeScore_Approach1:
    def edgeScore(self, edges: list[int]) -> int:
        score = defaultdict(int)

        for u, v in enumerate(edges):
            score[v] += u

        return max(score, key=lambda x: (score[x], -x))
