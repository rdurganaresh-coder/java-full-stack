# Problem: Adding Two Negabinary Numbers
# Approach: Explain carrying
# Source: https://leetcode.com/problems/adding-two-negabinary-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1073_AddingTwoNegabinaryNumbers_Approach2:
    def addNegabinary(self, arr1: List[int], arr2: List[int]) -> List[int]:

        L1, L2 = len(arr1), len(arr2)

        if L1 < L2:
            return self.addNegabinary(arr2, arr1)

        carry = 0
        idx1, idx2 = L1 - 1, L2 - 1
        for d in range(L2):
            cur = arr1[idx1 - d] + arr2[idx2 - d] + carry
            if cur == -1:
                arr1[idx1 - d] = 1
                carry = 1
            elif 0 <= cur <= 1:
                arr1[idx1 - d] = cur
                carry = 0
            elif cur == 2:
                arr1[idx1 - d] = 0
                carry = -1
            else:
                arr1[idx1 - d] = 1
                carry = -1

        for d in range(L2, L1):
            cur = arr1[idx1 - d] + carry
            if cur == -1:
                arr1[idx1 - d] = 1
                carry = 1
            elif 0 <= cur <= 1:
                arr1[idx1 - d] = cur
                carry = 0
            elif cur == 2:
                arr1[idx1 - d] = 0
                carry = -1
            else:
                arr[idx1 - d] = 1
                carry = -1

        if carry != 0:
            left = [1, 1] if carry == -1 else [1]
            arr1 = left + arr1

        if arr1[0] == 0:
            i = 0
            while i + 1 < len(arr1) and arr1[i] == 0:
                i += 1
            if i == len(arr1):
                return [0]
            else:
                return arr1[i:]

        return arr1
