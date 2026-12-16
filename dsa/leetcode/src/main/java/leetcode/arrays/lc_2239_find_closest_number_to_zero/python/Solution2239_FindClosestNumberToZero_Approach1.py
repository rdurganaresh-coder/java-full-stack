# Problem: Find Closest Number to Zero
# Approach: 2239. Find Closest Number to Zero, Time complexity: O(N), Space complexity: O(1)
# Source: https://leetcode.com/problems/find-closest-number-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2239_FindClosestNumberToZero_Approach1:
    def findClosestNumber(self, nums):
        len_nums = len(nums)

        min_dist_to_zero = None
        closest_to_zero_num = None

        i = 0
        while (i < len_nums):
            num = nums[i]

            if (min_dist_to_zero is None or abs(num-0) <= min_dist_to_zero):
                closest_to_zero_num = max(num, closest_to_zero_num) if min_dist_to_zero == abs(num-0) else num
                min_dist_to_zero = abs(num-0)

            i += 1

        return closest_to_zero_num
