# Problem: Divide Array in Sets of K Consecutive Numbers
# Approach: Easy to understand.
# Source: https://leetcode.com/problems/divide-array-in-sets-of-k-consecutive-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1296_DivideArrayInSetsOfKConsecutiveNumbers_Approach1:
    def isPossibleDivide(self, nums: List[int], k: int) -> bool:
        if len(nums) % k != 0:
            return False
        count = Counter(nums)
        nums.sort()
        for num in nums:
            if count[num] == 0:
                continue
            for i in range(k):
                if count[num + i] == 0:
                    return False
                count[num + i] -= 1
        return True
