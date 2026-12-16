# Problem: Check if Bitwise OR Has Trailing Zeros
# Approach: Check if bitwise or has trailing zeros sol. in py
# Source: https://leetcode.com/problems/check-if-bitwise-or-has-trailing-zeros/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2980_CheckIfBitwiseOrHasTrailingZeros_Approach1:
    def hasTrailingZeros(self, nums: List[int]) -> bool:
        for i in range(len(nums)):
            for j in range(i+1,len(nums)):
                a=nums[i] | nums[j]
                if bin(a)[-1]=='0':
                    return True
        return False
