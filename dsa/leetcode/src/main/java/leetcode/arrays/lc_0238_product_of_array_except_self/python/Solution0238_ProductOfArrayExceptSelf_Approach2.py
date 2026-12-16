# Problem: Product of Array Except Self
# Approach: [VIDEO] Visualization and Explanation of O(n) Solution
# Source: https://leetcode.com/problems/product-of-array-except-self/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0238_ProductOfArrayExceptSelf_Approach2:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        length = len(nums)
        products = [1] * length
        for i in range(1, length):
            products[i] = products[i-1] * nums[i-1]

        right = nums[-1]
        for i in range(length-2, -1, -1):
            products[i] *= right
            right *= nums[i]

        return products
