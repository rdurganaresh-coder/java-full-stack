# Problem: Smallest Even Multiple
# Approach: Clean & Simple ✅ | Easy Explanation 🧠 | Beats 100% 🔥 | Efficient ⚡
# Source: https://leetcode.com/problems/smallest-even-multiple/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2413_SmallestEvenMultiple_Approach2(object):
    def smallestEvenMultiple(self, n):
        if n % 2 == 0:
            return n
        else:
            return n*2
