# Problem: Decode XORed Permutation
# Approach: [Most Optimised Solution] - Decode XORed Permutation - Python - XOR Math
# Source: https://leetcode.com/problems/decode-xored-permutation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1734_DecodeXoredPermutation_Approach3:
    def decode(self, encoded: List[int]) -> List[int]:
        #Solution1
        n = len(encoded)+1
        perm = []
        total = 0
        for i in range(1, n+1):
            total ^= i
        #finding the perm[0]
        oddIndexTotal = 0
        for oddIndex in range(1, len(encoded), 2):
            oddIndexTotal ^=encoded[oddIndex]

        perm.append(total ^ oddIndexTotal)
        for j in range(len(encoded)):
            perm.append(perm[j] ^ encoded[j])
        return perm
