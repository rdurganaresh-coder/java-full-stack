# Problem: Distant Barcodes
# Approach: 34 ms Beats 52.84% || with INDIAN tAdka || [CPP / Java / py]  -code
# Source: https://leetcode.com/problems/distant-barcodes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter
import heapq

class Solution1054_DistantBarcodes:
    def rearrangeBarcodes(self, barcodes):
        freq = Counter(barcodes)

        # Max heap (negative frequency)
        pq = [(-cnt, num) for num, cnt in freq.items()]
        heapq.heapify(pq)

        res = [0] * len(barcodes)
        i = 0

        while pq:
            cnt, num = heapq.heappop(pq)
            for _ in range(-cnt):
                if i >= len(barcodes):
                    i = 1
                res[i] = num
                i += 2

        return res
