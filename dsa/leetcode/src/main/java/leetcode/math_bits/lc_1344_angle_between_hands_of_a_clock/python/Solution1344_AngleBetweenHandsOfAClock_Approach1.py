# Problem: Angle Between Hands of a Clock
# Approach: Trigonometry | Modular Time Approach | Beats 100%
# Source: https://leetcode.com/problems/angle-between-hands-of-a-clock/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1344_AngleBetweenHandsOfAClock_Approach1:
    def angleClock(self, hour: int, minutes: int) -> float:
        x = hour + minutes / 60
        diff = (11 * x) % 12
        return min(diff, 12 - diff) * 30
