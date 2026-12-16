# Problem: Max Number of K-Sum Pairs
# Approach: [Beats 99.41% 🔥] | Beginner Friendly Explanation and Code 🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/max-number-of-k-sum-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1679_MaxNumberOfKSumPairs_Approach1:
    def maxOperations(self, nums: List[int], k: int) -> int:
        nums.sort()
        i, j = 0, len(nums) - 1
        count = 0

        while i < j:
            total = nums[i] + nums[j]
            if total == k:
                count += 1
                i += 1
                j -= 1
            elif total > k:
                j -= 1
            else:
                i += 1

        return count
