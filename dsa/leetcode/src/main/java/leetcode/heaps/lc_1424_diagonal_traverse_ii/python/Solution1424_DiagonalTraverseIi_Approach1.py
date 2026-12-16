# Problem: Diagonal Traverse II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/diagonal-traverse-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1424_DiagonalTraverseIi_Approach1:
    def findDiagonalOrder(self, nums: List[List[int]]) -> List[int]:
        groups = defaultdict(list)
        for row in range(len(nums) - 1, -1, -1):
            for col in range(len(nums[row])):
                diagonal = row + col
                groups[diagonal].append(nums[row][col])

        ans = []
        curr = 0

        while curr in groups:
            ans.extend(groups[curr])
            curr += 1

        return ans
