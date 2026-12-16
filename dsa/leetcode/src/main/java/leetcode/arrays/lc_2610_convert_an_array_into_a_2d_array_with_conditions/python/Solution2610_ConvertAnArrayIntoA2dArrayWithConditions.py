# Problem: Convert an Array Into a 2D Array With Conditions
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/convert-an-array-into-a-2d-array-with-conditions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2610_ConvertAnArrayIntoA2dArrayWithConditions:
    def findMatrix(self, nums: list[int]) -> list[list[int]]:
        freq = [0] * (len(nums) + 1)

        ans = []
        for c in nums:
            if freq[c] >= len(ans):
                ans.append([])

            # Store the integer in the list corresponding to its current frequency.
            ans[freq[c]].append(c)
            freq[c] += 1

        return ans
