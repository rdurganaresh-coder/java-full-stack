# Problem: Find XOR Sum of All Pairs Bitwise AND
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/find-xor-sum-of-all-pairs-bitwise-and/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1835_FindXorSumOfAllPairsBitwiseAnd:
    def getXORSum(self, arr1: list[int], arr2: list[int]) -> int:
        x, y = 0, 0
        for v in arr1:
            x ^= v
        for v in arr2:
            y ^= v
        return x & y
