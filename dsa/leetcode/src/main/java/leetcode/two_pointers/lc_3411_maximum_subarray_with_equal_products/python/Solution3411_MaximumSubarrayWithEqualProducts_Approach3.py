# Problem: Maximum Subarray With Equal Products
# Approach: ✅ Two Can Share a Prime, Three Can't | Proof | One Pass | O(nlogv)
# Source: https://leetcode.com/problems/maximum-subarray-with-equal-products/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3411_MaximumSubarrayWithEqualProducts_Approach3:
    def maxLength(self, nums: list[int]) -> int:
        best, left, product = 2, 0, 1
        for right, x in enumerate(nums):
            while gcd(product, x) > 1:
                product //= nums[left]
                left += 1
            product *= x
            best = max(best, right - left + 1)
        return best
