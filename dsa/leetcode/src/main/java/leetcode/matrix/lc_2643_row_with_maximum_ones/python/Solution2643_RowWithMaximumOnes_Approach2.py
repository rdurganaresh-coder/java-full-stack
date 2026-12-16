# Problem: Row With Maximum Ones
# Approach: 🌟 Simplest Solution For Beginners with only 2 Lines 💯🔥 
# Source: https://leetcode.com/problems/row-with-maximum-ones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2643_RowWithMaximumOnes_Approach2:
    def rowAndMaximumOnes(self, mat: List[List[int]]) -> List[int]:
        indexes = [i.count(1) for i in mat]
        return [indexes.index(max(indexes)), max(indexes)]
