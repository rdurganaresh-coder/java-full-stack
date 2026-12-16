# Problem: Splitting a String Into Descending Consecutive Values
# Approach: In python time complexity O(n) and Space complexity O(1)
# Source: https://leetcode.com/problems/splitting-a-string-into-descending-consecutive-values/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1849_SplittingAStringIntoDescendingConsecutiveValues_Approach1:
    def splitString(self, s: str) -> bool:
        s += "0"
        n = len(s)
        e, i, j, k, z = 0, 0, 1, 0, 0
        h = int(s)

        if n == 2 or h == 0:
            return False

        while j < n - 1:
            num1 = int(s[e:i + 1])
            num2 = int(s[i + 1:j + 1])

            k = num1 - num2
            if num1 == 0 and num2 == 0:
                k = 1

            if k == 1:
                if e == 0:
                    z = i
                e, i, j = i + 1, j, j + 1
            elif k > 1 and j != n - 2:
                j += 1
            else:
                e, i, z, j = 0, z + 1, z + 1, z + 2

        if k==1:
            return True
        else:
            return False
