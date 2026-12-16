# Problem: Check if Bitwise OR Has Trailing Zeros
# Approach: Pairwise OR Parity Check | C++ Java Python JS
# Source: https://leetcode.com/problems/check-if-bitwise-or-has-trailing-zeros/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach2:
    def hasTrailingZeros(self, nums: List[int]) -> bool:
        n = len(nums)
        for i in range(n):
            for j in range(i + 1, n):
                if (nums[i] | nums[j]) % 2 == 0:
                    return True
        return False
