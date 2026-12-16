# Problem: Combination Sum III
# Approach: [Beats 100% 🔥] | Easy Backtracking Solution 🚀| Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/combination-sum-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0216_CombinationSumIii:
    def combinationSum3(self, k: int, n: int) -> List[List[int]]:
        res = []
        def backtrack(start, path, target, k):
            if target == 0 and k == 0:
                res.append(path[:])
                return
            for i in range(start, 10):
                if i > target or k <= 0:
                    break
                path.append(i)
                backtrack(i+1, path, target - i, k - 1)
                path.pop()
        backtrack(1, [], n, k)
        return res
