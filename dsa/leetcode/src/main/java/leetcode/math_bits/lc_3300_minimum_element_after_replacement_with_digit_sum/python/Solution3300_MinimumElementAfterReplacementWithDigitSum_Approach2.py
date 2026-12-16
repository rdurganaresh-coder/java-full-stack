# Problem: Minimum Element After Replacement With Digit Sum
# Approach: 🔥 NARUTO BEATS 100% VIDEO | SEE IT IN ACTION 🔥
# Source: https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach2:
    def minElement(self, nums: list[int]) -> int:
        min_val = float('inf')

        for num in nums:
            current_sum = 0

            while num > 0:
                current_sum += num % 10
                num //= 10

            min_val = min(min_val, current_sum)

        return min_val
