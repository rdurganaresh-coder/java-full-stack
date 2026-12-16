# Problem: Maximum Unique Subarray Sum After Deletion
# Approach: bitset or bitmask seen vs 1-liner||C++ Py3 beats 100%
# Source: https://leetcode.com/problems/maximum-unique-subarray-sum-after-deletion/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach3:
    def maxSum(self, nums: List[int]) -> int:
        M=max(nums)
        if M<=0: return M
        seen, Sum=0, 0
        for x in nums:
            if x>=0 and (seen>>x)&1==0:
                Sum+=x
                seen|=(1<<x)
        return Sum
