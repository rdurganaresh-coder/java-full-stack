# Problem: Minimum Time to Transport All Individuals
# Approach: Dijkstras + Bitmask [Python3]
# Source: https://leetcode.com/problems/minimum-time-to-transport-all-individuals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3594_MinimumTimeToTransportAllIndividuals_Approach2:
    def minTime(
        self, n: int, k: int, m: int, time: List[int], mul: List[float]
    ) -> float:
        if n > 1 and k == 1:
            return -1

        q = [(0.0, (0, 0, 0))]
        dist = {(0, 0, 0): 0.0}
        en = (1 << n) - 1
        m = len(mul)

        mx = defaultdict(int)
        for i in range(1, 1 << n):
            for j in range(n):
                if i & (1 << j):
                    mx[i] = max(mx[i], time[j])

        while q:
            d, (s, x, b) = heapq.heappop(q)
            if x == en:
                return d
            if d > dist[(s, x, b)]:
                continue
            if b:
                for i in range(n):
                    if x & (1 << i):
                        nx = x & ~(1 << i)
                        return_time = time[i] * mul[s]
                        nd = d + return_time
                        ns = (s + floor(return_time)) % m

                        if (ns, nx, 0) not in dist or nd < dist[(ns, nx, 0)]:
                            dist[(ns, nx, 0)] = nd
                            heapq.heappush(q, (dist[(ns, nx, 0)], (ns, nx, 0)))

            else:
                for i in range(1, 1 << n):
                    if i.bit_count() > k or i & x:
                        continue

                    nx = x | i
                    dd = mx[i] * mul[s]
                    nd = d + dd
                    ns = (s + floor(dd)) % m

                    if (ns, nx, 1) not in dist or nd < dist[(ns, nx, 1)]:
                        dist[(ns, nx, 1)] = nd
                        heapq.heappush(q, (dist[(ns, nx, 1)], (ns, nx, 1)))

        return -1
