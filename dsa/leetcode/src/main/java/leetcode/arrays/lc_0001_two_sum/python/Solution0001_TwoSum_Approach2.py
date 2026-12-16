# Problem: Two Sum
# Approach: Beats 100% 🔥 | Beginner Friendly ✅ | Hash Map
# Source: https://leetcode.com/problems/two-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0001_TwoSum_Approach2(object):
    def twoSum(self, nums, target):
        num_map = {}
        for i, num in enumerate(nums):
            complement = target - num
            if complement in num_map:
                return [num_map[complement], i]
            num_map[num] = i
