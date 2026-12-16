# Problem: Subarray Sum Equals K
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/subarray-sum-equals-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0560_SubarraySumEqualsK_Approach1:
    def subarraySum(self, nums: List[int], k: int) -> int:
        curr_sum = 0
        prefix_sum_freq = Counter({0: 1})
        total_valid_subarray = 0

        for elem in nums:
            curr_sum += elem
            total_valid_subarray += prefix_sum_freq[curr_sum - k]
            prefix_sum_freq[curr_sum] += 1

        return total_valid_subarray
