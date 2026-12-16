# Problem: Calculate Delayed Arrival Time
# Approach: 2651.Calculate Delayed Arrival Time, Time complexity: O(1), Space complexity: O(1)
# Source: https://leetcode.com/problems/calculate-delayed-arrival-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2651_CalculateDelayedArrivalTime_Approach3:
    def findDelayedArrivalTime(self, arrivalTime: int, delayedTime: int) -> int:
        return(arrivalTime+delayedTime)%24;
