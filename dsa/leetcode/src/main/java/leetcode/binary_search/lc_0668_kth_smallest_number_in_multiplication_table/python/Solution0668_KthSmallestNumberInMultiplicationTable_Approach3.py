# Problem: Kth Smallest Number in Multiplication Table
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0668_KthSmallestNumberInMultiplicationTable_Approach3(object):
    def findKthNumber(self, m, n, k):
        def enough(x):
            count = 0
            for i in xrange(1, m+1):
                count += min(x // i, n)
            return count >= k

        lo, hi = 1, m * n
        while lo < hi:
            mi = (lo + hi) / 2
            if not enough(mi):
                lo = mi + 1
            else:
                hi = mi
        return lo
