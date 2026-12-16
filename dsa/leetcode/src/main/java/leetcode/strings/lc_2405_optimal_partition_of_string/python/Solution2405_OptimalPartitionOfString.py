# Problem: Optimal Partition of String
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/optimal-partition-of-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2405_OptimalPartitionOfString:
    def partitionString(self, s: str) -> int:
        c=0
        res=set()
        for i in s:
            if i in res:
                c=c+1
                res=set()
            res.add(i)
        return c+1
