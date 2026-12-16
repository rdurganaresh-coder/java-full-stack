# Problem: Remove Trailing Zeros From a String
# Approach: easy python 3
# Source: https://leetcode.com/problems/remove-trailing-zeros-from-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2710_RemoveTrailingZerosFromAString_Approach2:
    def removeTrailingZeros(self, num: str) -> str:
        n = len(num)
        i = n-1
        while i>=0:
            if num[i] != '0':
                break
            i -= 1
        return num[:i+1]
