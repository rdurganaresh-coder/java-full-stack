# Problem: Longest Mountain in Array
# Approach: Python3 | Straight-forward explanation of DP and Two-pointer Greedy Solution 🔥🔥🔥
# Source: https://leetcode.com/problems/longest-mountain-in-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0845_LongestMountainInArray_Approach3:
    """My 1D Array DP Solution"""
    def longestMountain(self, arr: list[int]) -> int:
        n = len(arr)
        up = [1] * n
        down = [1] * n
        for i in range(1, n):
            if arr[i] > arr[i-1]:
                up[i] = up[i-1] + 1
        for i in range(n-2, -1, -1):
            if arr[i] > arr[i+1]:
                down[i] = down[i+1] + 1

        res = 0
        for i in range(n):
            if up[i] > 1 and down[i] > 1:
               res = max(res, up[i] + down[i] - 1)
        return res
