# Problem: Button with Longest Push Time
# Approach: Go and Python3 EXPLAINED
# Source: https://leetcode.com/problems/button-with-longest-push-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3386_ButtonWithLongestPushTime_Approach2:
    def buttonWithLongestTime(self, events: List[List[int]]) -> int:

        res = [0, 0]
        prev = 0

        for i, t in events:
            curr_time = t - prev
            if curr_time > res[1] or (curr_time == res[1] and i < res[0]):
                res = [i, curr_time]
            prev = t

        return res[0]
