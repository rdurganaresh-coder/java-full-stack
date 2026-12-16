# Problem: Monotone Increasing Digits
# Approach: Python3 | Optimal Greedy Solution 🔥🔥🔥
# Source: https://leetcode.com/problems/monotone-increasing-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0738_MonotoneIncreasingDigits_Approach1:
    def monotoneIncreasingDigits(self, n: int) -> int:
        arr = list(str(n))
        size = len(arr)
        index = -1
        for i in range(size-1):
            if arr[i] > arr[i+1]:
                index = i
                break

        while index > 0 and arr[index-1] >= arr[index]:  # While wrong
            index -= 1  # Find the index that breaks off from right to wrong

        arr[index] = str(int(arr[index]) - 1)
        for i in range(index+1, size):
            arr[i] = "9"

        return int("".join(arr)) if index != -1 else n
