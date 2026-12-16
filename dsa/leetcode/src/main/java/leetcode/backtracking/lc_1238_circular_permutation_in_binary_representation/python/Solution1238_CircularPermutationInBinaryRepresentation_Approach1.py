# Problem: Circular Permutation in Binary Representation
# Approach: python3
# Source: https://leetcode.com/problems/circular-permutation-in-binary-representation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1238_CircularPermutationInBinaryRepresentation_Approach1:
    def circularPermutation(self, n, start):
        ans = []
        limit = 1 << n
        idx = -1
        for i in range(limit):
            gray = i ^ (i >> 1)
            if gray == start:
                idx = i
            ans.append(gray)
        ptr1, ptr2 = 0, idx
        while ptr1 < ptr2:
            ans[ptr1], ans[ptr2] = ans[ptr2], ans[ptr1]
            ptr1 += 1; ptr2 -= 1
        ptr1, ptr2 = idx + 1, len(ans) - 1
        while ptr1 < ptr2:
            ans[ptr1], ans[ptr2] = ans[ptr2], ans[ptr1]
            ptr1 += 1; ptr2 -= 1
        return ans
