# Problem: Find if Digit Game Can Be Won
# Approach: Easy Solutions 
# Source: https://leetcode.com/problems/find-if-digit-game-can-be-won/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3232_FindIfDigitGameCanBeWon_Approach2:
    def canAliceWin(self, nums: List[int]) -> bool:
        sum1 = 0
        sum2 = 0

        for num in nums:
            if num > 9:
                sum1 += num
            else:
                sum2 += num
        if sum1 == sum2:
            return False
        return True
