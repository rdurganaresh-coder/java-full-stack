# Problem: Construct the Minimum Bitwise Array II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/construct-the-minimum-bitwise-array-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3315_ConstructTheMinimumBitwiseArrayIi_Approach1:
    def minBitwiseArray(self, nums: List[int]) -> List[int]:
        for i in range(len(nums)):
            res = -1
            d = 1
            while (nums[i] & d) != 0:
                res = nums[i] - d
                d <<= 1
            nums[i] = res
        return nums
