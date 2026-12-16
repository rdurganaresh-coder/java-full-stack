# Problem: Build an Array With Stack Operations
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/build-an-array-with-stack-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1441_BuildAnArrayWithStackOperations:
    def buildArray(self, target: List[int], n: int) -> List[str]:
        ans = []
        i = 0

        for num in target:
            while i < num - 1:
                ans.append("Push")
                ans.append("Pop")
                i += 1

            ans.append("Push")
            i += 1

        return ans
