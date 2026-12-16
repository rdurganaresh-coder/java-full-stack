# Problem: Minimum Initial Energy to Finish Tasks
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-initial-energy-to-finish-tasks/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1665_MinimumInitialEnergyToFinishTasks_Approach1:
    def minimumEffort(self, tasks: List[List[int]]) -> int:
        tasks.sort(key=lambda x: x[1] - x[0])
        ans = 0
        for task in tasks:
            ans = max(ans + task[0], task[1])
        return ans
