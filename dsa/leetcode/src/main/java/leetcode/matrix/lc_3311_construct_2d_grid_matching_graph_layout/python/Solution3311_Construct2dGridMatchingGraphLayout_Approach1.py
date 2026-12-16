# Problem: Construct 2D Grid Matching Graph Layout
# Approach: Find the dimensions - BFS - solve a linear system of 2 equations
# Source: https://leetcode.com/problems/construct-2d-grid-matching-graph-layout/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3311_Construct2dGridMatchingGraphLayout_Approach1:
    def constructGridLayout(self, n: int, edges: List[List[int]]) -> List[List[int]]:
        def bfs(start):
            q=[start]
            d=[-1]*n
            d[start]=0
            for x in q:
                for vx in g[x]:
                    if d[vx] == -1:
                        q.append(vx)
                        d[vx] = d[x] + 1
            return d

        g=[[]for _ in range(n)]
        for e,a in edges:
            g[e].append(a)
            g[a].append(e)
        for e in range(n):
            if len(g[e])==1:
                M=[[0]*n]
                d=bfs(e)
                for i in range(n):
                    M[0][d[i]]=i
                return M

        for topleft in range(n):
            if len(g[topleft])==2:

                q=[topleft]
                d=[-1]*n
                d[topleft]=0

                for x in q:
                    if len(g[x])==2 and x != topleft:
                        h=d[x]+1
                        bottomleft=x
                        w=n//h
                        break
                    for v in g[x]:
                        if d[v] == -1:
                            d[v] = d[x] + 1
                            q.append(v)
                break

        o=[[0]*w for _ in range(h)]
        o[0][0]=topleft
        o[-1][0]=bottomleft
        d1=bfs(topleft)
        d2=bfs(bottomleft)
        for e in range(n):
            #d1[e]=i+j , d2[e]=j-i+h-1

            j=(d1[e]+d2[e]-h+1) >> 1
            i=d1[e] - j

            o[i][j]=e
        return o
