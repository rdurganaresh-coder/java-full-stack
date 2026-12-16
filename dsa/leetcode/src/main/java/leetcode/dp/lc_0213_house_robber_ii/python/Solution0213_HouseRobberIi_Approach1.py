# Problem: House Robber II
# Approach: 【Video】Divide an input array into three cases.
# Source: https://leetcode.com/problems/house-robber-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0213_HouseRobberIi_Approach1:
    def rob(self, nums: List[int]) -> int:

        def get_max(nums):
            prev_rob = max_rob = 0

            for cur_val in nums:
                temp = max(max_rob, prev_rob + cur_val)
                prev_rob = max_rob
                max_rob = temp

            return max_rob

        return max(get_max(nums[:-1]), get_max(nums[1:]), nums[0])
