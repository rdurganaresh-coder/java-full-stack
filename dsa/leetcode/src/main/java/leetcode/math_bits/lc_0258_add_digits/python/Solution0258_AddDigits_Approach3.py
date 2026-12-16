# Problem: Add Digits
# Approach: 💻⌛(C++/Python3/Java/Js)⌛💻 BEATS 100%⚡✅| EASY SOLUTION EXPLANATION🧠
# Source: https://leetcode.com/problems/add-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0258_AddDigits_Approach3:
    def addDigits(self, num: int) -> int:
        while num >= 10:
            s = 0
            while num > 0:
                s += num % 10
                num //= 10
            num = s
        return num
