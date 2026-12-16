# Problem: Find the Maximum Number of Fruits Collected
# Approach: Recursion To Memoisation Smooth Transition, NO GPT + Diagram Matrix Explained || Easy Code
# Source: https://leetcode.com/problems/find-the-maximum-number-of-fruits-collected/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3363_FindTheMaximumNumberOfFruitsCollected_Approach2:
    def maxCollectedFruits(self, mat: List[List[int]]) -> int:
        self.n = len(mat)

        # row = i, col = j
        def dfs3(row, col):
            if row < 0 or col < 0 or row >= self.n or col >= self.n:
                return 0

            val = mat[row][col]
            res = 0

            if row == col:
                res = max(res, dfs3(row + 1, col + 1))
            elif row - 1 == col:
                res = max(res, dfs3(row + 1, col + 1))
                res = max(res, dfs3(row, col + 1))
            else:
                res = max(res, dfs3(row + 1, col + 1))
                res = max(res, dfs3(row, col + 1))
                res = max(res, dfs3(row - 1, col + 1))

            return val + res

        def dfs2(row, col):
            if row < 0 or col < 0 or row >= self.n or col >= self.n:
                return 0

            val = mat[row][col]
            res = 0

            if row == col:
                res = max(res, dfs2(row + 1, col + 1))
            elif row == col - 1:
                res = max(res, dfs2(row + 1, col + 1))
                res = max(res, dfs2(row + 1, col))
            else:
                res = max(res, dfs2(row + 1, col + 1))
                res = max(res, dfs2(row + 1, col))
                res = max(res, dfs2(row + 1, col - 1))

            return val + res

        total = 0

        # child - 1
        # he will eat all diagonal fruits, so set them to 0 
        for i in range(self.n):
            total += mat[i][i]
            mat[i][i] = 0

        # child - 2
        total += dfs3(self.n - 1, 0)
        # child - 3
        total += dfs2(0, self.n - 1)

        return total
