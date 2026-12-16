# Problem: Length of Longest Subarray With at Most K Frequency
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach1:
    def maxSubarrayLength(self, nums: List[int], k: int) -> int:
        ans, start = 0, -1
        frequency = Counter()
        for end in range(len(nums)):
            frequency[nums[end]] += 1
            while frequency[nums[end]] > k:
                start += 1
                frequency[nums[start]] -= 1
            ans = max(ans, end - start)
        return ans
