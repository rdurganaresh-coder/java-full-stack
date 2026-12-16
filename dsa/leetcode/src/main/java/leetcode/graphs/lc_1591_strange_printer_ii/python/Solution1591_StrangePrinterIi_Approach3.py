# Problem: Strange Printer II
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/strange-printer-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque, defaultdict

class Solution1591_StrangePrinterIi_Approach3:
    def isPrintable(self, targetGrid: list[list[int]]) -> bool:
        m, n = len(targetGrid), len(targetGrid[0])
        minR, maxR = {}, {}
        minC, maxC = {}, {}
        colors = set()
        for i in range(m):
            for j in range(n):
                c = targetGrid[i][j]
                colors.add(c)
                if c not in minR:
                    minR[c], maxR[c] = i, i
                    minC[c], maxC[c] = j, j
                else:
                    minR[c], maxR[c] = min(minR[c], i), max(maxR[c], i)
                    minC[c], maxC[c] = min(minC[c], j), max(maxC[c], j)
        graph = defaultdict(set)
        degrees = {c: 0 for c in colors}
        for c in colors:
            for i in range(minR[c], maxR[c]+1):
                for j in range(minC[c], maxC[c]+1):
                    deg = targetGrid[i][j]
                    if deg != c and deg not in graph[c]:
                        graph[c].add(deg)
                        degrees[deg] += 1
        queue = deque([c for c in colors if degrees[c] == 0])
        seen = 0
        while queue:
            u = queue.popleft()
            seen += 1
            for v in graph[u]:
                degrees[v] -= 1
                if degrees[v] == 0:
                    queue.append(v)
        return seen == len(colors)
