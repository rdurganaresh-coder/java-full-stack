# Problem: Partition Array Such That Maximum Difference Is K
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/partition-array-such-that-maximum-difference-is-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2294_PartitionArraySuchThatMaximumDifferenceIsK_Approach1:
    def partitionArray(self, nums: list[int], k: int) -> int:
        nums.sort()
        ans = 1
        rec = nums[0]
        for num in nums:
            if num - rec > k:
                ans += 1
                rec = num
        return ans
