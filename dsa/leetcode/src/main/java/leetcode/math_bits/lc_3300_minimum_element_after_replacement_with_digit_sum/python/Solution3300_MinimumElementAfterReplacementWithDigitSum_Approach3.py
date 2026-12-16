# Problem: Minimum Element After Replacement With Digit Sum
# Approach: Python3 || 2 lines, map  ||
# Source: https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3:
    def minElement(self, nums: List[int]) -> int:

        add_digits = lambda num: sum(int(x) for x in str(num))

        return min(map(add_digits, nums))
