# Problem: Separate the Digits in an Array
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/separate-the-digits-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2553_SeparateTheDigitsInAnArray_Approach2:
    def separateDigits(self, nums: List[int]) -> List[int]:
        res = []
        for i in range(len(nums) - 1, -1, -1):
            x = nums[i]
            while x > 0:
                res.append(x % 10)
                x //= 10
        res.reverse()
        return res
