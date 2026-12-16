# Problem: Self Crossing
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/self-crossing/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0335_SelfCrossing:
    def isSelfCrossing(self, distance: list[int]) -> bool:
        for i in range(3, len(distance)):
            #curr line crosses line 3 steps ahead
            if distance[i] >= distance[i - 2] and distance[i - 1] <= distance[i - 3]:
                return True
            #curr line meets line 4 steps ahead
            if i >= 4:
                if distance[i - 1] == distance[i - 3] and distance[i] + distance[i - 4] >= distance[i - 2]:
                    return True
            #curr line crosses line 5 steps ahead
            if i >= 5:
                if (distance[i - 2] > distance[i - 4] and
                    distance[i] >= distance[i - 2] - distance[i - 4] and
                    distance[i - 1] >= distance[i - 3] - distance[i - 5] and
                    distance[i - 1] <= distance[i - 3]):
                    return True
        return False
