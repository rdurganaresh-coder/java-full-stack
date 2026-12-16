# Problem: Find the Highest Altitude
# Approach: 3 Approaches (Simple, Medium, Optimal) + Time & Space Optimized Solutions
# Source: https://leetcode.com/problems/find-the-highest-altitude/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1732_FindTheHighestAltitude_Approach3:
    def largestAltitude(self, gain):
        n = len(gain)
        mx = 0

        for i in range(n + 1):
            alt = 0
            for j in range(i):
                alt += gain[j]
            mx = max(mx, alt)

        return mx
