# Problem: Spiral Matrix
# Approach: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/spiral-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0054_SpiralMatrix_Approach2:
    def spiralOrder(self, matrix):
        top = 0
        bottom = len(matrix) - 1
        left = 0
        right = len(matrix[0]) - 1
        spiral = []

        while top <= bottom and left <= right:
            for i in range(left, right + 1):
                spiral.append(matrix[top][i])
            top += 1

            for j in range(top, bottom + 1):
                spiral.append(matrix[j][right])
            right -= 1

            if top <= bottom:
                for k in range(right, left - 1, -1):
                    spiral.append(matrix[bottom][k])
                bottom -= 1

            if left <= right:
                for l in range(bottom, top - 1, -1):
                    spiral.append(matrix[l][left])
                left += 1

        return spiral
