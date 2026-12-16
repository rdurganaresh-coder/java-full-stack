# Problem: Reverse Subarray To Maximize Array Value
# Approach: Java 9 Lines of Code | TC: O(n) SC: O(1) | Prefix, Suffix, Middle 2*(maxMin - minMax) | Py C++ JS Kt
# Source: https://leetcode.com/problems/reverse-subarray-to-maximize-array-value/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach1:
    def maxValueAfterReverse(self, nums: list[int]) -> int:
        n = len(nums)
        base = gain = 0
        second_min, second_max = float('inf'), float('-inf')
        for a, b in zip(nums, nums[1:]):
            d = abs(a - b)
            base += d
            gain = max(gain, abs(b - nums[0]) - d, abs(a - nums[-1]) - d)   # prefix / suffix reversal
            second_min = min(second_min, max(a, b))                         # smallest pair top
            second_max = max(second_max, min(a, b))                         # largest pair bottom
        return base + max(gain, 2 * (second_max - second_min))
