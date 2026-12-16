# Problem: Replace Elements in an Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/replace-elements-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2295_ReplaceElementsInAnArray_Approach1:
    def arrayChange(
        self, nums: list[int], operations: list[list[int]]
    ) -> list[int]:
        pos = {x: i for i, x in enumerate(nums)}

        for x, y in operations:
            index = pos[x]
            nums[index] = y
            pos.pop(x)
            pos[y] = index

        return nums
