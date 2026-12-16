# Problem: Cat and Mouse II
# Approach: Solution Easy Cat and Mouse II with Python3 and Python
# Source: https://leetcode.com/problems/cat-and-mouse-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from functools import lru_cache
from typing import List

class Solution1728_CatAndMouseIi_Approach3:
    def canMouseWin(self, grid: List[str], catJump: int, mouseJump: int) -> bool:
        rows = len(grid)
        cols = len(grid[0]) if rows > 0 else 0

        # Find initial positions of Cat, Mouse, and Food
        cat_pos = mouse_pos = food_pos = None
        for i in range(rows):
            for j in range(cols):
                if grid[i][j] == 'C':
                    cat_pos = (i, j)
                elif grid[i][j] == 'M':
                    mouse_pos = (i, j)
                elif grid[i][j] == 'F':
                    food_pos = (i, j)

        # Directions: up, down, left, right
        directions = [(-1, 0), (1, 0), (0, -1), (0, 1)]

        @lru_cache(maxsize=None)
        def dfs(turn, cat_i, cat_j, mouse_i, mouse_j):
            # Terminating conditions
            if turn > 1000:  # Mouse can't reach food within 1000 turns
                return False
            if (cat_i, cat_j) == (mouse_i, mouse_j):  # Cat catches Mouse
                return False
            if (cat_i, cat_j) == food_pos:  # Cat reaches Food first
                return False
            if (mouse_i, mouse_j) == food_pos:  # Mouse reaches Food first
                return True

            # If it's the mouse's turn
            if turn % 2 == 0:  
                for di, dj in directions:
                    for step in range(1, mouseJump + 1):
                        ni, nj = mouse_i + di * step, mouse_j + dj * step
                        if 0 <= ni < rows and 0 <= nj < cols:
                            if grid[ni][nj] == '#':  # Wall
                                break
                            if dfs(turn + 1, cat_i, cat_j, ni, nj):
                                return True
                        else:
                            break  # Out of bounds
                # Mouse can also choose to stay in place
                if dfs(turn + 1, cat_i, cat_j, mouse_i, mouse_j):
                    return True
                return False
            else:  # Cat's turn
                for di, dj in directions:
                    for step in range(1, catJump + 1):
                        ni, nj = cat_i + di * step, cat_j + dj * step
                        if 0 <= ni < rows and 0 <= nj < cols:
                            if grid[ni][nj] == '#':  # Wall
                                break
                            if not dfs(turn + 1, ni, nj, mouse_i, mouse_j):
                                return False
                        else:
                            break  # Out of bounds
                # Cat can also choose to stay in place
                if not dfs(turn + 1, cat_i, cat_j, mouse_i, mouse_j):
                    return False
                return True

        return dfs(0, cat_pos[0], cat_pos[1], mouse_pos[0], mouse_pos[1])
