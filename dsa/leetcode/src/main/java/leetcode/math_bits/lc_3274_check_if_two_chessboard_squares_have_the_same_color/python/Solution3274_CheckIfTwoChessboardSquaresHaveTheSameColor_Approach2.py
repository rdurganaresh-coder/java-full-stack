# Problem: Check if Two Chessboard Squares Have the Same Color
# Approach: 🧼 Clean & Simple 3-Line Code ✨ | 🧠 Easy to Understand 📘 | 🚀 Quick & Effective Solution ✅
# Source: https://leetcode.com/problems/check-if-two-chessboard-squares-have-the-same-color/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor_Approach2(object):
    def checkTwoChessboards(self, coordinate1, coordinate2):
        c1 = ord(coordinate1[0]) + int(coordinate1[1])
        c2 = ord(coordinate2[0]) + int(coordinate2[1])

        return c1 % 2 ==  c2 % 2
