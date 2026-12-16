# Problem: Minimum Time to Break Locks I
# Approach: BFS + Bit Mask
# Source: https://leetcode.com/problems/minimum-time-to-break-locks-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class Solution3376_MinimumTimeToBreakLocksI_Approach2:
    def findMinimumTime(self, strength: List[int], k: int) -> int:
        n = len(strength)
        strength.sort()
        queue = deque()
        # mask, currentTime
        for i in range(n):
            mask = 1 << i
            queue.append((mask, strength[i]))            
        ans = float("inf")
        while queue:
            mask, currTime = queue.popleft()
            used = mask.bit_count()
            if used == n:
                ans = min(ans, currTime)
                continue
            multiplier = 1 + used * k
            for i in range(n):
                if not (mask & (1 << i)):
                    newTime = currTime + math.ceil(strength[i] / multiplier)
                    if newTime < ans:
                        queue.append((mask | (1 << i), newTime))
        return ans
