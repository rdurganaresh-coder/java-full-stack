# Problem: Adjacent Increasing Subarrays Detection II
# Approach: From Brute force to Single Pass O(n) | C++ | Python | Java | JS ✅
# Source: https://leetcode.com/problems/adjacent-increasing-subarrays-detection-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach3:
    def maxIncreasingSubarrays(self, nums: List[int]) -> int:
        n = len(nums)
        max_k = 0
        prev, curr = 0, 1

        # walk through and track the length of increasing runs
        for i in range(1, n):
            if nums[i] > nums[i - 1]:
                # still climbing the hill
                curr += 1
            else:
                # hit a break! time to calculate what we can get
                # option 1: split the current run in half
                # option 2: use prev run + current run back-to-back
                max_k = max(max_k, curr // 2, min(prev, curr))

                # current run becomes the previous for next iteration
                prev = curr
                curr = 1  # reset for new run

        # don't forget the last run
        # (no break at the end to trigger calculation)
        max_k = max(max_k, curr // 2, min(prev, curr))        
        return max_k
