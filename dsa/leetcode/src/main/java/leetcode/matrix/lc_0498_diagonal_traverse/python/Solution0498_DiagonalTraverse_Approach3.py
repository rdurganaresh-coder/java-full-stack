# Problem: Diagonal Traverse
# Approach: Diagonal Traverse | 100% Beat | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS
# Source: https://leetcode.com/problems/diagonal-traverse/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0498_DiagonalTraverse_Approach3:
    def findDiagonalOrder(self, matrix: List[List[int]]) -> List[int]:
        if not matrix or not matrix[0]:
            return []

        m, n = len(matrix), len(matrix[0])
        result = []
        row = col = 0

        for _ in range(m * n):
            result.append(matrix[row][col])

            if (row + col) % 2 == 0:
                if col == n - 1:
                    row += 1
                elif row == 0:
                    col += 1
                else:
                    row -= 1
                    col += 1
            else:
                if row == m - 1:
                    col += 1
                elif col == 0:
                    row += 1
                else:
                    row += 1
                    col -= 1

        return result
