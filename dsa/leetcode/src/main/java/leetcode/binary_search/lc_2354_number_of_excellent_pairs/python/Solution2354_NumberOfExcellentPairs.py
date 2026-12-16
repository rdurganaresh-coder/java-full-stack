# Problem: Number of Excellent Pairs
# Approach: 2354. Number of Excellent Pairs
# Source: https://leetcode.com/problems/number-of-excellent-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from bisect import bisect_left

class Solution2354_NumberOfExcellentPairs:
    def countExcellentPairs(self, nums: List[int], k: int) -> int:

        nums = set(nums)

        bits = []

        for num in nums:
            bits.append(num.bit_count())

        bits.sort()

        n = len(bits)
        ans = 0

        for x in bits:
            idx = bisect_left(bits, k - x)
            ans += n - idx

        return ans
