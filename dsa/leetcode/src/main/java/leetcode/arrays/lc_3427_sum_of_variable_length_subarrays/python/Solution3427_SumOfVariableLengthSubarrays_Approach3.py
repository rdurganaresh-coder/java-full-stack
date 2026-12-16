# Problem: Sum of Variable Length Subarrays
# Approach: Python Elegant & Short | Brute-Force vs Prefix Sum | O(n)
# Source: https://leetcode.com/problems/sum-of-variable-length-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3427_SumOfVariableLengthSubarrays_Approach3:
    def subarraySum(self, nums: list[int]) -> int:
        total_sum = 0

        for i, num in enumerate(nums):
            total_sum += sum(nums[max(0, i - num):i+1])

        return total_sum
