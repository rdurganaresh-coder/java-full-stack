# Problem: Find Valid Matrix Given Row and Column Sums
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/find-valid-matrix-given-row-and-column-sums/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1605_FindValidMatrixGivenRowAndColumnSums_Approach2:
    def restoreMatrix(self, rowSum, colSum):
        N = len(rowSum)
        M = len(colSum)

        orig_matrix = [[0] * M for _ in range(N)]
        for i in range(N):
            for j in range(M):
                orig_matrix[i][j] = min(rowSum[i], colSum[j])

                rowSum[i] -= orig_matrix[i][j]
                colSum[j] -= orig_matrix[i][j]

        return orig_matrix
