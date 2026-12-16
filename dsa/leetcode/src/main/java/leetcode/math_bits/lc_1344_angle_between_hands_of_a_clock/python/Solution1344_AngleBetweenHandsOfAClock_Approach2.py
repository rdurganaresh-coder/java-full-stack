# Problem: Angle Between Hands of a Clock
# Approach: Simple Math | video solution availalbe
# Source: https://leetcode.com/problems/angle-between-hands-of-a-clock/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1344_AngleBetweenHandsOfAClock_Approach2:
    def angleClock(self, hour: int, minutes: int) -> float:
        minute_angle = 6.0 * minutes
        hour_angle = 30.0 * (hour % 12) + 0.5 * minutes

        diff = abs(hour_angle - minute_angle)

        return min(diff, 360.0 - diff)
