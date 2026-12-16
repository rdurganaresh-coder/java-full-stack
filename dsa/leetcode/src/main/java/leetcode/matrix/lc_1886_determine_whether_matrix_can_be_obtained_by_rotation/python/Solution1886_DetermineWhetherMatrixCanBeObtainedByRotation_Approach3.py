# Problem: Determine Whether Matrix Can Be Obtained By Rotation
# Approach: ✅ Transpose + Reverse Rows | Visualization 
# Source: https://leetcode.com/problems/determine-whether-matrix-can-be-obtained-by-rotation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach3:
    def findRotation(self, mat: List[List[int]], target: List[List[int]]) -> bool:
        for _ in range(4):
            if mat == target:
                return True
            # Rotate 90 degrees clockwise
            mat = [list(row) for row in zip(*mat[::-1])]
        return False
