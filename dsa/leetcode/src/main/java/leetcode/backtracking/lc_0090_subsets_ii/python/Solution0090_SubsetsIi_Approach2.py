# Problem: Subsets II
# Approach: [Easiest Solution🔥] | Beginner Friendly Explanation | Java, Python, C++, JavaScript 🚀
# Source: https://leetcode.com/problems/subsets-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0090_SubsetsIi_Approach2:
    def subsetsWithDup(self, nums: List[int]) -> List[List[int]]:
        nums.sort()
        res = [[]]

        for num in nums:
            new_subsets = []
            for subset in res:
                new_set = subset + [num]
                if new_set not in res:
                    new_subsets.append(new_set)
            res.extend(new_subsets)

        return res
