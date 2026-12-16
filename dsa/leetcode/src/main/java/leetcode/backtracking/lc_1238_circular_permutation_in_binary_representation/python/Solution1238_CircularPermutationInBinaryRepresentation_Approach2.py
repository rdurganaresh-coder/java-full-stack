# Problem: Circular Permutation in Binary Representation
# Approach: Simple One Liner Python Solution - Beats 100%
# Source: https://leetcode.com/problems/circular-permutation-in-binary-representation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1238_CircularPermutationInBinaryRepresentation_Approach2:
    def circularPermutation(self, n: int, start: int) -> list[int]:
        return [start ^ i ^ (i >> 1) for i in range(1 << n)]
