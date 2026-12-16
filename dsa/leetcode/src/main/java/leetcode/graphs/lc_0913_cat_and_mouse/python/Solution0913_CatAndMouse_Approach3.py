# Problem: Cat and Mouse
# Approach: readable code
# Source: https://leetcode.com/problems/cat-and-mouse/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0913_CatAndMouse_Approach3:
    def catMouseGame(self, graph: List[List[int]]) -> int:

        n = len(graph)

        UNKNOWN, MOUSE_WIN, CAT_WIN = "unknown", "mouse_win", "cat_win"

        state_mouse_turn, state_cat_turn = [[UNKNOWN] * n for _ in range(n)], [[UNKNOWN] * n for _ in range(n)]
        degree_mouse_turn, degree_cat_turn = [[0] * n for _ in range(n)], [[0] * n for _ in range(n)]

        for mouse in range(n):
            for cat in range(n):
                degree_mouse_turn[mouse][cat] = len(graph[mouse])
                degree_cat_turn[mouse][cat] = sum(x != 0 for x in graph[cat])

        q = deque()

        for cat in range(1, n):
            state_mouse_turn[0][cat] = state_cat_turn[0][cat] = MOUSE_WIN
            q.extend([(0, cat, True), (0, cat, False)])

        for x in range(1, n):
            state_mouse_turn[x][x] = state_cat_turn[x][x] = CAT_WIN
            q.extend([(x, x, True), (x, x, False)])

        while q:
            mouse, cat, is_mouse_turn = q.popleft()

            if is_mouse_turn:
                result = state_mouse_turn[mouse][cat]
                for prev_cat in graph[cat]:
                    if prev_cat == 0 or state_cat_turn[mouse][prev_cat] != UNKNOWN:
                        continue
                    if result == CAT_WIN:
                        state_cat_turn[mouse][prev_cat] = CAT_WIN
                        q.append((mouse, prev_cat, False))
                    else:
                        degree_cat_turn[mouse][prev_cat] -= 1

                        if degree_cat_turn[mouse][prev_cat] == 0:
                            state_cat_turn[mouse][prev_cat] = MOUSE_WIN
                            q.append((mouse, prev_cat, False))

            else:
                result = state_cat_turn[mouse][cat]
                for prev_mouse in graph[mouse]:
                    if state_mouse_turn[prev_mouse][cat] != UNKNOWN:
                        continue
                    if result == MOUSE_WIN:
                        state_mouse_turn[prev_mouse][cat] = MOUSE_WIN
                        q.append((prev_mouse, cat, True))
                    else:
                        degree_mouse_turn[prev_mouse][cat] -= 1

                        if degree_mouse_turn[prev_mouse][cat] == 0:
                            state_mouse_turn[prev_mouse][cat] = CAT_WIN
                            q.append((prev_mouse, cat, True))

        result = state_mouse_turn[1][2]

        if result == MOUSE_WIN:
            return 1
        elif result == CAT_WIN:
            return 2
        else:
            return 0
