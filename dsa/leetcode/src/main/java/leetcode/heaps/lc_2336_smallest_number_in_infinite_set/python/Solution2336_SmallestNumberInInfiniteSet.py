# Problem: Smallest Number in Infinite Set
# Approach: Heap thinking
# Source: https://leetcode.com/problems/smallest-number-in-infinite-set/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class SmallestInfiniteSet:

    def __init__(self):
        self.curr = 1
        self.added = []
        self.inHeap = set()

    def popSmallest(self) -> int:
        if self.added:
            val = heapq.heappop(self.added)
            self.inHeap.remove(val)
            return val
        val = self.curr
        self.curr += 1
        return val

    def addBack(self, num: int) -> None:
        if num < self.curr and num not in self.inHeap:
            heapq.heappush(self.added,num)
            self.inHeap.add(num)

# Your SmallestInfiniteSet object will be instantiated and called as such:
# obj = SmallestInfiniteSet()
# param_1 = obj.popSmallest()
# obj.addBack(num)
