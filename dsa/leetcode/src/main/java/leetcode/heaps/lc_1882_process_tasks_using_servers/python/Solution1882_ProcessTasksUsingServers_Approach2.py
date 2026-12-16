# Problem: Process Tasks Using Servers
# Approach: ✅ Two Heaps of Servers | Beats 100%
# Source: https://leetcode.com/problems/process-tasks-using-servers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1882_ProcessTasksUsingServers_Approach2:
    def assignTasks(self, servers: list[int], tasks: list[int]) -> list[int]:
        free = [(w, i) for i, w in enumerate(servers)]
        heapify(free)

        ans, busy = [], []  # busy: (second it frees up, weight, index)
        for s, t in enumerate(tasks):
            while busy and busy[0][0] <= s:  # done by second s
                heappush(free, heappop(busy)[1:])
            start, w, i = (s, *heappop(free)) if free else heappop(busy)  # none free: the first to finish takes it
            heappush(busy, (start + t, w, i))
            ans.append(i)

        return ans
