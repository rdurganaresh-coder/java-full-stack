# Problem: Slowest Key
# Approach: Beats 100% || simple || 0ms solution...
# Source: https://leetcode.com/problems/slowest-key/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1629_SlowestKey:
    def slowestKey(self, releaseTimes: List[int], keysPressed: str) -> str:
        prev_time = 0
        max_time = 0
        slowest_key = ""

        for i in range(len(keysPressed)):
            current_time = releaseTimes[i] - prev_time
            if current_time > max_time or (current_time == max_time and keysPressed[i] > slowest_key):
                slowest_key = keysPressed[i]
                max_time = current_time
            prev_time = releaseTimes[i]

        return slowest_key
