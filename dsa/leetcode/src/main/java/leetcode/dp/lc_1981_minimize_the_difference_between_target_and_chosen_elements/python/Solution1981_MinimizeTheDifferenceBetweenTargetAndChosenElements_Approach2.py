# Problem: Minimize the Difference Between Target and Chosen Elements
# Approach: DFS + Optimisation / Pruning
# Source: https://leetcode.com/problems/minimize-the-difference-between-target-and-chosen-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements_Approach2:
    def minimizeTheDifference(self, mat: List[List[int]], target: int) -> int:
        M = len(mat)
        # remove duplicates and sort row for binary search
        for i in range(M):
            mat[i] = sorted(set(mat[i]))

        # prefix array for getting smallest sum at index onwards
        pref = [0]
        for i in range(M):
            pref.append(pref[-1] + mat[i][0])

        @cache
        def dfs(i, curr):
            if i == M:
                return abs(curr)
            if curr < 0:
                rest = pref[-1] - pref[i]
                return abs(curr - rest)

            ans = float("inf")
            N = len(mat[i])
            maxIdx = min(N-1, bisect_right(mat[i], curr))
            for j in range(maxIdx, -1, -1):
                ans = min(ans, dfs(i+1, curr - mat[i][j]))
            return ans

        return dfs(0, target)
