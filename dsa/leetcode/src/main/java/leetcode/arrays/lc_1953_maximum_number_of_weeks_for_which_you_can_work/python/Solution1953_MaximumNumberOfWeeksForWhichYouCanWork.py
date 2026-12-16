# Problem: Maximum Number of Weeks for Which You Can Work
# Approach: Easiest LeetCode Medium - O(n)
# Source: https://leetcode.com/problems/maximum-number-of-weeks-for-which-you-can-work/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1953_MaximumNumberOfWeeksForWhichYouCanWork:
    def numberOfWeeks(self, m: List[int]) -> int:
        s=sum(m)-max(m)
        x=min(s+1,max(m))
        return x+s
