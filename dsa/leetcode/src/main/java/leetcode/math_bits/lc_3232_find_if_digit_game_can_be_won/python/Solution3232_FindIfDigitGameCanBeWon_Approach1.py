# Problem: Find if Digit Game Can Be Won
# Approach: 🎯 Alice vs Numbers – Can She Win? – Accurate & Beginner-Friendly ✅
# Source: https://leetcode.com/problems/find-if-digit-game-can-be-won/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3232_FindIfDigitGameCanBeWon_Approach1:
    def canAliceWin(self, nums):
        dd, sd = 0, 0
        for i in nums:
            if i // 10 != 0:
                dd += i
            else:
                sd += i
        if abs(dd - sd) > 0:
            return True
        return False
