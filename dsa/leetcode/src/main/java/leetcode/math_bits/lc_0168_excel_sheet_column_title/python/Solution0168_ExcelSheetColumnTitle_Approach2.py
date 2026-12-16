# Problem: Excel Sheet Column Title
# Approach: Video Solution
# Source: https://leetcode.com/problems/excel-sheet-column-title/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0168_ExcelSheetColumnTitle_Approach2:
    def convertToTitle(self, columnNumber: int) -> str:
        res = ""

        while columnNumber > 0:
            columnNumber -= 1
            res = chr((columnNumber % 26) + ord("A")) + res
            columnNumber //= 26

        return res
