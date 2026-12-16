# Problem: Length of Longest Subarray With at Most K Frequency
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/length-of-longest-subarray-with-at-most-k-frequency/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2958_LengthOfLongestSubarrayWithAtMostKFrequency_Approach2:
    def maxSubarrayLength(self, nums: List[int], k: int) -> int:
        n = len(nums)
        frequency = Counter()
        start = 0
        chars_with_freq_over_k = 0
        for end in range(n):
            frequency[nums[end]] += 1
            if frequency[nums[end]] == k + 1:
                chars_with_freq_over_k += 1
            if chars_with_freq_over_k:
                frequency[nums[start]] -= 1
                if frequency[nums[start]] == k:
                    chars_with_freq_over_k -= 1
                start += 1
        return n - start
