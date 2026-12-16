# Problem: Transformed Array
# Approach: Step by Step 🦉
# Source: https://leetcode.com/problems/transformed-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3379_TransformedArray_Approach2:
    def constructTransformedArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        return [nums[(i + x) % n] for i, x in enumerate(nums)]
