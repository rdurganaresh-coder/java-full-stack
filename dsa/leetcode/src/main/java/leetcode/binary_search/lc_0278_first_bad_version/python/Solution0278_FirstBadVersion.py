# Problem: First Bad Version
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/first-bad-version/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0278_FirstBadVersion:
    def firstBadVersion(self, n: int) -> int:
        l, r = 1, n
        while l < r:
            v = (l + r) // 2
            if isBadVersion(v):
                r = v
            else:
                l = v + 1
        return l
