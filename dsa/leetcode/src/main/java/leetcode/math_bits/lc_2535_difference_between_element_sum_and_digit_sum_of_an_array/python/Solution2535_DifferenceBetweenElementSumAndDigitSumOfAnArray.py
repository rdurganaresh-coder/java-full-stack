# Problem: Difference Between Element Sum and Digit Sum of an Array
# Approach: easy to understand python 3 solution
# Source: https://leetcode.com/problems/difference-between-element-sum-and-digit-sum-of-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray:
    def differenceOfSum(self, nums: List[int]) -> int:
        sum_ = 0
        for x in nums:
            sum_ += x
            num = x
            while (num>0):
                sum_ -= (num%10)
                num = num//10
        return sum_
