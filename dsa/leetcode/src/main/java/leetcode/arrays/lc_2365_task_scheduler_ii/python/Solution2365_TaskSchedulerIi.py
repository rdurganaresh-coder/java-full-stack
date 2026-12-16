# Problem: Task Scheduler II
# Approach: Easy Peasy solution | Beginner | Must have a look | Python
# Source: https://leetcode.com/problems/task-scheduler-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict
class Solution2365_TaskSchedulerIi:
    def taskSchedulerII(self, tasks: List[int], n: int) -> int:
        i=0
        time = 0
        mp = defaultdict(int)
        while i<len(tasks):
            # if len(mp)==0 or ans>=mp[tasks[i]] or tasks[i] not in mp:
            #     mp[tasks[i]]=ans+n+1
            #     i+=1
            # ans+=1
            if tasks[i] in mp and time<mp[tasks[i]]:
                time = mp[tasks[i]]
            time+=1
            mp[tasks[i]] = time+n
            i+=1
        return time
