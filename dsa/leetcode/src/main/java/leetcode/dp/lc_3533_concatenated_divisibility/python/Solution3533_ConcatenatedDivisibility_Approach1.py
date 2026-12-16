# Problem: Concatenated Divisibility
# Approach: Fully Explained: From Brute Force -> Bitmask DP
# Source: https://leetcode.com/problems/concatenated-divisibility/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3533_ConcatenatedDivisibility_Approach1:
    def concatenatedDivisibility(self, nums: List[int], k: int) -> List[int]:
        nums.sort()
        nums = list(map(str, nums))
        res = []

        def backtrack(start):
            nonlocal res

            if start == len(nums):
                print(''.join(nums))
                if int(''.join(nums)) % k == 0:
                    print(nums)
                    res = list(map(int, nums))
                return

            for i in range(start, len(nums)):
                nums[start], nums[i] = nums[i], nums[start]
                backtrack(start + 1)
                if res: break
                nums[start], nums[i] = nums[i], nums[start]

        backtrack(0)
        return res
