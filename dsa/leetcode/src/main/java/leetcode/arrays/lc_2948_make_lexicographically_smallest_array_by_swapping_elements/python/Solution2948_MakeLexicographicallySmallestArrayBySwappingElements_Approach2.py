# Problem: Make Lexicographically Smallest Array by Swapping Elements
# Approach: Transitive Grouping + Sorting | Hash Table | Greedy
# Source: https://leetcode.com/problems/make-lexicographically-smallest-array-by-swapping-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach2:

    def lexicographicallySmallestArray(self, A: list[int], limit: int) -> list[int]:

        groups = []

        gmap = {}


        for val in sorted(A):

            if not groups or val - groups[-1][-1] > limit:

                groups.append([])

            groups[-1].append(val)

            gmap[val] = len(groups) - 1


        itr = [iter(g) for g in groups]


        for i in range(len(A)):

            A[i] = next(itr[gmap[A[i]]])


        return A
