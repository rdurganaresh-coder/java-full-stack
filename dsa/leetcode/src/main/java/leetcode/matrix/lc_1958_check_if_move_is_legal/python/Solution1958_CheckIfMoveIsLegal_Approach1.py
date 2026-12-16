# Problem: Check if Move is Legal
# Approach: Python Medium
# Source: https://leetcode.com/problems/check-if-move-is-legal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1958_CheckIfMoveIsLegal_Approach1:
    def checkMove(self, board: List[List[str]], ix: int, iy: int, c: str) -> bool:

        directions = [(0, 1),(0, -1),(1, 1),(-1, 1),(1, -1),(-1, -1), (-1,0), (1,0)]

        for dx, dy in directions:
            x=ix
            y=iy


            x+=dx
            y+=dy
            dist = 1

            while 0<=x<8 and 0<=y<8 and board[x][y]!="." and board[x][y]!=c:
                x+=dx
                y+=dy
                dist+=1

            if 0<=x<8 and 0<=y<8 and dist >= 2 and board[x][y]==c:
                return True

        return False
