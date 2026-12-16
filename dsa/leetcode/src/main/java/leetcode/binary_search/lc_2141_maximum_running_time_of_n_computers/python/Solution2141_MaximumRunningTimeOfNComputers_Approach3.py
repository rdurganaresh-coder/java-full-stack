# Problem: Maximum Running Time of N Computers
# Approach: Binary search is good|11ms Beats 97.45%
# Source: https://leetcode.com/problems/maximum-running-time-of-n-computers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2141_MaximumRunningTimeOfNComputers_Approach3:
    def maxRunTime(self, n: int, batteries: List[int]) -> int:
        l, r, ans=min(batteries), sum(batteries)//n, 0
        while l<=r:
            mid=(l+r)>>1
            reserve=0
            for x in batteries: reserve+=min(x, mid)
            if reserve>=mid*n:
                ans=mid
                l=mid+1
            else:
                r=mid-1
        return ans
