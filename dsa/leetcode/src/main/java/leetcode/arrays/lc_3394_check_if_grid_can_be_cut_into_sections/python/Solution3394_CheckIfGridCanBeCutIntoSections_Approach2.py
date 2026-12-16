# Problem: Check if Grid can be Cut into Sections
# Approach: ✔️ Sorting | Python | C++ | Java | JS | C# | Go | Rust | Kotlin | Swift
# Source: https://leetcode.com/problems/check-if-grid-can-be-cut-into-sections/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3394_CheckIfGridCanBeCutIntoSections_Approach2:
    def checkValidCuts(self, n: int, rectangles: List[List[int]]) -> bool:
        def check(intervals):
            intervals.sort()

            sections = 0
            max_end = intervals[0][1]

            for start, end in intervals:
                if max_end <= start:
                    sections += 1
                max_end = max(max_end, end)

            return sections >= 2

        x_intervals = [[rect[0], rect[2]] for rect in rectangles]
        y_intervals = [[rect[1], rect[3]] for rect in rectangles]

        return check(x_intervals) or check(y_intervals)
