# Problem: Robot Return to Origin
# Approach: 🔥 AOT Beats 100% VIDEO SEE IT IN ACTION 🔥
# Source: https://leetcode.com/problems/robot-return-to-origin/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0657_RobotReturnToOrigin_Approach2:
    def judgeCircle(self, moves: str) -> bool:
        return moves.count('L') == moves.count('R') and \
               moves.count('U') == moves.count('D')
