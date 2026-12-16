# Problem: Determine Color of a Chessboard Square
# Approach: 🧼 Simple & Clean Solution | 🧠 Easy Explanation | ☝️ One-Liner | 🥇 Beats 100% | ⚡ Efficient
# Source: https://leetcode.com/problems/determine-color-of-a-chessboard-square/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1812_DetermineColorOfAChessboardSquare:
    def squareIsWhite(self, coordinates: str) -> bool:
        column = ord(coordinates[0])
        row = int(coordinates[1])

        return (column - row) % 2 == 1
