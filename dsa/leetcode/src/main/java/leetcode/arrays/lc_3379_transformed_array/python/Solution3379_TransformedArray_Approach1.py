# Problem: Transformed Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/transformed-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3379_TransformedArray_Approach1:
    def constructTransformedArray(self, nums):
        n = len(nums)
        return [nums[((i + nums[i]) % n + n) % n] for i in range(n)]
