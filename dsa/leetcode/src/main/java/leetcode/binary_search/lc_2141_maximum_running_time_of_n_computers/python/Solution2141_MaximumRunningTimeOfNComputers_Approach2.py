# Problem: Maximum Running Time of N Computers
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-running-time-of-n-computers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2141_MaximumRunningTimeOfNComputers_Approach2:
    def maxRunTime(self, n: int, batteries: List[int]) -> int:
        left, right = 1, sum(batteries) // n

        while left < right:
            target = right - (right - left) // 2

            extra = 0
            for power in batteries:
                extra += min(power, target)

            if extra // n >= target:
                left = target
            else:
                right = target - 1

        return left
