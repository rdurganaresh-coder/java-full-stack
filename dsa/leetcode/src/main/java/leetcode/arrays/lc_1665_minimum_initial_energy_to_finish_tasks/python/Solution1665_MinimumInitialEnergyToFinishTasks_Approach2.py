# Problem: Minimum Initial Energy to Finish Tasks
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-initial-energy-to-finish-tasks/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1665_MinimumInitialEnergyToFinishTasks_Approach2:
    def minimumEffort(self, tasks: List[List[int]]) -> int:
        tasks.sort(key=lambda x: x[1] - x[0], reverse=True)
        ans = 0
        remain = 0
        for task in tasks:
            if remain <= task[1]:
                ans += task[1] - remain
            remain = max(task[1] - task[0], remain - task[0])
        return ans
