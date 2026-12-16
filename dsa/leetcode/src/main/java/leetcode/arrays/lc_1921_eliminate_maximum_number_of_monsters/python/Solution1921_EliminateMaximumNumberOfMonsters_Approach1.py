# Problem: Eliminate Maximum Number of Monsters
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/eliminate-maximum-number-of-monsters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1921_EliminateMaximumNumberOfMonsters_Approach1:
    def eliminateMaximum(self, dist: List[int], speed: List[int]) -> int:
        arrival = []
        for i in range(len(dist)):
            arrival.append(dist[i] / speed[i])

        arrival.sort()
        ans = 0

        for i in range(len(arrival)):
            if arrival[i] <= i:
                break

            ans += 1

        return ans
