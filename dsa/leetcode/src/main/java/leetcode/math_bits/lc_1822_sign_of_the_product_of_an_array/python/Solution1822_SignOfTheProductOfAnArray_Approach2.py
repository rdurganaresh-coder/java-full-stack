# Problem: Sign of the Product of an Array
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/sign-of-the-product-of-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1822_SignOfTheProductOfAnArray_Approach2(object):
    def arraySign(self, nums):
        sign = 1
        for num in nums:
            if num == 0:
                return 0
            if num < 0:
                sign = -1 * sign

        return sign
