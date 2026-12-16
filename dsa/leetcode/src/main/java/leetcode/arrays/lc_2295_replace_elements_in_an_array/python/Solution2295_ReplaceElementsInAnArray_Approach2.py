# Problem: Replace Elements in an Array
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/replace-elements-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2295_ReplaceElementsInAnArray_Approach2:
    def arrayChange(
        self, nums: list[int], operations: list[list[int]]
    ) -> list[int]:
        trans = dict()
        for x, y in reversed(operations):
            trans[x] = trans.get(y, y)

        for i, x in enumerate(nums):
            nums[i] = trans.get(x, x)
        return nums
