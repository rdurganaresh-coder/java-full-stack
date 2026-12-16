# Problem: Matrix Similarity After Cyclic Shifts
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/matrix-similarity-after-cyclic-shifts/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2946_MatrixSimilarityAfterCyclicShifts_Approach1:
    def areSimilar(self, mat: List[List[int]], k: int) -> bool:
        m, n = len(mat), len(mat[0])
        k %= n

        for i in range(m):
            for j in range(n):
                if mat[i][j] != mat[i][(j + k) % n]:
                    return False
        return True
