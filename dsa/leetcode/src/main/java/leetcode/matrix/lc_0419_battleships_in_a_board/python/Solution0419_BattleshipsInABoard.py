# Problem: Battleships in a Board
# Approach: O(n) time complexity and  O(1) extra memory
# Source: https://leetcode.com/problems/battleships-in-a-board/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0419_BattleshipsInABoard:
    def countBattleships(self, board: List[List[str]]) -> int:
        res = 0
        for r in range(len(board)):
            for c in range(len(board[0])):
                if board[r][c] == 'X':
                    if r > 0 and board[r-1][c] == 'X': 
                        continue  # Part of a vertical ship
                    if c > 0 and board[r][c-1] == 'X': 
                        continue  # Part of a horizontal ship
                    res += 1  # New ship found
        return res
