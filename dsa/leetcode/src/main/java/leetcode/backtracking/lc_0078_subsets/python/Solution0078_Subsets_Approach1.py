# Problem: Subsets
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/subsets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0078_Subsets_Approach1:
    def subsets(self, nums):
        output = [[]]
        for num in nums:
            newSubsets = []
            for curr in output:
                temp = curr.copy()
                temp.append(num)
                newSubsets.append(temp)
            for curr in newSubsets:
                output.append(curr)
        return output
