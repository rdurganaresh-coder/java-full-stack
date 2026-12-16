# Problem: Cells in a Range on an Excel Sheet
# Approach: 2194. Cells in a Range on an Excel Sheet, Time complexity: O(m * n), Space complexity: O(m * n)
# Source: https://leetcode.com/problems/cells-in-a-range-on-an-excel-sheet/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import re

class Solution2194_CellsInARangeOnAnExcelSheet:
    def cellsInRange(self, s):
        ret_val = []

        match = re.match('([A-Z])([0-9]+)\:([A-Z])([0-9]+)', s)
        print(match)
        if (match):
            col_1, row_1, col_2, row_2 = match.groups()
            row_1 = int(row_1)
            row_2 = int(row_2)
            for o in range(ord(col_1), ord(col_2) + 1):
                ret_val.extend([chr(o) + str(r) for r in range(row_1, row_2 + 1)])

        return ret_val
