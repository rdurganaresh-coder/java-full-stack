# Problem: Partition to K Equal Sum Subsets
# Approach: Python3 | Dynamic Programming | Recursive Memoization🔥🔥🔥
# Source: https://leetcode.com/problems/partition-to-k-equal-sum-subsets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0698_PartitionToKEqualSumSubsets_Approach1:
    def canPartitionKSubsets(self, nums: List[int], k: int) -> bool:
        total = sum(nums)
        if total % k != 0:
            return False
        n = len(nums)
        target = total // k

        def dp(curr, used, memo):
            if used == (1 << n) - 1:
                return True

            if curr == target:
                return dp(0, used, memo)

            if (curr, used) not in memo:
                for i in range(n):
                    if not (used & (1 << i)):
                        if curr + nums[i] <= target and dp(curr + nums[i], used | (1 << i), memo):
                            memo[(curr, used)] = True
                            return True
                    memo[(curr, used)] = False
            return memo[(curr, used)]
        return dp(0, 0, {})
