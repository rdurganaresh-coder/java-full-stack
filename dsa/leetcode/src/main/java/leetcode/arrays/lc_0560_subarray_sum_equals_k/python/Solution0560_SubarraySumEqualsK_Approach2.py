# Problem: Subarray Sum Equals K
# Approach: Adding number of current total - k
# Source: https://leetcode.com/problems/subarray-sum-equals-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0560_SubarraySumEqualsK_Approach2:
    def subarraySum(self, nums: List[int], k: int) -> int:
        sub_num = {0:1}
        total = count = 0

        for n in nums:
            total += n

            if total - k in sub_num:
                count += sub_num[total-k]

            sub_num[total] = 1 + sub_num.get(total, 0)

        return count
