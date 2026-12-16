# Problem: Longest Subarray of 1's After Deleting One Element
# Approach: Longest Subarray | Sliding Window | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS
# Source: https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1493_LongestSubarrayOf1SAfterDeletingOneElement_Approach1:
    def longestSubarray(self, nums: List[int]) -> int:
        left, zeros, res = 0, 0, 0

        for right in range(len(nums)):
            if nums[right] == 0:
                zeros += 1

            while zeros > 1:
                if nums[left] == 0:
                    zeros -= 1
                left += 1

            res = max(res, right - left)

        return res
