# Problem: Count Square Sum Triples
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-square-sum-triples/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from math import sqrt


class Solution1925_CountSquareSumTriples_Approach1:
    def countTriples(self, n: int) -> int:
        res = 0
        # enumerate a and b
        for a in range(1, n + 1):
            for b in range(1, n + 1):
                # determine if it meets the requirements
                c = int(sqrt(a**2 + b**2 + 1))
                if c <= n and c**2 == a**2 + b**2:
                    res += 1
        return res
