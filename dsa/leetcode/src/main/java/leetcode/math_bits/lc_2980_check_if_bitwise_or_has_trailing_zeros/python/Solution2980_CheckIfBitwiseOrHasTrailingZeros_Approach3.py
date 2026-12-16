# Problem: Check if Bitwise OR Has Trailing Zeros
# Approach: Pure observation question | Easiest most optimal approach
# Source: https://leetcode.com/problems/check-if-bitwise-or-has-trailing-zeros/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach3:
    def hasTrailingZeros(self, nums: List[int]) -> bool:
        count_even = 0
        for i in range(len(nums)):
            if nums[i]%2==0:
                count_even += 1

        if count_even > 1:
            return True
        else:
            return False
