# Problem: Maximum Sum of Two Non-Overlapping Subarrays
# Approach: Two Windows, One Pass — O(N) Sliding Window Explained || Python3 || Beats 100 % 
# Source: https://leetcode.com/problems/maximum-sum-of-two-non-overlapping-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1031_MaximumSumOfTwoNonOverlappingSubarrays:
    def maxSumTwoNoOverlap(self, nums: List[int], firstLen: int, secondLen: int) -> int:

        def sliding_window_solution(l1: int, l2: int) -> int:
            """
            Find max sum where left window (size l1) comes before right window (size l2).
            """
            # Initialize first valid non-overlapping pair
            max_left = curr_left = sum(nums[:l1])      # left window: [0, l1-1]
            curr_right = sum(nums[l1:l1 + l2])         # right window: [l1, l1+l2-1]
            ans = max_left + curr_right

            # Slide windows: left ends at i, right starts at i+1
            for i in range(l1, len(nums) - l2):
                # Slide left window to end at i
                curr_left += nums[i] - nums[i - l1]
                max_left = max(max_left, curr_left)

                # Slide right window to start at i+1
                curr_right += nums[i + l2] - nums[i]

                # Combine best left (ending ≤ i) with current right (starting at i+1)
                ans = max(ans, max_left + curr_right)

            return ans

        # Try both orderings: (firstLen first) and (secondLen first)
        return max(
            sliding_window_solution(firstLen, secondLen),
            sliding_window_solution(secondLen, firstLen)
        )
