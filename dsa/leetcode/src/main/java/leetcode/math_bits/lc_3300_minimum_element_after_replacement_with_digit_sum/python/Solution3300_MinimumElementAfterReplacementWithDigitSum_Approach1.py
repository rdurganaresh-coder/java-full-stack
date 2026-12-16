# Problem: Minimum Element After Replacement With Digit Sum
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach1:
    def minElement(self, nums: List[int]) -> int:
        ans = 37
        for num in nums:
            dig = 0
            while num > 0:
                dig += num % 10
                num //= 10
            ans = min(ans, dig)
        return ans
