# Problem: Maximize Consecutive Elements in an Array After Modification
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximize-consecutive-elements-in-an-array-after-modification/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3041_MaximizeConsecutiveElementsInAnArrayAfterModification_Approach1:
    def maxSelectedElements(self, nums: List[int]) -> int:
        nums.sort()
        dp = {}
        ans = 0
        for x in nums:
            dp[x + 1] = max(dp.get(x + 1, 0), dp.get(x, 0) + 1)
            dp[x] = max(dp.get(x, 0), dp.get(x - 1, 0) + 1)
            ans = max(ans, dp[x], dp[x + 1])
        return ans
