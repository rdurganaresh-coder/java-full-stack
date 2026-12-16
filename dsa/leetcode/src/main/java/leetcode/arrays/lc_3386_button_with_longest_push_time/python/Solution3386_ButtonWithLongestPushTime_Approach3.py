# Problem: Button with Longest Push Time
# Approach: Most Optimal || O(n)
# Source: https://leetcode.com/problems/button-with-longest-push-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3386_ButtonWithLongestPushTime_Approach3:
    def buttonWithLongestTime(self, events):
        idx = events[0][0]
        pressTime = events[0][1]
        for i in range(1, len(events)):
            tempPressTime = events[i][1] - events[i-1][1]
            tempIdx = events[i][0]
            if tempPressTime > pressTime:
                pressTime = tempPressTime
                idx = tempIdx
            elif tempPressTime == pressTime:
                idx = min(idx, tempIdx)
        return idx
