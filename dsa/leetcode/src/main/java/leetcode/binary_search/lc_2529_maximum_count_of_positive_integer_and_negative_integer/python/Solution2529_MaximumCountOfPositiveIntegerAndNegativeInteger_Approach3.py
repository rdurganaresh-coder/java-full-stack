# Problem: Maximum Count of Positive Integer and Negative Integer
# Approach: ✔️ Binary Search | Python | C++ | Java | JavaScript | C# | Go | Swift | Rust | Kotlin
# Source: https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach3:
    def maximumCount(self, nums: List[int]) -> int:
        neg_count = self.binary_search(nums, 0) 
        pos_count = len(nums) - self.binary_search(nums, 1)
        return max(neg_count, pos_count)

    def binary_search(self, nums, target):
        left, right = 0, len(nums) - 1
        result = len(nums)

        while left <= right:
            mid = (left + right) // 2
            if nums[mid] < target:
                left = mid + 1
            else:
                result = mid
                right = mid - 1

        return result
