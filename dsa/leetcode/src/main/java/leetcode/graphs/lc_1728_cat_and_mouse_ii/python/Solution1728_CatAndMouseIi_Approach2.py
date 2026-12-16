# Problem: Cat and Mouse II
# Approach: 1728. Cat and Mouse II
# Source: https://leetcode.com/problems/cat-and-mouse-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import deque

class Solution1728_CatAndMouseIi_Approach2:
    def canMouseWin(self, grid: list[str], catJump: int, mouseJump: int) -> bool:

        R = len(grid)
        C = len(grid[0])
        N = R * C

        mouse = cat = food = 0

        # Find Mouse, Cat and Food
        for r in range(R):
            for c in range(C):
                if grid[r][c] == 'M':
                    mouse = r * C + c
                elif grid[r][c] == 'C':
                    cat = r * C + c
                elif grid[r][c] == 'F':
                    food = r * C + c

        # All non-wall cells
        cells = []

        for r in range(R):
            for c in range(C):
                if grid[r][c] != '#':
                    cells.append(r * C + c)

        # Generate possible moves
        def get_moves(pos, jump):

            r = pos // C
            c = pos % C

            # Staying is allowed
            moves = [pos]

            directions = [
                (1, 0),
                (-1, 0),
                (0, 1),
                (0, -1)
            ]

            for dr, dc in directions:

                for step in range(1, jump + 1):

                    nr = r + dr * step
                    nc = c + dc * step

                    # Outside grid
                    if nr < 0 or nr >= R or nc < 0 or nc >= C:
                        break

                    # Cannot cross a wall
                    if grid[nr][nc] == '#':
                        break

                    moves.append(nr * C + nc)

            return moves

        # Precompute moves
        mouse_moves = [[] for _ in range(N)]
        cat_moves = [[] for _ in range(N)]

        for p in cells:
            mouse_moves[p] = get_moves(p, mouseJump)
            cat_moves[p] = get_moves(p, catJump)

        # Reverse moves
        mouse_prev = [[] for _ in range(N)]
        cat_prev = [[] for _ in range(N)]

        for p in cells:

            for nxt in mouse_moves[p]:
                mouse_prev[nxt].append(p)

            for nxt in cat_moves[p]:
                cat_prev[nxt].append(p)

        # 0 = unknown
        # 1 = Mouse wins
        # 2 = Cat wins

        size = N * N * 2
        result = bytearray(size)

        # Number of unexplored moves
        degree = [0] * size

        def state_id(m, c, turn):
            return ((m * N) + c) * 2 + turn

        # Initialize degrees
        for m in cells:
            for c in cells:

                degree[state_id(m, c, 0)] = len(mouse_moves[m])
                degree[state_id(m, c, 1)] = len(cat_moves[c])

        q = deque()

        # Mouse reaches food
        for c in cells:

            if c != food:

                idx = state_id(food, c, 0)
                result[idx] = 1
                q.append((food, c, 0))

                idx = state_id(food, c, 1)
                result[idx] = 1
                q.append((food, c, 1))

        # Cat catches Mouse
        for m in cells:

            idx = state_id(m, m, 0)
            result[idx] = 2
            q.append((m, m, 0))

            idx = state_id(m, m, 1)
            result[idx] = 2
            q.append((m, m, 1))

        # Cat reaches food
        for m in cells:

            if m != food:

                idx = state_id(m, food, 0)
                result[idx] = 2
                q.append((m, food, 0))

                idx = state_id(m, food, 1)
                result[idx] = 2
                q.append((m, food, 1))

        # Retrograde BFS
        while q:

            m, c, turn = q.popleft()

            current = result[state_id(m, c, turn)]

            # Current state is Mouse's turn.
            # Previous state was Cat's turn.
            if turn == 0:

                for prev_c in cat_prev[c]:

                    idx = state_id(m, prev_c, 1)

                    if result[idx] != 0:
                        continue

                    # Cat can choose this winning move.
                    if current == 2:

                        result[idx] = 2
                        q.append((m, prev_c, 1))

                    else:

                        # This Cat move loses.
                        degree[idx] -= 1

                        # Every Cat move loses.
                        if degree[idx] == 0:

                            result[idx] = 1
                            q.append((m, prev_c, 1))

            # Current state is Cat's turn.
            # Previous state was Mouse's turn.
            else:

                for prev_m in mouse_prev[m]:

                    idx = state_id(prev_m, c, 0)

                    if result[idx] != 0:
                        continue

                    # Mouse can choose this winning move.
                    if current == 1:

                        result[idx] = 1
                        q.append((prev_m, c, 0))

                    else:

                        # This Mouse move loses.
                        degree[idx] -= 1

                        # Every Mouse move loses.
                        if degree[idx] == 0:

                            result[idx] = 2
                            q.append((prev_m, c, 0))

        # Mouse moves first
        return result[state_id(mouse, cat, 0)] == 1
