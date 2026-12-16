# Problem: Excel Sheet Column Title
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/excel-sheet-column-title/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0168_ExcelSheetColumnTitle_Approach1:
    def convertToTitle(self, columnNumber: int) -> str:
        ans = ""
        while columnNumber > 0:
            columnNumber -= 1
            # Get the last character and append it at the end of string.
            ans += chr(columnNumber % 26 + ord("A"))
            columnNumber //= 26

        # Reverse it, as we appended characters in reverse order.
        return ans[::-1]
