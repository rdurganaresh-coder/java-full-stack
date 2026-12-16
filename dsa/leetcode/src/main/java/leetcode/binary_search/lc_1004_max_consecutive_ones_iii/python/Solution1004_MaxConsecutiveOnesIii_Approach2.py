# Problem: Max Consecutive Ones III
# Approach: 【Video】Sliding Window Technique with Two Pointers
# Source: https://leetcode.com/problems/max-consecutive-ones-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1004_MaxConsecutiveOnesIii_Approach2:
    def longestOnes(self, nums: List[int], k: int) -> int:
        left = 0

        for right in range(len(nums)):
            if nums[right] == 0:
                k -= 1

            if k < 0:
                if nums[left] == 0:
                    k += 1
                left += 1

        return right - left + 1
