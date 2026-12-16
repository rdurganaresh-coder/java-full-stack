# Problem: Minimum Number of Seconds to Make Mountain Height Zero
# Approach: 🚀 2 Clean Approaches: Priority Queue (Easy) + Binary Search (Optimal) | C++ Java Python
# Source: https://leetcode.com/problems/minimum-number-of-seconds-to-make-mountain-height-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq

class Solution3296_MinimumNumberOfSecondsToMakeMountainHeightZero_Approach2:
    def minNumberOfSeconds(self, h, t):
        pq = []

        for i in range(len(t)):
            heapq.heappush(pq, (t[i], i, 1))

        res = 0

        while h > 0:
            tm, idx, x = heapq.heappop(pq)

            res = tm
            h -= 1

            if h > 0:
                nx = x + 1
                nt = t[idx] * (nx * (nx + 1) // 2)
                heapq.heappush(pq, (nt, idx, nx))

        return res
