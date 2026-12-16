# Problem: Apply Bitwise Operations to Make Strings Equal
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/apply-bitwise-operations-to-make-strings-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2546_ApplyBitwiseOperationsToMakeStringsEqual_Approach1:
    def makeStringsEqual(self, s: str, t: str) -> bool:
        return ('1' in s)==('1' in t)
