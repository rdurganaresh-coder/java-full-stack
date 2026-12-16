# Problem: Decode XORed Permutation
# Approach: ✅ One Line Solution
# Source: https://leetcode.com/problems/decode-xored-permutation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1734_DecodeXoredPermutation_Approach2:
    def decode(self, e: List[int]) -> List[int]:
        return [*accumulate(e,xor,initial=reduce(xor,chain(e[1::2],range(len(e)+2))))]
