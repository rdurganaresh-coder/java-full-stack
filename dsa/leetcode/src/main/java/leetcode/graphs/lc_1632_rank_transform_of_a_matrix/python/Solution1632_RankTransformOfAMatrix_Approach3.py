# Problem: Rank Transform of a Matrix
# Approach: Python Union Find + Sort on groups
# Source: https://leetcode.com/problems/rank-transform-of-a-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1632_RankTransformOfAMatrix_Approach3:
    def matrixRankTransform(self, matrix: List[List[int]]) -> List[List[int]]:
        import heapq
        import math
        M = len(matrix)
        N = len(matrix[0])

        answer = [[-1 for _ in range(N)] for _ in range(M)]

        groups = [[(i, j, 1) for j in range(N)] for i in range(M)]
        def find(i, j):
            if groups[i][j][0] == i and groups[i][j][1] == j: return (i, j)
            else:
                g = find(groups[i][j][0], groups[i][j][1])
                groups[i][j] = (g[0], g[1], groups[i][j][2])
                return g

        def union(i1, j1, i2, j2):
            g1 = find(i1, j1)
            g2 = find(i2, j2)
            if groups[g1[0]][g1[1]][2] > groups[g2[0]][g2[1]][2]:
                groups[g2[0]][g2[1]] = (g1[0], g1[1], groups[g2[0]][g2[1]][2])
                groups[g1[0]][g1[1]] = (g1[0], g1[1], groups[g1[0]][g1[1]][2] + groups[g2[0]][g2[1]][2])
            else:
                groups[g1[0]][g1[1]] = (g2[0], g2[1], groups[g1[0]][g1[1]][2])
                groups[g2[0]][g2[1]] = (g2[0], g2[1], groups[g1[0]][g1[1]][2] + groups[g2[0]][g2[1]][2])


        value2col = [dict() for _ in range(N)]
        value2row = [dict() for _ in range(M)]
        for i in range(M):
            for j in range(N):
                v = matrix[i][j]
                if v not in value2col[j]:
                    value2col[j][v] = [(i, j)]
                else: value2col[j][v].append((i, j))
                if v not in value2row[i]:
                    value2row[i][v] = [(i, j)]
                else: value2row[i][v].append((i, j))

        for i in range(M):
            for k, l in value2row[i].items():
                first = l[0]
                for index in range(1, len(l)):
                    union(first[0], first[1], l[index][0], l[index][1])

        for j in range(N):
            for k, l in value2col[j].items():
                first = l[0]
                for index in range(1, len(l)):
                    union(first[0], first[1], l[index][0], l[index][1])

        groups2indices = dict()
        for i in range(M):
            for j in range(N):
                g = find(i, j)
                if g not in groups2indices:
                    groups2indices[g] = [(i, j)]
                else:
                    groups2indices[g].append((i, j))

        heap = []
        for g, l in groups2indices.items():
            heap.append((matrix[l[0][0]][l[0][1]], g))
        heapq.heapify(heap)

        row_level = [0 for _ in range(M)]
        col_level = [0 for _ in range(N)]

        while heap:
            v, g = heapq.heappop(heap)
            level = 1
            for i, j in groups2indices[g]:
                level = max(level, max(row_level[i], col_level[j]) + 1)

            for i, j in groups2indices[g]:
                row_level[i] = level
                col_level[j] = level
                answer[i][j] = level
        return answer
