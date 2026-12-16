# Problem: Pancake Sorting
# Approach: 🔥From Bill Gates' Research Paper to LeetCode | Pancake Sorting | Greedy + Prefix Reversal
# Source: https://leetcode.com/problems/pancake-sorting/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0969_PancakeSorting_Approach2:
    def flip(self, arr, end):
        start = 0

        while start < end:
            arr[start], arr[end] = arr[end], arr[start]
            start += 1
            end -= 1

    def find(self, arr, target):
        for i in range(len(arr)):
            if arr[i] == target:
                return i
        return -1

    def pancakeSort(self, arr):
        end = len(arr)
        ans = []

        while end != 1:
            idx = self.find(arr, end)

            self.flip(arr, idx)
            self.flip(arr, end - 1)

            ans.append(idx + 1)
            ans.append(end)

            end -= 1

        return ans
