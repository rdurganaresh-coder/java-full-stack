# Problem: Missing Number
# Approach: BEATS 100% || O(n) || Easy to understand
# Source: https://leetcode.com/problems/missing-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0268_MissingNumber_Approach2:
    def missingNumber(self, nums: list[int]) -> int:
        n = len(nums)
        total_sum = n * (n + 1) // 2
        actual_sum = sum(nums)
        return total_sum - actual_sum
