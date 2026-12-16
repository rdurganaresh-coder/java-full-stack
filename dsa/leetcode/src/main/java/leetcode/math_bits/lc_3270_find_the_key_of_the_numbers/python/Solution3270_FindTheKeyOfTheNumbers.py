# Problem: Find the Key of the Numbers
# Approach: Beats 100% in O(1) time and O(1) time || simple string and math logic 
# Source: https://leetcode.com/problems/find-the-key-of-the-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3270_FindTheKeyOfTheNumbers:
    def generateKey(self, num1: int, num2: int, num3: int) -> int:
        num1 = str(num1).zfill(4)
        num2 = str(num2).zfill(4)
        num3 = str(num3).zfill(4)
        key = ''
        for i in range(4):
            key += min(num1[i], num2[i], num3[i])
        return int(key)
