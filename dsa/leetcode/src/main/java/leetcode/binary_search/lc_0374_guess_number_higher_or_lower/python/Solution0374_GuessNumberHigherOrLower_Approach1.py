# Problem: Guess Number Higher or Lower
# Approach: ✅Easy C++  | Java / Script | Python3 | Beats 100% ms | 95% mb🔥✅✅
# Source: https://leetcode.com/problems/guess-number-higher-or-lower/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# The guess API is already defined for you.
# @param num, your guess
# @return -1 if num is higher than the picked number
#          1 if num is lower than the picked number
#          otherwise return 0
# def guess(num: int) -> int:

class Solution0374_GuessNumberHigherOrLower_Approach1:
    def guessNumber(self, n: int) -> int:
        left = 1
        right = n

        while left <= right:
            mid = left + (right - left) // 2
            result = guess(mid)

            if result == 0:
                return mid
            elif result == 1:
                left = mid + 1
            else:
                right = mid - 1

        return -1
