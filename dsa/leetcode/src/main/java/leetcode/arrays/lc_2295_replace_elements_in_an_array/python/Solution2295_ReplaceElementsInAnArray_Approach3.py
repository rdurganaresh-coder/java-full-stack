# Problem: Replace Elements in an Array
# Approach: ✅ Back from the Future | No Positions
# Source: https://leetcode.com/problems/replace-elements-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2295_ReplaceElementsInAnArray_Approach3:
    def arrayChange(self, nums: list[int], operations: list[list[int]]) -> list[int]:
        final = {}
        for old, new in reversed(operations):
            final[old] = final.get(new, new)
        return [final.get(old, old) for old in nums]
