# Problem: Check if Number is a Sum of Powers of Three
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/check-if-number-is-a-sum-of-powers-of-three/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach2:
    def checkPowersOfThree(self, n: int) -> bool:
        power = 0

        # Find the largest power that is smaller or equal to n
        while 3**power <= n:
            power += 1

        while n > 0:
            # Subtract current power from n
            if n >= 3**power:
                n -= 3**power
            # We cannot use the same power twice
            if n >= 3**power:
                return False
            # Move to the next lower power
            power -= 1

        # n has reached 0
        return True
