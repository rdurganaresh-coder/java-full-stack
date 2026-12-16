# Problem: Reverse String II
# Approach: 🚀 Best Solution Optimal | Java | C++ | Python | JavaScript.
# Source: https://leetcode.com/problems/reverse-string-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0541_ReverseStringIi_Approach2:
    def reverseStr(self, s: str, k: int) -> str:

        arr = list(s)
        step = 2 * k

        for i in range(0, len(arr), step):

            start = i
            end = min(i + k - 1, len(arr) - 1)

            while start < end:
                arr[start], arr[end] = arr[end], arr[start]
                start += 1
                end -= 1

        return "".join(arr)
