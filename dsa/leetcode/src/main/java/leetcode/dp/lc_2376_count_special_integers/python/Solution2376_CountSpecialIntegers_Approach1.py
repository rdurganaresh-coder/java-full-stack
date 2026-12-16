# Problem: Count Special Integers
# Approach: Simple Digit Dp + Bitmaks for Beginners
# Source: https://leetcode.com/problems/count-special-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2376_CountSpecialIntegers_Approach1:
    def countSpecialNumbers(self, n: int) -> int:
        nums = str(n)
        @cache
        def dp(i, tight, mask, started):

            if i == len(nums):
                return int(started and mask != -1)
            upper = int(nums[i]) if tight else 9
            ans = 0
            if not started:
                ans += dp(i + 1, False, mask, False)

            for d in range(0 if started else 1, upper + 1):
                new_tight = tight and d == int(nums[i])
                if mask == -1 or mask & (1 << d):
                    ans += dp(i + 1, new_tight, -1, True)
                else:
                    ans += dp(i + 1, new_tight, mask | (1 << d), True)
            return ans

        return dp(0, True, 0, False)
