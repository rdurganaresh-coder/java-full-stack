# Problem: Maximum Product of Two Elements in an Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1464_MaximumProductOfTwoElementsInAnArray_Approach1:
    def maxProduct(self, nums: List[int]) -> int:
        ans = 0
        for i in range(len(nums)):
            for j in range(i + 1, len(nums)):
                ans = max(ans, (nums[i] - 1) * (nums[j] - 1))

        return ans
