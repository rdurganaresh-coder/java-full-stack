# Problem: Process Tasks Using Servers
# Approach: God is Great 517
# Source: https://leetcode.com/problems/process-tasks-using-servers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1882_ProcessTasksUsingServers_Approach3:
    def assignTasks(self, servers: List[int], tasks: List[int]) -> List[int]:

        n, ans, busy_servers = len(servers), [], []
        free_servers = list(zip(servers, range(n)))
        heapify(free_servers)

        for time, task in enumerate(tasks):

            while busy_servers:
                sec, wgt, idx = busy_servers[0]
                if sec != time: break

                heappush(free_servers, (wgt, idx))
                heappop(busy_servers)

            if free_servers == []:
                sec, wgt, idx = heappop(busy_servers)
                heappush(busy_servers, (sec + task, wgt, idx))

            else:
                wgt, idx = heappop(free_servers)
                heappush(busy_servers, (time + task, wgt, idx))

            ans.append(idx)

        return ans
