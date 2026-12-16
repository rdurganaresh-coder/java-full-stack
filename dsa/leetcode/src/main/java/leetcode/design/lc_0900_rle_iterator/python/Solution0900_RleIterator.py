# Problem: RLE Iterator
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/rle-iterator/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class RLEIterator:

    def __init__(self, encoding: list[int]):
        self.encoding = encoding
        self.idx = 0

    def next(self, n: int) -> int:
        while self.idx < len(self.encoding) and n > self.encoding[self.idx]:
            n -= self.encoding[self.idx]
            self.idx += 2
        if self.idx >= len(self.encoding):
            return -1
        self.encoding[self.idx] -= n
        return self.encoding[self.idx + 1]
