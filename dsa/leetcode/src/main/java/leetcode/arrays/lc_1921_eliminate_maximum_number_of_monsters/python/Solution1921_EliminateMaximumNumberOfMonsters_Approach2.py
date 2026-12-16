# Problem: Eliminate Maximum Number of Monsters
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/eliminate-maximum-number-of-monsters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq

class Solution1921_EliminateMaximumNumberOfMonsters_Approach2:
    def eliminateMaximum(self, dist: List[int], speed: List[int]) -> int:
        heap = []
        for i in range(len(dist)):
            heap.append(dist[i] / speed[i])

        heapq.heapify(heap)
        ans = 0
        while heap:
            if heapq.heappop(heap) <= ans:
                break

            ans += 1

        return ans
