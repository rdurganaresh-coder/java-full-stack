# Problem: Design a Number Container System
# Approach: 🚀 Beats 100% | Simple Solution | Beginner-Friendly | HashMap + Priority Queue 🔥
# Source: https://leetcode.com/problems/design-a-number-container-system/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class NumberContainers:
    def __init__(self):
        self.index_val = {}  
        self.res = {}  
    def change(self, index: int, number: int) -> None:
        if index in self.index_val:
            prevNum = self.index_val[index]
            if prevNum == number:
                return

        self.index_val[index] = number

        if number not in self.res:
            self.res[number] = []
        heapq.heappush(self.res[number], index)

    def find(self, number: int) -> int:
        if number not in self.res:
            return -1

        while self.res[number] and self.index_val[self.res[number][0]] != number:
            heapq.heappop(self.res[number])

        return self.res[number][0] if self.res[number] else -1
