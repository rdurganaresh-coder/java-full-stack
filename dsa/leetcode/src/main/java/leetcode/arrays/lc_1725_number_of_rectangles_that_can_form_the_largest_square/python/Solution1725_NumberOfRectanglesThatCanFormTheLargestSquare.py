# Problem: Number Of Rectangles That Can Form The Largest Square
# Approach: Two Lines
# Source: https://leetcode.com/problems/number-of-rectangles-that-can-form-the-largest-square/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1725_NumberOfRectanglesThatCanFormTheLargestSquare:
    def countGoodRectangles(self, rectangles: List[Tuple[int, int]]) -> int:
        max_len = max(min(rec) for rec in rectangles)
        return sum(int(min(rec) == max_len) for rec in rectangles)
