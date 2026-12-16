# Problem: Diagonal Traverse II
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/diagonal-traverse-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1424_DiagonalTraverseIi_Approach2:
    def findDiagonalOrder(self, nums: List[List[int]]) -> List[int]:
        queue = deque([(0, 0)])
        ans = []

        while queue:
            row, col = queue.popleft()
            ans.append(nums[row][col])

            if col == 0 and row + 1 < len(nums):
                queue.append((row + 1, col))

            if col + 1 < len(nums[row]):
                queue.append((row, col + 1))

        return ans
