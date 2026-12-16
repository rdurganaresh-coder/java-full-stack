# Problem: Bricks Falling When Hit
# Approach: Fast and Simple Python Union Find Solution 
# Source: https://leetcode.com/problems/bricks-falling-when-hit/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0803_BricksFallingWhenHit_Approach3:
    def hitBricks(self, grid: List[List[int]], hits: List[List[int]]) -> List[int]:

        m,n = len(grid), len(grid[0])
        roof = m * n
        parent = [ i for i in range(roof + 1)]
        size = [1] * (roof + 1)
        # setting size to large number, so that all nodes have roof as parent
        size[roof] = int(1e7)

        def index(i,j): return i * n + j

        def union(x,y):

            par_x = find(x)
            par_y = find(y)

            if par_x == par_y: return
            if size[par_x] > size[par_y]:
                parent[par_y] = par_x
                size[par_x] += size[par_y]
            else:
                parent[par_x] = par_y
                size[par_y] += size[par_x]

        def find(x):
            if x != parent[x]:
                parent[x] = find(parent[x])
            return parent[x]

        # using union find to keep track of connected components
        # setting roof as the parent for all nodes 
        # create a copy of grid where all erasures are applied
        # then do the hits in reverse and see which components connect back
        # by keeping track of size before and after unioning with its 4 neighbours if they exist
        # the size difference is number of blocks that will drop when that erasure is applied
        gridCopy = [r[:] for r in grid]
        for (i,j) in hits:
            gridCopy[i][j] -= 1

        for i in range(m):
            for j in range(n):
                # do not apply for empty nodes
                if gridCopy[i][j] <= 0: continue

                ind = index(i,j)
                # if node in first row, connect to roof
                # this is to make it easy to code
                # so that only roof needs to be tracked, else all top row 
                # elements need to be tracked for size change
                if i == 0:
                    union(ind, roof)

                # only unioning with the left and top to avoid duplicate work
                # only left and top elements will be unioned before since we are going row wise down
                for r,c in ((0,-1), (-1,0)):
                    di,dj = i+r, j+c
                    if 0 <= di < m and 0 <= dj < n and gridCopy[di][dj] == 1:
                        union(index(di,dj), ind)

        res = []
        dir = ((1,0), (-1,0), (0,-1), (0,1))
        for (i,j) in reversed(hits):

            # size of all connected nodes before
            roofSize = size[roof]
            # reverse erasure
            gridCopy[i][j] += 1

            if gridCopy[i][j] != 1:
                # if empty node, no bricks drop
                res.append(0)
            else:
                # check all 4 neighbours and union them if bricks
                ind = index(i,j)

                if i == 0:
                    # union with roof in case it was never unioned before
                    union(ind, roof) 

                for (r,c) in dir:
                    di, dj = i+r, j+c
                    if 0 <= di < m and 0 <= dj < n and gridCopy[di][dj] > 0:
                        union(index(di,dj), ind)

                # add size difference to result
                newRoofSize = size[roof]
                res.append(max(0, newRoofSize - roofSize - 1))

        # reverse result and return for correct order
        return res[::-1]
