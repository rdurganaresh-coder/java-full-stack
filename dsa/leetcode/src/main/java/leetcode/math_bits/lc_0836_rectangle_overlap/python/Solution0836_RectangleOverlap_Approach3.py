# Problem: Rectangle Overlap
# Approach: Rectangle Overlap | Geometry | SAT | Simple Explanation | Beats 100%
# Source: https://leetcode.com/problems/rectangle-overlap/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0836_RectangleOverlap_Approach3:
    def isRectangleOverlap(self, *A) -> bool:
        (x1, y1, x2, y2), (X1, Y1, X2, Y2) = A
        return x1 < X2 and X1 < x2 and y1 < Y2 and Y1 < y2
