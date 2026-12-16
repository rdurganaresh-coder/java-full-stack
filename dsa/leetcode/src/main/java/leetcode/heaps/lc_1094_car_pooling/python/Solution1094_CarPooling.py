# Problem: Car Pooling
# Approach: 🎯 The MAANG Interview Approach: Prefix Sum | Sorting & Simulation
# Source: https://leetcode.com/problems/car-pooling/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq

class Solution1094_CarPooling:
    def carPooling(self, trips: List[List[int]], capacity: int) -> bool:
        trips.sort(key=lambda t: (t[1], -t[2]))

        curr = 0
        heap = []

        for numPassengers, start, end in trips:
            while heap and heap[0][0] <= start:
                endTime, count = heapq.heappop(heap)
                curr -= count

            curr += numPassengers
            if curr > capacity:
                return False
            heapq.heappush(heap, (end, numPassengers))

        return True
