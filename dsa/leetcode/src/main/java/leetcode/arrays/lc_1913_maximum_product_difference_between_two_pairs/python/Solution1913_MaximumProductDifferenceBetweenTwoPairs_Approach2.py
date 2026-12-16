# Problem: Maximum Product Difference Between Two Pairs
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-product-difference-between-two-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach2:
    def maxProductDifference(self, nums: List[int]) -> int:
        biggest = 0
        second_biggest = 0
        smallest = inf
        second_smallest = inf

        for num in nums:
            if num > biggest:
                second_biggest = biggest
                biggest = num
            else:
                second_biggest = max(second_biggest, num)

            if num < smallest:
                second_smallest = smallest
                smallest = num
            else:
                second_smallest = min(second_smallest, num)

        return biggest * second_biggest - smallest * second_smallest
