# Problem: Minimize Maximum of Array
# Approach: Python Elegant & Short | Commented | O(n) | Prefix Average
# Source: https://leetcode.com/problems/minimize-maximum-of-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2439_MinimizeMaximumOfArray:
    def minimizeArrayValue(self, nums: List[int]) -> int:
        cum_sum = maximum = 0

        for i, num in enumerate(nums, start=1):
            cum_sum += num
			# At each step, we can try to minimize the element by evenly placing
			# the excess between the previous elements.
            maximum = max(ceil(cum_sum / i), maximum)

        return maximum
