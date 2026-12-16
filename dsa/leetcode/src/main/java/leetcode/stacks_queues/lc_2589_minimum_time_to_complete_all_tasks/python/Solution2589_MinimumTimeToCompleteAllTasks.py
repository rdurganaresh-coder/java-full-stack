# Problem: Minimum Time to Complete All Tasks
# Approach: Python Greedy | Explain in details, easy to understand
# Source: https://leetcode.com/problems/minimum-time-to-complete-all-tasks/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2589_MinimumTimeToCompleteAllTasks:
    def findMinimumTime(self, tasks: List[List[int]]) -> int:
        up_time = [0] * 2001
        tasks.sort(key=lambda t: t[1])
        for task in tasks:
            start, end, duration = task
            duration -= sum(up_time[start:end + 1])
            if duration <= 0:
                continue
            for t in range(end, start - 1, -1):
                if up_time[t] == 1:
                    continue
                up_time[t] = 1
                duration -= 1
                if duration == 0:
                    break
        return sum(up_time)
