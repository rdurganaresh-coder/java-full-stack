# Problem: Count Increasing Quadruplets
# Approach: 🔥BEATS 90% 🎯 |✨SUPER EASY FOR BEGINNERS 👏
# Source: https://leetcode.com/problems/count-increasing-quadruplets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2552_CountIncreasingQuadruplets_Approach2:
    def countQuadruplets(self, nums: List[int]) -> int:
        n = len(nums)
        peakCount = [0] * n
        ans = 0
        for i in range(n):
            smaller = 0
            for j in range(i):
                if nums[j] < nums[i]:
                    smaller += 1
                    ans += peakCount[j]
                else:
                    peakCount[j] += smaller
        return ans
