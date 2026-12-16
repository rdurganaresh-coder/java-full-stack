# Problem: Minimum Operations to Make Array Sum Divisible by K
# Approach: Clean ✅ | Simple ✨ | Easy to Understand 💡 | Efficient ⚡
# Source: https://leetcode.com/problems/minimum-operations-to-make-array-sum-divisible-by-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3512_MinimumOperationsToMakeArraySumDivisibleByK_Approach3(object):
    def minOperations(self, nums, k):
        s = sum(nums)
        count = 0
        while (s % k != 0):
            s -= 1
            count += 1
        return count
