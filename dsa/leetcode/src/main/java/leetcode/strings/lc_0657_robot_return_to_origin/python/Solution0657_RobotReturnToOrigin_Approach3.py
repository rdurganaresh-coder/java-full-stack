# Problem: Robot Return to Origin
# Approach: Branchless loop-> 1 liner||beats 100%
# Source: https://leetcode.com/problems/robot-return-to-origin/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0657_RobotReturnToOrigin_Approach3:
    def judgeCircle(self, moves: str) -> bool:
        return sum((c=='L')-(c=='R')+(((c=='U')-(c=='D'))<<15) for c in moves)==0
