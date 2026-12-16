# Problem: Calculate Delayed Arrival Time
# Approach: Modulo 24 Clock Wrap | C++ Java Python JS
# Source: https://leetcode.com/problems/calculate-delayed-arrival-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2651_CalculateDelayedArrivalTime_Approach1:
    def findDelayedArrivalTime(self, arrivalTime: int, delayedTime: int) -> int:
        return (arrivalTime + delayedTime) % 24
