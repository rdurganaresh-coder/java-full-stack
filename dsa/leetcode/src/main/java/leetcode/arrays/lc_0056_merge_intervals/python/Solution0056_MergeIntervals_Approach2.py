# Problem: Merge Intervals
# Approach: [Beats 97.95% 🔥] | Beginner Friendly Explanation🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/merge-intervals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0056_MergeIntervals_Approach2:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        intervals.sort()  # Sort by start time
        merged = []
        prev = intervals[0]

        for i in range(1, len(intervals)):
            if intervals[i][0] <= prev[1]:  # Overlap
                prev[1] = max(prev[1], intervals[i][1])  # Merge
            else:
                merged.append(prev)
                prev = intervals[i]

        merged.append(prev)
        return merged
