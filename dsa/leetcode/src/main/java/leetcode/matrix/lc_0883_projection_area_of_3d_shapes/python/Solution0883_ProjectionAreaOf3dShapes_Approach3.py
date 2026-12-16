# Problem: Projection Area of 3D Shapes
# Approach: Projection
# Source: https://leetcode.com/problems/projection-area-of-3d-shapes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0883_ProjectionAreaOf3dShapes_Approach3:
    def projectionArea(self, grid: List[List[int]]) -> int:
        from_top = sum(v > 0 for row in grid for v in row)
        from_side = sum(max(row) for row in grid)
        from_front = sum(max(col) for col in zip(*grid))
        return from_top + from_side + from_front
