# Problem: Max Consecutive Ones III
# Approach: ✅Easy Sliding Window Method✅ Beats💯✅Best Approach✅
# Source: https://leetcode.com/problems/max-consecutive-ones-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1004_MaxConsecutiveOnesIii_Approach1:
    def longestOnes(self, nums, k):
        left, maxLength, zeroCount = 0, 0, 0
        for right in range(len(nums)):
            if nums[right] == 0:
                zeroCount += 1
            while zeroCount > k:
                if nums[left] == 0:
                    zeroCount -= 1
                left += 1
            maxLength = max(maxLength, right - left + 1)
        return maxLength
