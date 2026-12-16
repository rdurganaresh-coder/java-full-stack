# Problem: Car Fleet
# Approach: Easy Left-to-Right Monotonic Stack (Reverse of the Standard Solution) | O(n log n)
# Source: https://leetcode.com/problems/car-fleet/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0853_CarFleet_Approach2:
    def carFleet(self, target: int, position: List[int], speed: List[int]) -> int:
        cars = sorted(zip(position, speed))
        stack = []

        for pos, spd in cars:
            time = (target - pos) / spd

            while stack and stack[-1] <= time:
                stack.pop()

            stack.append(time)

        return len(stack)
