# Problem: Partitioning Into Minimum Number Of Deci-Binary Numbers
# Approach: ⚡ Simpler Than You Think - Greedy Insight That Beats 100%
# Source: https://leetcode.com/problems/partitioning-into-minimum-number-of-deci-binary-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach1:
    def minPartitions(self, n: str) -> int:
        return int(max(n))
