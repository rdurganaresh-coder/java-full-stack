# Problem: Find the K-Beauty of a Number
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/find-the-k-beauty-of-a-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2269_FindTheKBeautyOfANumber_Approach1:
    def divisorSubstrings(self, v: int, k: int) -> int:
        return sum(v%u==0 for u in map(int,findall(rf'(?=(.{{{k}}}))',str(v))) if u)
