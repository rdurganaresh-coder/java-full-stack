# Problem: Special Permutations
# Approach: Easy to understand python code. 
# Source: https://leetcode.com/problems/special-permutations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2741_SpecialPermutations:
    def specialPerm(self, nums: List[int]) -> int:
        MOD = 10 ** 9 + 7
        graph = defaultdict(list)

        for i in range(len(nums)):
            for j in range(i + 1, len(nums)):
                if nums[i] % nums[j] == 0 or nums[j] % nums[i] == 0:
                    graph[i].append(j)
                    graph[j].append(i)

        n = len(nums) 
        @cache
        def dfs(curnode, visited):
            if visited == 2 ** n - 1:
                return 1

            c = 0
            for nei in graph[curnode]:
                if 1 & visited >> nei:
                    continue
                else:
                    c += dfs(nei, visited | 2 ** nei)

            return c % MOD

        c = 0
        for i in range(len(nums)):
            c += dfs(i, 2 ** i) #set the ith bit to true, as in visited

        return c % MOD
