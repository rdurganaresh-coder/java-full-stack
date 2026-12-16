# Problem: Rank Transform of a Matrix
# Approach: Python3. Using Sorting + DFS. 
# Source: https://leetcode.com/problems/rank-transform-of-a-matrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1632_RankTransformOfAMatrix_Approach2:
    def matrixRankTransform(self, x: List[List[int]]) -> List[List[int]]:

        def f(i,j):
            if res[i][j] != 0: return            

            nonlocal ma
            res[i][j] = ma

            if i not in row_visited:
                row_visited.add(i)
                for e in row_val[i][x[i][j]]:
                    f(i,e)

            if j not in col_visited:
                col_visited.add(j)
                for d in col_val[j][x[i][j]]:
                    f(d,j)


        m, n = len(x), len(x[0])

        res = [[0 for i in range(n)] for j in range(m)]

        row = [0]*m
        col = [0]*n

        row_val = [defaultdict(list) for i in range(m)]
        col_val = [defaultdict(list) for i in range(n)]


        q = defaultdict(list)

        for i in range(m):
            for j in range(n):
                q[x[i][j]].append((i,j))
                row_val[i][x[i][j]].append(j)
                col_val[j][x[i][j]].append(i)


        for val in sorted(q.keys()):




            z = defaultdict(list)

            for i,j in q[val]:
                ma = max(row[i], col[j])+1
                z[ma].append((i,j))

            row_visited = set()
            col_visited = set()

            for ma in sorted(z.keys(), reverse = True):
                for i,j in z[ma]:
                    f(i,j)

            for i,j in q[val]:
                row[i] = max(row[i], res[i][j])
                col[j] = max(col[j], res[i][j])

        return res
