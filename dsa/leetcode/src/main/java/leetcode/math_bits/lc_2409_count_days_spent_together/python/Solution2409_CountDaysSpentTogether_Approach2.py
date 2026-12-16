# Problem: Count Days Spent Together
# Approach: ✅ min(leave) - max(arrive) + 1 | Day of the Year | Pure O(1) | 3 Lines
# Source: https://leetcode.com/problems/count-days-spent-together/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2409_CountDaysSpentTogether_Approach2:
    def countDaysTogether(self, arriveAlice: str, leaveAlice: str, arriveBob: str, leaveBob: str) -> int:
        before = [0, *accumulate([31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30])]  # days in the year before each month
        day = lambda mmdd: before[int(mmdd[:2]) - 1] + int(mmdd[3:])  # "MM-DD" -> day of the year, 1..365
        return max(0, day(min(leaveAlice, leaveBob)) - day(max(arriveAlice, arriveBob)) + 1)  # "MM-DD" strings sort like dates
