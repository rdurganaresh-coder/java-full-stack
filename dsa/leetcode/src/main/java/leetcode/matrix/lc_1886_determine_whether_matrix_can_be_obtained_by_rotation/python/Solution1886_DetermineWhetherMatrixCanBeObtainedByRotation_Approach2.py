# Problem: Determine Whether Matrix Can Be Obtained By Rotation
# Approach: God is Great 286
# Source: https://leetcode.com/problems/determine-whether-matrix-can-be-obtained-by-rotation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2:
    def rotate(self, mat):
        n = len(mat)

        # transpose
        for i in range(n):
            for j in range(i, n):
                mat[i][j], mat[j][i] = mat[j][i], mat[i][j]

        # reverse rows
        for i in range(n):
            mat[i].reverse()

    def findRotation(self, mat, target):
        for _ in range(4):
            if mat == target:
                return True
            self.rotate(mat)
        return False
