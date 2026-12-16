# Problem: Angle Between Hands of a Clock
# Approach: min(360-angleBet, angleBet)-> 1-liner|beats 100%
# Source: https://leetcode.com/problems/angle-between-hands-of-a-clock/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1344_AngleBetweenHandsOfAClock_Approach3:
    def angleClock(self, h: int, m: int) -> float:
        return 360-A if (A:=max(h*30.0, m*5.5)-min(h*30.0, m*5.5))>180 else A
