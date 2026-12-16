# Problem: Matrix Similarity After Cyclic Shifts
# Approach: beats 100% | simple simulation in optimized way  | video solution available
# Source: https://leetcode.com/problems/matrix-similarity-after-cyclic-shifts/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2946_MatrixSimilarityAfterCyclicShifts_Approach2:
    def areSimilar(self, mat, k):
        m, n = len(mat), len(mat[0])

        k %= n  # (reduce k<n)

        for i in range(m):
            for j in range(n):
                if i % 2 == 0:
                    # even row , left shift
                    if mat[i][j] != mat[i][(j + k) % n]:
                        return False
                else:
                    # odd row , right shift
                    if mat[i][j] != mat[i][(j - k) % n]:
                        return False

        return True
