# Problem: Find the Number of Possible Ways for an Event
# Approach: combinatorics
# Source: https://leetcode.com/problems/find-the-number-of-possible-ways-for-an-event/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3317_FindTheNumberOfPossibleWaysForAnEvent_Approach3:

    def __init__(self):
        self.tab = {}
        self.combs = {}

    def range_prod(self, i, j):
        if i == j:
            return i
        if (i, j) in self.combs:
            return self.combs[(i, j)]
        k = (i + j) >> 1
        q = self.range_prod(i, k)
        p = self.range_prod(k + 1, j)
        self.combs[(i, j)] = p * q
        return p * q 

    def binCoeff(self, n, k):
        if k > n // 2:
            k = n - k
        if k == 0:
            return 1
        if n < k or n < 0:
            return 0
        if k == 1:
            return n
        a = self.range_prod(n - k + 1, n)
        b = self.range_prod(1, k) 
        return (a // b) % (10 ** 9 + 7)

    def stirling(self, n: int, k: int) -> int:
        if k < 1 or n < 1:
            return 0
        if k == 1:
            return 1
        if (n, k) in self.tab:
            return self.tab[(n, k)]
        ans = self.stirling(n - 1, k - 1) + k * self.stirling(n - 1, k)
        ans %= (10 ** 9 + 7)
        self.tab[(n, k)] = ans
        return ans

    def numberOfWays(self, n: int, x: int, y: int) -> int:
        m = min(n, x)
        ans = 0
        for i in range(1, m + 1):
            a = (y ** i) % (10 ** 9 + 7)
            b = self.binCoeff(x, i)
            c = self.stirling(n, i)
            d = self.range_prod(1, i) % (10 ** 9 + 7)
            ans += a * b * c * d
            ans %= (10 ** 9 + 7)
        return ans
