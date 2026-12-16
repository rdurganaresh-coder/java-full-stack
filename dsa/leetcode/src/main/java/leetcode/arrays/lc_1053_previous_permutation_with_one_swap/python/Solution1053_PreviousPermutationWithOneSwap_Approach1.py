# Problem: Previous Permutation With One Swap
# Approach: Python3 Simple code 100%
# Source: https://leetcode.com/problems/previous-permutation-with-one-swap/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1053_PreviousPermutationWithOneSwap_Approach1:
    def prevPermOpt1(self, arr: List[int]) -> List[int]:
        n = len(arr)
        l = 0
        r = n - 1

        for i in range(n - 2, -1, -1):
            if arr[r] < arr[i]:
                l = i
                break
            else:
                r = i

        if r == 0:
            return arr

        for i in range(l + 1, n):
            if arr[l] > arr[i] and arr[i] > arr[r]:
                r = i

        arr[l], arr[r] = arr[r], arr[l]

        return arr
