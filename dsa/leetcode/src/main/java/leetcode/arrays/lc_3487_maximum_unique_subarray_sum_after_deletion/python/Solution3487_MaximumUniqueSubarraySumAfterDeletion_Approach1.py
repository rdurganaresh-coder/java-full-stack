# Problem: Maximum Unique Subarray Sum After Deletion
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-unique-subarray-sum-after-deletion/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach1:
    def maxSum(self, nums: List[int]) -> int:
        positiveNumsSet = set([num for num in nums if num > 0])
        return max(nums) if len(positiveNumsSet) == 0 else sum(positiveNumsSet)
