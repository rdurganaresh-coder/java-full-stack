# Problem: Sequentially Ordinal Rank Tracker
# Approach: Sequentially Ordinal Rank Tracker — Heap & Ordered Set Optimization for Dynamic Ranking.
# Source: https://leetcode.com/problems/sequentially-ordinal-rank-tracker/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from sortedcontainers import SortedList

class SORTracker:

    def __init__(self):
        self.cnt = 0 
        self.data = SortedList()

    def add(self, location: str, score: int) -> None:
        self.data.add((-score, location))

    def get(self) -> str:
        _, location = self.data[self.cnt]
        self.cnt+= 1
        return location
