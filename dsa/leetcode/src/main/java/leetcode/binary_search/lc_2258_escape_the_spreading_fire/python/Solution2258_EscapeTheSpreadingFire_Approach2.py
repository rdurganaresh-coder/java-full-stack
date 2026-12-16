# Problem: Escape the Spreading Fire
# Approach: Mutli Source BFS
# Source: https://leetcode.com/problems/escape-the-spreading-fire/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque
class Solution2258_EscapeTheSpreadingFire_Approach2:
    def maximumMinutes(self, grid: list[list[int]]) -> int:

        '''
        notes:
        fire = 1
        wall = 2
        path = 0 

        '''

        rows = len(grid)
        cols = len(grid[0])

        fire_time = [[ float('inf') for i in range(cols)] for j in range(rows)]
        fires = deque()

        for i in range(rows):
            for j in range(cols):
                if grid[i][j] == 1:
                    fire_time[i][j] = 0
                    fires.append((i, j))


        dirs = [(-1,0), (1,0), (0,1), (0,-1)]

        # find the time step fire reaches each grid cell and then put it on the world grid
        while fires: 

            r,c = fires.popleft()


            for dr, dc in dirs:
                row, col = r + dr, c + dc

                if (row < 0 or row >= rows) or (col < 0 or col >= cols): # out of bounds
                    continue
                if grid[row][col] == 2 or fire_time[row][col] != float('inf'):
                    continue

                fire_time[row][col] = fire_time[r][c] + 1
                fires.append((row,col))

        def escape(wait):
            if wait >= fire_time[0][0]:
                return False

            player = [[-1] * cols for _ in range(rows)]
            player[0][0] = wait
            q = deque([(0,0)])

            while q:
                r,c = q.popleft()

                # safehouse
                if (r, c) == (rows-1, cols-1):
                    return True

                for dr, dc in dirs:
                    row, col = r + dr, c + dc


                    if (row < 0 or row >=rows) or (col < 0 or col >= cols):
                        continue

                    if grid[row][col] == 2 or player[row][col] != -1:
                        continue

                    arrival = player[r][c] + 1

                    if (row, col) == (rows -1, cols -1):
                        safe = arrival <= fire_time[row][col]

                    else:
                        safe = arrival < fire_time[row][col]


                    if safe:
                        player[row][col] = arrival
                        q.append((row, col))
            return False

        if not escape(0):
            return -1

        if escape(10**9):
            return 10**9

        low, high = 0, 10**9
        while high - low > 1:
            mid = (low + high) // 2

            if escape(mid):
                low = mid
            else:
                high = mid
        return low
