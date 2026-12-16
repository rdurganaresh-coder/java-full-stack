# Problem: Most Visited Sector in a Circular Track
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/most-visited-sector-in-a-circular-track/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1560_MostVisitedSectorInACircularTrack:
    def mostVisited(self, n: int, rounds: list[int]) -> list[int]:
        s, e = rounds[0], rounds[-1]
        return list(range(s, e + 1)) if s <= e else list(range(1, e + 1)) + list(range(s, n + 1))
