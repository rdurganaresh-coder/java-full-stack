# Problem: Max Number of K-Sum Pairs
# Approach: 🎯SUPER EASY FOR BEGINNERS 👏
# Source: https://leetcode.com/problems/max-number-of-k-sum-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1679_MaxNumberOfKSumPairs_Approach2:
    def maxOperations(self, nums: List[int], k: int) -> int:

        nums.sort()

        left = 0
        right = len(nums)-1

        count = 0

        while left < right:
            if nums[left] + nums[right] == k:
                left += 1
                right -= 1
                count += 1
            elif nums[left] + nums[right] > k:
                right -= 1
            else:
                left += 1
        return count
