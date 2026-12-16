# Problem: Distance Between Bus Stops
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/distance-between-bus-stops/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1184_DistanceBetweenBusStops_Approach2:
    def distanceBetweenBusStops(self, distance: list[int], start: int, destination: int) -> int:
        if start > destination:
            start, destination = destination, start
        clockwise = sum(distance[start:destination])
        total = sum(distance)
        return min(clockwise, total - clockwise)
