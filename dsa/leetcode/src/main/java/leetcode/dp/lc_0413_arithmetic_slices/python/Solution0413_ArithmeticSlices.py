# Problem: Arithmetic Slices
# Approach: Solution with Mathematical Proof  in O(1) Space ( No DP) [ Sliding Window ]
# Source: https://leetcode.com/problems/arithmetic-slices/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0413_ArithmeticSlices:
    def f(self, length: int) -> int: 
        return (length - 1) * (length - 2) // 2

    def numberOfArithmeticSlices(self, nums: List[int]) -> int:
        cnt = 0
        n = len(nums)
        i = 1

        while i < n:
            l = i - 1   # First term of AP (index)
            r = i       # second term of AP  (index)
            d = nums[r] - nums[l] # common difference 

            while r < n and nums[r] - nums[r - 1] == d:
                r += 1

            length = r - l    # length of AP 
            sum_val = self.f(length)  # contributions of this AP
            cnt = (cnt + sum_val) 

            i = r # we already scanned this subarray so skip/ jump

        return cnt
