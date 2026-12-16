# Problem: Count Days Without Meetings
# Approach: Greedy || Merge Intervals
# Source: https://leetcode.com/problems/count-days-without-meetings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3169_CountDaysWithoutMeetings_Approach3:
    def countDays(self, days: int, meetings: List[List[int]]) -> int:
        meetings.sort(key=lambda x: x[0])
        count = meetings[0][0] - 1
        n = len(meetings)
        for i in range(1, n):
            if meetings[i][0] <= meetings[i - 1][1]:
                if meetings[i][1] < meetings[i - 1][1]:
                    meetings[i][1] = meetings[i - 1][1]
            else:
                dy = meetings[i][0] - meetings[i - 1][1]
                count += dy - 1
        count += days - meetings[n - 1][1]
        return count
