# Problem: Maximize Consecutive Elements in an Array After Modification
# Approach: God is Great 530
# Source: https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach3:
    def maxSelectedElements(self, nums: List[int]) -> int:
        nums.sort()
        n = len(nums)
        ans = 1
        DP = {}

        for num in nums:
            a, b = 1, 1
            if num - 1 in DP:
                a = DP[num - 1] + 1

            if num in DP:
                b = DP[num] + 1

            DP[num] = max(DP.get(num, 0), a)
            DP[num + 1] = max(DP.get(num + 1, 0), b)

            ans = max(ans, max(DP[num], DP[num + 1]))

        return ans
