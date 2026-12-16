# Problem: Find Servers That Handled Most Number of Requests
# Approach: God is Great 519
# Source: https://leetcode.com/problems/find-servers-that-handled-most-number-of-requests/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1606_FindServersThatHandledMostNumberOfRequests_Approach3:
    def busiestServers(self, k: int, arrival: List[int], load: List[int]) -> List[int]:
        busy = [] # min-heap
        free = list(range(k)) # min-heap 
        freq = [0]*k

        for i, (ta, tl) in enumerate(zip(arrival, load)): 
            while busy and busy[0][0] <= ta: 
                _, ii = heappop(busy)
                heappush(free, i + (ii - i) % k) # circularly relocate it
            if free: 
                ii = heappop(free) % k 
                freq[ii] += 1
                heappush(busy, (ta+tl, ii))

        mx = max(freq)
        return [i for i, x in enumerate(freq) if x == mx]
