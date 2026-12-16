# Problem: Minimum Number of Pushes to Type Word I
# Approach:  Bit Manipulation + Math || Greedy || Beats 100%
# Source: https://leetcode.com/problems/minimum-number-of-pushes-to-type-word-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3014_MinimumNumberOfPushesToTypeWordI_Approach3:
    def minimumPushes(self, A: str) -> int:
        q, r = divmod(len(A), 8)
        return ((q << 2) + r) * (q + 1)
