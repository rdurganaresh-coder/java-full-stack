# Problem: Adding Two Negabinary Numbers
# Approach: Linear Scan + Backtracking
# Source: https://leetcode.com/problems/adding-two-negabinary-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1073_AddingTwoNegabinaryNumbers_Approach3:
    def recursion(self, i: int) -> None:
        res = self.res

        if res[i] >= 2:
            res[i] -= 2
            if i + 1 < len(res) and res[i + 1] == 1:
                res[i + 1] = 0
                return
            for j in range(i + 2, i, -1):
                while len(res) <= j: res.append(0)
                res[j] += 1
                self.recursion(j)

    def addNegabinary(self, arr1: List[int], arr2: List[int]) -> List[int]:
        arr1 = list(arr1)
        arr2 = list(arr2)
        if len(arr2) > len(arr1):
            arr1, arr2 = arr2, arr1

        arr1 = arr1[::-1]
        arr2 = arr2[::-1]
        while len(arr1) > len(arr2):
            arr2.append(0)

        res = []
        self.res = res
        for i in range(len(arr1)):
            if i == len(res): res.append(0)
            v1 = arr1[i]
            v2 = arr2[i]
            res[i] += v1 + v2
            self.recursion(i)

        while len(res) > 1 and res[-1] == 0:
            res.pop() 

        return res[::-1]
