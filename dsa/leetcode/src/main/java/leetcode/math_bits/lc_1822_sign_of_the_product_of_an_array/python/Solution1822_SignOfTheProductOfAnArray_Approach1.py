# Problem: Sign of the Product of an Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/sign-of-the-product-of-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1822_SignOfTheProductOfAnArray_Approach1(object):
    def arraySign(self, nums):
        countNegativeNumbers = 0
        for num in nums:
            if num == 0:
                return 0
            if num < 0:
                countNegativeNumbers = countNegativeNumbers + 1

        if countNegativeNumbers %2 == 0:
            return 1
        return -1
