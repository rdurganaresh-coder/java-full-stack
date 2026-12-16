# Problem: Sequentially Ordinal Rank Tracker
# Approach: Maintaining Dynamic Rankings with Two Heaps | Python
# Source: https://leetcode.com/problems/sequentially-ordinal-rank-tracker/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class MaxString:
    def __init__(self, s):
        self.s = s

    def __lt__(self, other):
        return self.s > other.s # reverse lex order for minheap


class SORTracker:
    def __init__(self):
        self.maxheap = [] # to get the next best location
        self.minheap = [] # to reinsert the worst top i location back into maxheap

    def add(self, name: str, score: int) -> None:
        _, name, score = heapq.heappushpop(self.minheap, ((score, MaxString(name)), name, score))
        heapq.heappush(self.maxheap, ((-score, name), name, score))

    def get(self) -> str:
        _, name, score = heapq.heappop(self.maxheap)
        heapq.heappush(self.minheap, ((score, MaxString(name)), name, score))
        return name
