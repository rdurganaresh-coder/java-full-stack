# Problem: Special Positions in a Binary Matrix
# Approach: The Only-One Rule (Row[i]=1 & Col[j]=1) | Beats 100%
# Source: https://leetcode.com/problems/special-positions-in-a-binary-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1582_SpecialPositionsInABinaryMatrix_Approach3:
    def numSpecial(self, mat):
        m, n = len(mat), len(mat[0])
        row = [0] * m
        col = [0] * n

        for i in range(m):
            for j in range(n):
                if mat[i][j] == 1:
                    row[i] += 1
                    col[j] += 1

        return sum(
            mat[i][j] == 1 and row[i] == 1 and col[j] == 1
            for i in range(m)
            for j in range(n)
        )
