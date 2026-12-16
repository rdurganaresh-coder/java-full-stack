# Problem: Sum Multiples
# Approach: 😼 O(1) Explained with VENN DIAGRAMS Very Easy to Follow: Full Math Approach; 5 Major Languages
# Source: https://leetcode.com/problems/sum-multiples/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2652_SumMultiples_Approach1:
    def sumOfMultiples(self, n):
        r = self.gauss(n, 3) + self.gauss(n, 5) + self.gauss(n, 7)
        r -= self.gauss(n, 15) + self.gauss(n, 21) + self.gauss(n, 35)
        r += self.gauss(n, 105)
        return r

    def gauss(self, n, step):
        if step == 1:
            return (n * (n + 1)) // 2
        return step * self.gauss(n // step, 1)
