# Problem: Previous Permutation With One Swap
# Approach: Python3| C++ | Detailed Optimal Greedy Approach 🔥🔥🔥
# Source: https://leetcode.com/problems/previous-permutation-with-one-swap/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1053_PreviousPermutationWithOneSwap_Approach2:
    def prevPermOpt1(self, arr: List[int]) -> List[int]:
        n = len(arr)
        for i in range(n-2, -1, -1):
            if arr[i] > arr[i+1]:
                largest = -1
                for j in range(n-1, i, -1):
                    if arr[i] > arr[j] and (largest == -1 or arr[j] >= arr[largest]):
                        largest = j
                arr[i], arr[largest] = arr[largest], arr[i]
                return arr

        return arr
