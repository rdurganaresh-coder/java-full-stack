# Problem: Minimum Operations to Convert All Elements to Zero
# Approach: ⚡️Solution of the Day || 🎯99.87% Beats || ✅Monotonic Stack ||💤All in One Solution ||
# Source: https://leetcode.com/problems/minimum-operations-to-convert-all-elements-to-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3542_MinimumOperationsToConvertAllElementsToZero_Approach3(object):
    def minOperations(self, nums):
        s = [0]
        res = 0
        for a in nums:
            while s and s[-1] > a:
                s.pop()
            if not s or s[-1] < a:
                res += 1
                s.append(a)
        return res
