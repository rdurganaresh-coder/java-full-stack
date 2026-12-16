# Problem: Global and Local Inversions
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/global-and-local-inversions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0775_GlobalAndLocalInversions_Approach2:
    def isIdealPermutation(self, a: List[int]) -> bool:
        return all(i-2<v<i+2 for i,v in enumerate(a))
