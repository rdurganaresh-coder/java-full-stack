# Problem: Count Total Number of Colored Cells
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-total-number-of-colored-cells/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2579_CountTotalNumberOfColoredCells_Approach1:
    def coloredCells(self, n: int) -> int:
        num_blue_cells = 1
        addend = 4

        # Iterate n - 1 times
        while n - 1:

            # Add and update current multiple of 4
            num_blue_cells += addend
            addend += 4
            n -= 1

        return num_blue_cells
