# Problem: Robot Return to Origin
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/robot-return-to-origin/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0657_RobotReturnToOrigin_Approach1(object):
    def judgeCircle(self, moves):
        x = y = 0
        for move in moves:
            if move == 'U': y -= 1
            elif move == 'D': y += 1
            elif move == 'L': x -= 1
            elif move == 'R': x += 1

        return x == y == 0
