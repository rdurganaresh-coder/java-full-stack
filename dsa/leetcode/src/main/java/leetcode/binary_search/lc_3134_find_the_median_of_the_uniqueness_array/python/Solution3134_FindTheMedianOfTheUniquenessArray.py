# Problem: Find the Median of the Uniqueness Array
# Approach: Binary Search in Non-Sorted Scenarios: A Unique Approach
# Source: https://leetcode.com/problems/find-the-median-of-the-uniqueness-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List
from collections import defaultdict

class Solution3134_FindTheMedianOfTheUniquenessArray:
    def medianOfUniquenessArray(self, nums: List[int]) -> int:
        def count_subarrays(max_unique: int) -> int:
            # Counts the number of subarrays with at most `max_unique` unique elements
            tracker = defaultdict(int)
            left = 0
            count = 0

            for right in range(len(nums)):
                tracker[nums[right]] += 1

                # Shrink the window until unique elements are within the limit
                while len(tracker) > max_unique:
                    tracker[nums[left]] -= 1
                    if tracker[nums[left]] == 0:
                        del tracker[nums[left]]
                    left += 1

                count += right - left + 1  # Total subarrays ending at `right`

            return count

        # Initialization of binary search bounds
        left, right = 1, len(set(nums))  # Min and max possible unique elements
        total_subarrays = (len(nums) * (len(nums) + 1)) // 2
        target_median = (total_subarrays + 1) // 2

        # Perform binary search
        while left <= right:
            mid = (left + right) // 2

            if count_subarrays(mid) < target_median:
                left = mid + 1
            else:
                right = mid - 1

        return left
