# Problem: Spiral Matrix
# Approach: ⚡CLEAN CODE⚡| ✅✅BEATS 100%🍨| [C++/Java/Py3/JS]🗝️ EASY EXPLANATION🧊
# Source: https://leetcode.com/problems/spiral-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0054_SpiralMatrix_Approach3:
    def spiralOrder(self, matrix):
        res = []
        top, bottom = 0, len(matrix) - 1
        left, right = 0, len(matrix[0]) - 1

        while top <= bottom and left <= right:
            # Top row
            for i in range(left, right + 1):
                res.append(matrix[top][i])
            top += 1

            # Right column
            for i in range(top, bottom + 1):
                res.append(matrix[i][right])
            right -= 1

            if top <= bottom:
                # Bottom row
                for i in range(right, left - 1, -1):
                    res.append(matrix[bottom][i])
                bottom -= 1

            if left <= right:
                # Left column
                for i in range(bottom, top - 1, -1):
                    res.append(matrix[i][left])
                left += 1

        return res
