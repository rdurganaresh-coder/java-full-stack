# Problem: Find the Smallest Divisor Given a Threshold
# Approach: Donald Binary search
# Source: https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1283_FindTheSmallestDivisorGivenAThreshold_Approach3:
    def smallestDivisor(self, nums: list[int], threshold: int) -> int:
        def helper(divisor):
            result = sum((n + divisor - 1) // divisor for n in nums)
            if result>threshold:
                return False
            return True
        left,right = 1,max(nums)
        while left<right:
            mid=left+(right-left)//2
            if helper(mid):
                right = mid
            else:
                left = mid+1
        return left
