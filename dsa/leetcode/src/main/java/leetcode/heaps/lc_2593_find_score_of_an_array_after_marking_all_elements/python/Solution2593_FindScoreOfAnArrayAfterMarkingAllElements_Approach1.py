# Problem: Find Score of an Array After Marking All Elements
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-score-of-an-array-after-marking-all-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2593_FindScoreOfAnArrayAfterMarkingAllElements_Approach1:
    def findScore(self, nums: List[int]) -> int:
        ans = 0
        custom_sorted = [(num, idx) for idx, num in enumerate(nums)]
        custom_sorted.sort()
        marked = [False] * len(nums)

        for i in range(len(nums)):
            number = custom_sorted[i][0]
            index = custom_sorted[i][1]
            if not marked[index]:
                ans += number
                marked[index] = True
                # mark adjacent elements if they exist
                if index - 1 >= 0:
                    marked[index - 1] = True
                if index + 1 < len(nums):
                    marked[index + 1] = True

        return ans
