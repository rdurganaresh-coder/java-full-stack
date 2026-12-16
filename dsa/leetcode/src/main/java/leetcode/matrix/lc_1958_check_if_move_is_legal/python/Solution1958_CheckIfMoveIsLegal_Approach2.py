# Problem: Check if Move is Legal
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/check-if-move-is-legal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1958_CheckIfMoveIsLegal_Approach2:
    def checkMove(self, board: List[List[str]], rMove: int, cMove: int, color: str) -> bool:
        ROWS, COLS = len(board), len(board[0])
        direction = [[1, 0], [-1, 0], [0, 1], [0, -1],
                     [1, 1], [-1, -1], [1, -1], [-1, 1]]
        board[rMove][cMove] = color
        
        def legal(row, col, color, direc):
            dr, dc = direc
            row, col = row + dr, col + dc
            length = 1
            
            while(0 <= row < ROWS and 0 <= col < COLS):
                length += 1
                if board[row][col] == '.': return False
                if board[row][col] == color:
                    return length >= 3
                row, col = row + dr, col + dc
            return False
        
        for d in direction:
            if legal(rMove, cMove, color, d): return True
        return False
