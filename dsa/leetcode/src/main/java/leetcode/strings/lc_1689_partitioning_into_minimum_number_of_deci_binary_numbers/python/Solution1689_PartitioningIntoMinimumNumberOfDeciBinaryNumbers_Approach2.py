# Problem: Partitioning Into Minimum Number Of Deci-Binary Numbers
# Approach: Single loop->1 liner|beats 100%
# Source: https://leetcode.com/problems/partitioning-into-minimum-number-of-deci-binary-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1689_PartitioningIntoMinimumNumberOfDeciBinaryNumbers_Approach2:
    def minPartitions(self, n: str) -> int:
        return ord(max(x for x in n))-ord('0')
