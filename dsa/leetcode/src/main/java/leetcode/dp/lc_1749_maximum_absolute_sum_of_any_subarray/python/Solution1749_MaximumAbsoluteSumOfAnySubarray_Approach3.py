# Problem: Maximum Absolute Sum of Any Subarray
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/maximum-absolute-sum-of-any-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach3:
    def maxAbsoluteSum(self, nums: List[int]) -> int:
        positive_sum = negative_sum = ans = 0
        for num in nums:
            positive_sum = max(0, positive_sum + num)
            negative_sum = min(0, negative_sum + num)
            ans = max(ans, positive_sum, abs(negative_sum))
        return ans
