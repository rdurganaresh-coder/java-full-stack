# Problem: Check if Number is a Sum of Powers of Three
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/check-if-number-is-a-sum-of-powers-of-three/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1780_CheckIfNumberIsASumOfPowersOfThree_Approach3:
    def checkPowersOfThree(self, n: int) -> bool:
        while n > 0:
            # Check if this power should be used twice
            if n % 3 == 2:
                return False
            # Divide n by 3 to move to the next greater power
            n //= 3
        # The ternary representation of n consists only of 0s and 1s
        return True
