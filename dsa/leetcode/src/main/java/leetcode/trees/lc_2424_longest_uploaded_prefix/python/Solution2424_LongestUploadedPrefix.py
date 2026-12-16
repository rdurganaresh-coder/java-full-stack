# Problem: Longest Uploaded Prefix
# Approach: Python3 | Two Solutions | Union Find + Pointer Solution🔥🔥🔥
# Source: https://leetcode.com/problems/longest-uploaded-prefix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class LUPrefix:
    def __init__(self, n: int):
        self.n = n
        self.parents = list(range(n+1))
        self.activate = [0] * (n + 1)
        self.length = [0] * (n+1)

    def upload(self, video: int) -> None:
        self.activate[video] = 1
        self.length[video] += 1
        if self.activate[video - 1]:
            self.union(video, video-1)
        if video+1 <= self.n and self.activate[video + 1]:
            self.union(video, video+1)

    def longest(self) -> int:
        if not self.activate[1]:
            return 0
        return self.length[self.find(1)]

    def find(self, x):
        if x != self.parents[x]:
            self.parents[x] = self.find(self.parents[x])
        return self.parents[x]

    def union(self, x, y):
        x, y = self.find(x), self.find(y)
        if x != y:
            self.parents[x] = y
            self.length[y] += self.length[x]
            return True
        return False
