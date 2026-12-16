# Problem: Minimum Cost to Make Arrays Identical
# Approach: Python3 ||  7 lines,  sort or don't sort     || T/S: 90% / 77%
# Source: https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3424_MinimumCostToMakeArraysIdentical_Approach1:
    def minCost(self, arr: List[int], 
                      brr: List[int], k: int) -> int:

        def score(a_list: List[int], b_list: List[int]):

            res = 0
            for a, b in zip (a_list, b_list):
                res+= abs(a - b)

            return res    


        return min(score(arr, brr) , 
                   score(sorted(arr), sorted(brr)) + k)
