# Problem: Sum of Squares of Special Elements
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/sum-of-squares-of-special-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2778_SumOfSquaresOfSpecialElements_Approach2:
    def sumOfSquares(self, nums: List[int]) -> int:
        n = len(nums)
        ans = 0
        i = 1
        while i * i <= n:
            if n % i == 0:
                ans += nums[i - 1] * nums[i - 1]
                if i * i != n:
                    ans += nums[n // i - 1] ** 2
            i += 1
        return ans
