# Problem: Add Digits
# Approach: simple solution
# Source: https://leetcode.com/problems/add-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0258_AddDigits_Approach2:
    def addDigits(self, num: int) -> int:
        while num >= 10:
            sum_digits = 0
            while num > 0:
                sum_digits += num % 10
                num //= 10
            num = sum_digits
        return num
