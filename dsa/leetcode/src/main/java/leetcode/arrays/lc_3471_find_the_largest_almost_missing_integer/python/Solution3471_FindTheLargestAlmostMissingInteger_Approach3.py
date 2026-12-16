# Problem: Find the Largest Almost Missing Integer
# Approach: ✔️Hash Table | Python | C++ | Java | JS | C#
# Source: https://leetcode.com/problems/find-the-largest-almost-missing-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3471_FindTheLargestAlmostMissingInteger_Approach3:
    def largestInteger(self, nums: List[int], k: int) -> int:
        n = len(nums)

        subarray_count = {}

        # Process all subarrays of size k
        for i in range(n - k + 1):
            for num in set(nums[i:i+k]):
                subarray_count[num] = subarray_count.get(num, 0) + 1

        # Find the largest integer that appears in exactly one subarray
        ans = -1
        for num, count in subarray_count.items():
            if count == 1 and num > ans:
                ans = num

        return ans
