# Problem: Maximum Sum Circular Subarray
# Approach: ✅Single Pass Solution | Kadane's Algo | Detailed Explanation✨| Java | Python | C++|
# Source: https://leetcode.com/problems/maximum-sum-circular-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0918_MaximumSumCircularSubarray_Approach2:
    def maxSubarraySumCircular(self, nums):
        curr_min = curr_max = min_sum = max_sum = total_sum = nums[0]

        for i in range(1, len(nums)):
            curr_max = max(nums[i], curr_max + nums[i])
            max_sum = max(max_sum, curr_max)

            curr_min = min(nums[i], curr_min + nums[i])
            min_sum = min(min_sum, curr_min)

            total_sum += nums[i]

        if min_sum == total_sum:
            return max_sum
        return max(max_sum, total_sum - min_sum)
