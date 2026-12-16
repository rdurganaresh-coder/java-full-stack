# Problem: Count Cells in Overlapping Horizontal and Vertical Substrings
# Approach: Z-Algorithm
# Source: https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach3:
    # Z-Algorithm
    def getIndices(self , S , P):
        ZS = P + "#" + S
        N = len(ZS)

        Z = [0] * N
        L , R = 0 , 0
        for i in range(1 , N):
            if i < R:
                Z[i] = min(R - i , Z[i - L])
            while i + Z[i] < N and ZS[Z[i]] == ZS[i + Z[i]]:
                Z[i] += 1
            if i + Z[i] > R:
                R = i + Z[i]
                L = i

        indices = []
        for i in range(len(Z)):
            if Z[i] == len(P):
                indices.append(i - len(P) - 1)
        return indices

    def countCells(self , grid , pattern):
        N , M = len(grid) , len(grid[0])

        # flatten horizontally and vertically by wrapping
        H = []
        V = []
        for i in range(N):
            for j in range(M):
                H.append(grid[i][j])
        for j in range(M):
            for i in range(N):
                V.append(grid[i][j])

        # get Indices where the pattern matches;
        H_indices = self.getIndices("".join(H) , pattern)
        V_indices = self.getIndices("".join(V) , pattern)

        # use difference arrays to mark the cells optimally
        H_mark = [0] * (N * M + 2)
        V_mark = [0] * (N * M + 2)

        # marking horizontal ranges
        for index in H_indices:
            H_mark[index] += 1
            H_mark[index + len(pattern)] -= 1

        # marking vertical ranges
        for index in V_indices:
            V_mark[index] += 1
            V_mark[index + len(pattern)] -= 1

        # marking all the cells in horizontal and vertical ranges
        for i in range(1 , N * M):
            H_mark[i] += H_mark[i - 1]
            V_mark[i] += V_mark[i - 1]

        goodCells = 0

        # count cells covered by both
        for i in range(N):
            for j in range(M):
                Count_H_mark = H_mark[i * M + j]
                Count_V_mark = V_mark[j * N + i]
                if Count_H_mark > 0 and Count_V_mark > 0:
                    goodCells += 1

        return goodCells
