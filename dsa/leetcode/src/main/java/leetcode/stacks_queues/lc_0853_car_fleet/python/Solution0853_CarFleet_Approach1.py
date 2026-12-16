# Problem: Car Fleet
# Approach: 【Video】Simple calculation
# Source: https://leetcode.com/problems/car-fleet/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0853_CarFleet_Approach1:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        cars = [[p,s] for p, s in zip(position, speed)]
        st = []

        for p, s in sorted(cars)[::-1]:
            time_taken = (target - p) / s
            if not st or time_taken > st[-1]:
                st.append(time_taken)

        return len(st)
