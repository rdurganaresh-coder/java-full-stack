# Problem: Reconstruct a 2-Row Binary Matrix
# Approach: 1 ms Beats 84.62%|| with INDIAN tAdka || [cpp/java/py] --code
# Source: https://leetcode.com/problems/reconstruct-a-2-row-binary-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1253_ReconstructA2RowBinaryMatrix_Approach2:
    def reconstructMatrix(self, upper, lower, colsum):
        n = len(colsum)
        res = [[0]*n for _ in range(2)]

        if sum(colsum) != upper + lower:
            return []

        for i in range(n):
            if colsum[i] == 2:
                res[0][i] = res[1][i] = 1
                upper -= 1
                lower -= 1

        for i in range(n):
            if colsum[i] == 1:
                if upper > 0:
                    res[0][i] = 1
                    upper -= 1
                else:
                    res[1][i] = 1
                    lower -= 1

        return res if upper == 0 and lower == 0 else []
