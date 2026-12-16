# Problem: Number of Different Integers in a String
# Approach: Easy to understand || Python || Regex || 0.00 ms
# Source: https://leetcode.com/problems/number-of-different-integers-in-a-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1805_NumberOfDifferentIntegersInAString_Approach2:
    def numDifferentIntegers(self, word: str) -> int:
        matches = re.findall(r'-?\d*\.?\d+', word)
        ans=[int(i) for i in matches]
        return len(set(ans))
