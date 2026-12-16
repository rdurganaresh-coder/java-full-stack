# Problem: Maximize Distance to Closest Person
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/maximize-distance-to-closest-person/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0849_MaximizeDistanceToClosestPerson_Approach3(object):
    def maxDistToClosest(self, seats):
        ans = seats.index(1)
        seats.reverse()
        ans = max(ans,seats.index(1))
        for seat, group in itertools.groupby(seats):
            if not seat:
                K = len(list(group))
                ans = max(ans, (K+1)/2)

        return ans
