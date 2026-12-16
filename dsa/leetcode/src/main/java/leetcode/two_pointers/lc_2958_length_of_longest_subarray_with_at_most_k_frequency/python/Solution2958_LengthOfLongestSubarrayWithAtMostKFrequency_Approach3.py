# Problem: Length of Longest Subarray With at Most K Frequency
# Approach: Easy Sliding Window | O(n) Time 
# Source: https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach3:
    def maxSubarrayLength(self, nums, k):
        m = {}

        i = 0
        res = 0

        for j in range(len(nums)):
            m[nums[j]] = m.get(nums[j], 0) + 1

            while m[nums[j]] > k:
                m[nums[i]] -= 1
                i += 1

            res = max(res, j - i + 1)

        return res
