# Problem: Find the Number of Copy Arrays
# Approach: [Python, Java, C++] Elegant & Short | O(n) | Greedy
# Source: https://leetcode.com/problems/find-the-number-of-copy-arrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3468_FindTheNumberOfCopyArrays_Approach2:
    def countArrays(self, original: list[int], bounds: list[list[int]]) -> int:
        left, right = bounds[0]

        for i in range(1, len(original)):
            diff = original[i] - original[i - 1]

            left = max(left + diff, bounds[i][0])
            right = min(right + diff, bounds[i][1])

            if left > right:
                return 0

        return right - left + 1
