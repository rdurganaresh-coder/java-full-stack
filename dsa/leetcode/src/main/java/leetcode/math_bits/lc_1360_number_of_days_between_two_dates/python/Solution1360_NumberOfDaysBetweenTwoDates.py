# Problem: Number of Days Between Two Dates
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/number-of-days-between-two-dates/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import datetime

class Solution1360_NumberOfDaysBetweenTwoDates:
    def daysBetweenDates(self, date1: str, date2: str) -> int:
        y1, m1, d1 = map(int, date1.split('-'))
        y2, m2, d2 = map(int, date2.split('-'))
        return abs((datetime.date(y1, m1, d1) - datetime.date(y2, m2, d2)).days)
