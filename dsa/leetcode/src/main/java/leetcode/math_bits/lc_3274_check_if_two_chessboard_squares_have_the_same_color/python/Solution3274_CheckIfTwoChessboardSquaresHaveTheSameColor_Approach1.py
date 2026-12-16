# Problem: Check if Two Chessboard Squares Have the Same Color
# Approach: Python3, C++ || 2 lines, even-odd parity || T/S 90% / 89%
# Source: https://leetcode.com/problems/check-if-two-chessboard-squares-have-the-same-color/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach1:
    def checkTwoChessboards(self, coordinate1: str, coordinate2: str) -> bool:

        isBlack = lambda x: (ord(x[0]) + int(x[1])) %2 == 0

        return isBlack(coordinate1) == isBlack(coordinate2)
