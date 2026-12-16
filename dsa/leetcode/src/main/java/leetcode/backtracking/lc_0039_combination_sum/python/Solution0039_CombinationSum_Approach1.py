# Problem: Combination Sum
# Approach: 【Video】Simple Solution
# Source: https://leetcode.com/problems/combination-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0039_CombinationSum_Approach1:
    def combinationSum(self, candidates: List[int], target: int) -> List[List[int]]:

        res = []

        def make_combination(idx, comb, total):
            if total == target:
                res.append(comb[:])
                return

            if total > target or idx >= len(candidates):
                return

            comb.append(candidates[idx])
            make_combination(idx, comb, total + candidates[idx])
            comb.pop()
            make_combination(idx+1, comb, total)

            return res

        return make_combination(0, [], 0)
