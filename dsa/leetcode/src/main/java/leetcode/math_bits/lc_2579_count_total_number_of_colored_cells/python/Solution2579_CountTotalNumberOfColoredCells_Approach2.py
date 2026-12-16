# Problem: Count Total Number of Colored Cells
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/count-total-number-of-colored-cells/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2579_CountTotalNumberOfColoredCells_Approach2:
    def coloredCells(self, n: int) -> int:
        return 1 + n * (n - 1) * 2
