# Problem: Kth Smallest Number in Multiplication Table
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0668_KthSmallestNumberInMultiplicationTable_Approach2(object):
    def findKthNumber(self, m, n, k):
        heap = [(i, i) for i in range(1, m+1)]
        heapq.heapify(heap)

        for _ in xrange(k):
            val, root = heapq.heappop(heap)
            nxt = val + root
            if nxt <= root * n:
                heapq.heappush(heap, (nxt, root))

        return val
