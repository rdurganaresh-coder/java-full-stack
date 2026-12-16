# Problem: The Employee That Worked on the Longest Task
# Approach: Simple Math
# Source: https://leetcode.com/problems/the-employee-that-worked-on-the-longest-task/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach3:
    def hardestWorker(self, _: int, logs: List[List[int]]) -> int:
        res = logs[0]  # [id, duration]
        for i in range(1, len(logs)):
            d = logs[i][1] - logs[i - 1][1]
            if d > res[1] or d == res[1] and logs[i][0] < res[0]:
                res = [logs[i][0], d]
        return res[0]
