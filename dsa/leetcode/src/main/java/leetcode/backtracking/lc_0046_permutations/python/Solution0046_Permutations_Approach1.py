# Problem: Permutations
# Approach: 🔥MOST OPTIMAL APPROACH : swapping || BEATS 100% ✅|| Beginner friendly Code👑
# Source: https://leetcode.com/problems/permutations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0046_Permutations_Approach1:
    def permute(self, nums):
        res = []

        def perms(i):
            if i == len(nums):
                res.append(nums[:])
                return
            for j in range(i, len(nums)):
                nums[i], nums[j] = nums[j], nums[i]
                perms(i + 1)
                nums[i], nums[j] = nums[j], nums[i]

        perms(0)
        return res
