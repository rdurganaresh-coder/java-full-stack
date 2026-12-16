# Problem: Minimum Time to Transport All Individuals
# Approach: Dijkstra + Bitmask DP Solution | Easy-to-Follow State-Based Approach 
# Source: https://leetcode.com/problems/minimum-time-to-transport-all-individuals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List
from math import floor
from collections import defaultdict
import heapq

class Solution3594_MinimumTimeToTransportAllIndividuals_Approach1:
    def minTime(self, n: int, k: int, m: int, time: List[int], mul: List[float]) -> float:
        if n > 1 and k == 1:
            return -1  # Cannot deliver if k=1 and n > 1

        q = [(0.0, (0, 0, 0))]  # (time, (current multiplier index, visited mask, returning flag))
        dist = {(0, 0, 0): 0.0}  # memoization of shortest time to reach a state
        en = (1 << n) - 1  # Final mask when all locations visited

        m = len(mul)  # Length of multiplier array

        # Precompute max delivery time for each bitmask
        mx = defaultdict(int)
        for i in range(1, 1 << n):
            for j in range(n):
                if i & (1 << j):
                    mx[i] = max(mx[i], time[j])

        while q:
            d, (s, x, b) = heapq.heappop(q)
            if x == en:
                return d  # All deliveries completed
            if d > dist[(s, x, b)]:
                continue  # Skip worse paths

            if b:
                # Return phase: return each package one-by-one
                for i in range(n):
                    if x & (1 << i):
                        nx = x & ~(1 << i)
                        rt = time[i] * mul[s]  # Return time cost
                        nd = d + rt
                        ns = (s + floor(rt)) % m  # Next multiplier index
                        if (ns, nx, 0) not in dist or nd < dist[(ns, nx, 0)]:
                            dist[(ns, nx, 0)] = nd
                            heapq.heappush(q, (nd, (ns, nx, 0)))
            else:
                # Delivery phase: pick new set of deliveries
                for i in range(1, 1 << n):
                    if bin(i).count('1') > k or (i & x):
                        continue  # Skip if too many or overlap with already delivered
                    nx = x | i
                    dd = mx[i] * mul[s]  # Delivery cost = max time * multiplier
                    nd = d + dd
                    ns = (s + floor(dd)) % m
                    if (ns, nx, 1) not in dist or nd < dist[(ns, nx, 1)]:
                        dist[(ns, nx, 1)] = nd
                        heapq.heappush(q, (nd, (ns, nx, 1)))

        return -1  # Not possible to deliver
