# Problem: Minimum Processing Time
# Approach: Python Easiest Solution ✅✅
# Source: https://leetcode.com/problems/minimum-processing-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2895_MinimumProcessingTime:
    def minProcessingTime(self, processorTime: List[int], tasks: List[int]) -> int:
        processorTime.sort()
        tasks.sort(reverse=True)
        l=r=0
        res=0
        for i in processorTime:
            r=l+4
            res=max(res,i+max(tasks[l:r]))
            l=r

        return res
