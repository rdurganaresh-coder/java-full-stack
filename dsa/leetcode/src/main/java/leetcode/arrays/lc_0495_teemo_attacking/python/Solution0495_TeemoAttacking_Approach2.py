# Problem: Teemo Attacking
# Approach: ✨SUPER EASY FOR BEGINNERS 👏
# Source: https://leetcode.com/problems/teemo-attacking/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0495_TeemoAttacking_Approach2:
    def findPoisonedDuration(self, timeSeries: List[int], duration: int) -> int:

        if not timeSeries:
            return 0

        total = 0

        for i in range(len(timeSeries) - 1):
            diff = timeSeries[i + 1] - timeSeries[i]
            total += min(diff, duration)

        total += duration

        return total
