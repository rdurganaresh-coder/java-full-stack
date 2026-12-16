# Problem: Count Negative Numbers in a Sorted Matrix
# Approach: Python 3   ||   2 lines,  binary search   ||   T/S: 99% / 95%
# Source: https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1351_CountNegativeNumbersInASortedMatrix:
    def countNegatives(self, grid: List[List[int]]) -> int:

        bin = lambda y: bisect_right(y, .5, key = lambda x: -x)
        return len(grid)*len(grid[0])- sum(map(bin, grid))
