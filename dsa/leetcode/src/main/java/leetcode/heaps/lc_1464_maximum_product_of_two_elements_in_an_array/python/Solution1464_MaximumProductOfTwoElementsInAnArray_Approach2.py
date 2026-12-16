# Problem: Maximum Product of Two Elements in an Array
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1464_MaximumProductOfTwoElementsInAnArray_Approach2:
    def maxProduct(self, nums: List[int]) -> int:
        nums.sort()
        x = nums[-1]
        y = nums[-2]
        return (x - 1) * (y - 1)
