# Problem: Beautiful Array
# Approach: Beats 100% 🔥 Divide & Conquer Approach! [Java, C++, JavaScript, Python]
# Source: https://leetcode.com/problems/beautiful-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0932_BeautifulArray_Approach2:
    def beautifulArray(self, n: int):
        if n == 1:
            return [1]

        left = self.beautifulArray((n + 1) // 2)  # odd part
        right = self.beautifulArray(n // 2)       # even part

        left = [2 * x - 1 for x in left]
        right = [2 * x for x in right]

        return left + right
