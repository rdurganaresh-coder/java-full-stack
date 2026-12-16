# Problem: The Employee That Worked on the Longest Task
# Approach: Python Elegant & Short | No indexes | 99.32% faster
# Source: https://leetcode.com/problems/the-employee-that-worked-on-the-longest-task/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2432_TheEmployeeThatWorkedOnTheLongestTask_Approach1:
    def hardestWorker(self, n: int, logs: list[list[int]]) -> int:
        best_id = best_time = 0
        start = 0

        for emp_id, end in logs:
            time = end - start

            if time > best_time or (time == best_time and best_id > emp_id):
                best_id = emp_id
                best_time = time

            start = end

        return best_id
