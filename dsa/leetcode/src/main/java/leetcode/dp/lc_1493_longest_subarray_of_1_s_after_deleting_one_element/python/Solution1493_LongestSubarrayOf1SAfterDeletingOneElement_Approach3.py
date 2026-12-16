# Problem: Longest Subarray of 1's After Deleting One Element
# Approach: 【Video】Sliding Window Solution
# Source: https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach3:
    def longestSubarray(self, nums: List[int]) -> int:

        left = 0
        max_length = 0
        last_zero = -1

        for right in range(len(nums)):
            if nums[right] == 0:
                left = last_zero + 1
                last_zero = right

            max_length = max(max_length, right - left)

        return max_length
