# Problem: Reconstruct a 2-Row Binary Matrix
# Approach: python3
# Source: https://leetcode.com/problems/reconstruct-a-2-row-binary-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1253_ReconstructA2RowBinaryMatrix_Approach1:
    def reconstructMatrix(self, upper: int, lower: int, colsum: List[int]) -> List[List[int]]:
        if upper + lower != sum(colsum):
            return []
        n = len(colsum)
        res = [[0] * n for _ in range(2)]

        for i in range(n):
            if colsum[i] == 2:
                res[0][i] = 1
                res[1][i] = 1
                upper -= 1
                lower -= 1
            elif colsum[i] == 1:
                if upper > lower:
                    res[0][i] = 1
                    upper -= 1
                else:
                    res[1][i] = 1
                    lower -= 1

        return res if lower == 0 and upper == 0 else []
