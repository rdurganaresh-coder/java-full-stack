# Problem: Count Increasing Quadruplets
# Approach: [C++|Java|Python3] Cleanest Code with Clarification O(n^2)
# Source: https://leetcode.com/problems/count-increasing-quadruplets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2552_CountIncreasingQuadruplets_Approach1:
    def countQuadruplets(self, nums: List[int]) -> int:
        n = len(nums)
        cnt = [0] * n
        ans = 0
        for j in range(n):
            prev_small = 0
            for i in range(j):
                if nums[j] > nums[i]:
                    prev_small += 1
                    ans += cnt[i]
                elif nums[j] < nums[i]:
                    cnt[i] += prev_small
        return ans
