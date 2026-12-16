# Problem: Matrix Cells in Distance Order
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/matrix-cells-in-distance-order/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1030_MatrixCellsInDistanceOrder:
    def allCellsDistOrder(self, m: int, n: int, i: int, j: int) -> List[List[int]]:
        return sorted(product(range(m),range(n)),key=lambda p:abs(p[0]-i)+abs(p[1]-j))
