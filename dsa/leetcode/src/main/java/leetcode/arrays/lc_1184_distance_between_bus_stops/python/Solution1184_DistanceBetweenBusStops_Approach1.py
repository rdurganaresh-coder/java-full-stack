# Problem: Distance Between Bus Stops
# Approach: python3
# Source: https://leetcode.com/problems/distance-between-bus-stops/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1184_DistanceBetweenBusStops_Approach1:
    def distanceBetweenBusStops(self, distance: List[int], start: int, destination: int) -> int:
        if destination<start:
            start,destination=destination,start
        return min(sum(distance[start:destination]),sum(distance)-sum(distance[start:destination]))
