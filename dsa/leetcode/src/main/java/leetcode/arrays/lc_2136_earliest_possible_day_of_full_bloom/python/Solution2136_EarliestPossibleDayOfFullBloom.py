# Problem: Earliest Possible Day of Full Bloom
# Approach: ✅ Sort by grow time | One Liner
# Source: https://leetcode.com/problems/earliest-possible-day-of-full-bloom/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2136_EarliestPossibleDayOfFullBloom:
    def earliestFullBloom(self, plantTime: List[int], growTime: List[int]) -> int:
        plant_finish = grow_finish = 0
        for grow, plant in sorted(zip(growTime, plantTime), reverse=True):
            plant_finish += plant
            grow_finish = max(grow_finish, plant_finish + grow)

        return grow_finish
