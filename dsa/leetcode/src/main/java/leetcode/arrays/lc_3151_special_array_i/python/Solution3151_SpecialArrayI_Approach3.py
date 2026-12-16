# Problem: Special Array I
# Approach: 🔥Simple 1 Pass Parity 🔥
# Source: https://leetcode.com/problems/special-array-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3151_SpecialArrayI_Approach3:
    def isArraySpecial(self, nums: list[int]) -> bool:
        for i in range(len(nums) - 1):
            if nums[i] % 2 == nums[i + 1] % 2:
                return False
        return True
