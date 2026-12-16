# Problem: Range Addition II
# Approach: 0 ms | Beats 100.00% | Effective Code Using Python
# Source: https://leetcode.com/problems/range-addition-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0598_RangeAdditionIi:
    def maxCount(self, m: int, n: int, ops: List[List[int]]) -> int:
        if not ops:
            return m * n
            exit()
        min_a = min(j[0] for j in ops)
        min_b = min(j[1] for j in ops)
        return min_a * min_b
