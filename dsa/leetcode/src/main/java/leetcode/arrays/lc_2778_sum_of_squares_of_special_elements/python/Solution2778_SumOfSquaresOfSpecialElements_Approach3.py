# Problem: Sum of Squares of Special Elements
# Approach: God is Great 490
# Source: https://leetcode.com/problems/sum-of-squares-of-special-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2778_SumOfSquaresOfSpecialElements_Approach3:
    def sumOfSquares(self, nums: List[int]) -> int:
        n = len(nums)
        sum = 0
        for i in range(n):
            if n % (i + 1) == 0:
                sum += (nums[i] * nums[i])
        return sum
