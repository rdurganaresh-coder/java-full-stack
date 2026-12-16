# Problem: Base 7
# Approach: Python 3   ||   7 lines,  modular arithmetic   ||   T/S: 99% / 99%
# Source: https://leetcode.com/problems/base-7/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0504_Base7_Approach1:
    def convertToBase7(self, num: int) -> str:

        if num == 0: return '0'

        ans, n = '', abs(num)

        while n:
            n, m = divmod(n,7)
            ans+=str(m)

        if num < 0: ans+= '-'

        return ans[::-1]
