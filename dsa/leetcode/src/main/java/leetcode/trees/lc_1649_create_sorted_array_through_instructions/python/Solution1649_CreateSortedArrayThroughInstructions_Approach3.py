# Problem: Create Sorted Array through Instructions
# Approach: BIT / Fenwick Tree
# Source: https://leetcode.com/problems/create-sorted-array-through-instructions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1649_CreateSortedArrayThroughInstructions_Approach3:
    def createSortedArray(self, instructions: List[int]) -> int:
        maxi = max(instructions)

        tree = [0] * (maxi + 1)
        fr = defaultdict(int)
        MOD = 10**9 + 7

        total = 0

        for i, ins in enumerate(instructions):

            node, count = ins - 1, 0

            while node > 0:
                count += tree[node]

                node -= (node & -node)

            total += min(count, i - count - fr[ins])
            total %= MOD

            node = ins
            fr[ins] += 1

            while node < (maxi + 1):
                tree[node] += 1

                node += (node & -node)

        return total
