# Problem: Matrix Similarity After Cyclic Shifts
# Approach: Visualization |  Modulo Arithmetic 
# Source: https://leetcode.com/problems/matrix-similarity-after-cyclic-shifts/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2946_MatrixSimilarityAfterCyclicShifts_Approach3:
    def areSimilar(self, mat: List[List[int]], k: int) -> bool:
        n = len(mat[0])
        shift = k % n
        if shift == 0:
            return True

        for i, row in enumerate(mat):
            for j in range(n):
                if i % 2 == 0:
                    if row[j] != row[(j + shift) % n]:
                        return False
                else:
                    if row[j] != row[(j + n - shift) % n]:
                        return False
        return True
