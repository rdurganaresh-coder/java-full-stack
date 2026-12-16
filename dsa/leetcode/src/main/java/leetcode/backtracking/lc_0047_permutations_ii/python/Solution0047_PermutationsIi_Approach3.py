# Problem: Permutations II
# Approach: Backtracking + Sorting | Avoid Duplicate Permutations | Java, C++, Python, Go
# Source: https://leetcode.com/problems/permutations-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0047_PermutationsIi_Approach3:
    def permuteUnique(self, nums: List[int]) -> List[List[int]]:
        nums.sort()

        ans = []
        visited = [False] * len(nums)

        def backtrack(curr):
            if len(curr) == len(nums):
                ans.append(curr[:])
                return

            for i in range(len(nums)):
                if visited[i]:
                    continue

                if i > 0 and nums[i] == nums[i - 1] and not visited[i - 1]:
                    continue

                visited[i] = True
                curr.append(nums[i])

                backtrack(curr)

                curr.pop()
                visited[i] = False

        backtrack([])
        return ans
