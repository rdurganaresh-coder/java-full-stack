# Problem: Matrix Diagonal Sum
# Approach: 🔥 Diagonal Sum of Matrix | Beats 100% 🚀
# Source: https://leetcode.com/problems/matrix-diagonal-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1572_MatrixDiagonalSum_Approach2:
    def diagonalSum(self, mat: List[List[int]]) -> int:
        n = len(mat)
        total = 0
        for i in range(n):
            total += mat[i][i] + mat[i][n - i - 1]
        if n % 2 == 1:
            total -= mat[n // 2][n // 2]
        return total
