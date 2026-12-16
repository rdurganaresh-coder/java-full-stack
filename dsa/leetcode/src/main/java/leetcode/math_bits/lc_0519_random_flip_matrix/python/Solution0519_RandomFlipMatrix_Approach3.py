# Problem: Random Flip Matrix
# Approach: O(1) time and space | Hack
# Source: https://leetcode.com/problems/random-flip-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import random

class Solution0519_RandomFlipMatrix_Approach3:

    def __init__(self, m: int, n: int):
        self.m = m
        self.n = n
        self.i = 0
        self.j = 0

    def flip(self) -> list[int]:
        ans = [self.i, self.j]
        self.j += 1
        if self.j == self.n:
            self.i += 1
            self.j = 0
            if self.i == self.m:
                self.i = 0
        return ans

    def reset(self) -> None:
        return None


# Your Solution object will be instantiated and called as such:
# obj = Solution(m, n)
# param_1 = obj.flip()
# obj.reset()
